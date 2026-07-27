import requests

from config import Config

CONNECT_TIMEOUT = 5
READ_TIMEOUT = 60


class DdalkkakError(Exception):
    def __init__(self, message: str, status_code: int | None = None, body=None):
        super().__init__(message)
        self.status_code = status_code
        self.body = body


class DdalkkakAuthError(DdalkkakError):
    pass


class DdalkkakNotFound(DdalkkakError):
    pass


class DdalkkakBadRequest(DdalkkakError):
    pass


class DdalkkakRateLimited(DdalkkakError):
    pass


class DdalkkakServerError(DdalkkakError):
    pass


class DdalkkakConnectionError(DdalkkakError):
    pass


class DdalkkakClient:
    def __init__(self, config: Config):
        self._cfg = config
        self._base = config.base_url
        self._access = config.access_token
        self._refresh = config.refresh_token
        self._session = requests.Session()

    def login(self) -> dict:
        resp = self._raw_request(
            "POST",
            "/api/auth/login",
            json_body={"username": self._cfg.username, "password": self._cfg.password},
            authed=False,
        )
        data = self._parse_json(resp, "/api/auth/login")
        access = data.get("accessToken") if isinstance(data, dict) else None
        refresh = data.get("refreshToken") if isinstance(data, dict) else None
        if not access or not refresh:
            raise DdalkkakAuthError("로그인 응답에 유효한 토큰이 없습니다", resp.status_code, data)
        self._access = access
        self._refresh = refresh
        return data

    def refresh_access(self) -> dict:
        if not self._refresh:
            raise DdalkkakAuthError("refresh token이 없습니다")
        resp = self._raw_request(
            "POST",
            "/api/auth/oauth/token",
            json_body={"grantType": "Bearer", "refreshToken": self._refresh},
            authed=False,
        )
        data = self._parse_json(resp, "/api/auth/oauth/token")
        access = data.get("accessToken") if isinstance(data, dict) else None
        if not access:
            raise DdalkkakAuthError("토큰 갱신 응답에 유효한 accessToken이 없습니다", resp.status_code, data)
        self._access = access
        if data.get("refreshToken"):
            self._refresh = data["refreshToken"]
        return data

    def list_services(self, page: int = 0, size: int = 100) -> dict:
        resp = self._request("GET", "/api/services", params={"page": page, "size": size})
        return self._parse_json(resp, "/api/services")

    def get_report(self, service_id: int, report_id: int) -> dict:
        resp = self._request("GET", f"/api/services/{service_id}/reports/{report_id}")
        return self._parse_json(resp, f"/api/services/{service_id}/reports/{report_id}")

    def search_report(self, service_id: int, payload: dict) -> list:
        resp = self._request(
            "POST", f"/api/services/{service_id}/reports/searches", json_body=payload
        )
        return self._parse_json(resp, f"/api/services/{service_id}/reports/searches")

    def report_xlsx(self, service_id: int, payload: dict) -> bytes:
        resp = self._request(
            "POST", f"/api/services/{service_id}/reports/xlsx", json_body=payload
        )
        return resp.content

    def _ensure_access(self) -> None:
        if self._access:
            return
        if self._refresh:
            try:
                self.refresh_access()
                return
            except DdalkkakAuthError:
                pass
        self.login()

    def _request(self, method, path, json_body=None, params=None):
        self._ensure_access()
        try:
            return self._raw_request(method, path, json_body, params, authed=True)
        except DdalkkakAuthError as err:
            if err.status_code == 403:
                raise
            try:
                self.refresh_access()
            except DdalkkakError:
                self.login()
            return self._raw_request(method, path, json_body, params, authed=True)

    def _raw_request(self, method, path, json_body=None, params=None, authed=True):
        url = self._base + path
        headers = {"Authorization": f"Bearer {self._access}"} if authed and self._access else {}
        try:
            resp = self._session.request(
                method,
                url,
                json=json_body,
                params=params,
                headers=headers,
                timeout=(CONNECT_TIMEOUT, READ_TIMEOUT),
            )
        except requests.Timeout as err:
            raise DdalkkakConnectionError(f"요청 타임아웃: {method} {path}") from err
        except requests.ConnectionError as err:
            raise DdalkkakConnectionError(f"연결 실패: {method} {path}") from err
        except requests.RequestException as err:
            raise DdalkkakConnectionError(f"요청 실패: {method} {path}") from err
        if resp.status_code >= 400:
            self._raise_for_status(resp, path)
        return resp

    def _raise_for_status(self, resp, path) -> None:
        code = resp.status_code
        body = self._safe_body(resp)
        msg = f"{path} → HTTP {code}"
        if code == 400:
            raise DdalkkakBadRequest(msg, code, body)
        if code in (401, 403):
            raise DdalkkakAuthError(msg, code, body)
        if code == 404:
            raise DdalkkakNotFound(msg, code, body)
        if code == 429:
            raise DdalkkakRateLimited(msg, code, body)
        if code >= 500:
            raise DdalkkakServerError(msg, code, body)
        raise DdalkkakError(msg, code, body)

    @staticmethod
    def _parse_json(resp, path):
        try:
            return resp.json()
        except ValueError as err:
            raise DdalkkakError(
                f"{path} → JSON 파싱 실패: HTTP {resp.status_code}",
                resp.status_code,
                (resp.text or "")[:500],
            ) from err

    @staticmethod
    def _safe_body(resp):
        try:
            return resp.json()
        except ValueError:
            return (resp.text or "")[:500]
