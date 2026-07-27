import json
import os
from dataclasses import dataclass, field

try:
    from dotenv import load_dotenv

    load_dotenv()
except ImportError:
    pass


class ConfigError(RuntimeError):
    pass


@dataclass
class Config:
    base_url: str
    username: str = field(repr=False)
    password: str = field(repr=False)
    access_token: str = field(repr=False)
    refresh_token: str = field(repr=False)
    region: str = ""
    model_id: str = ""
    s3_bucket: str = ""
    s3_prefix: str = ""
    poc_service_ids: list[int] = field(default_factory=list)
    poc_report_ids: list[int] = field(default_factory=list)

    def __repr__(self) -> str:
        return (
            f"Config(base_url={self.base_url!r}, username='***', password='***', "
            f"access_token={'set' if self.access_token else 'empty'}, "
            f"refresh_token={'set' if self.refresh_token else 'empty'}, "
            f"region={self.region!r}, model_id={self.model_id!r}, "
            f"s3_bucket={self.s3_bucket!r}, s3_prefix={self.s3_prefix!r}, "
            f"poc_service_ids={self.poc_service_ids}, poc_report_ids={self.poc_report_ids})"
        )


def _parse_ids(raw: str, name: str) -> list[int]:
    ids: list[int] = []
    for part in (raw or "").split(","):
        part = part.strip()
        if part:
            try:
                ids.append(int(part))
            except ValueError as err:
                raise ConfigError(f"{name} 파싱 실패: '{part}'는 정수가 아닙니다") from err
    return ids


def _load_credentials_from_secrets(secret_id: str, region: str) -> tuple[str, str]:
    import boto3
    from botocore.exceptions import BotoCoreError, ClientError

    client = boto3.client("secretsmanager", region_name=region)
    try:
        resp = client.get_secret_value(SecretId=secret_id)
    except (BotoCoreError, ClientError) as err:
        raise ConfigError(f"Secrets Manager 조회 실패: {secret_id}") from err
    raw = resp.get("SecretString")
    if not raw:
        raise ConfigError("Secrets Manager 응답에 SecretString이 없습니다")
    try:
        data = json.loads(raw)
    except json.JSONDecodeError as err:
        raise ConfigError("Secrets Manager 시크릿이 JSON 형식이 아닙니다") from err
    if not isinstance(data, dict):
        raise ConfigError("Secrets Manager 시크릿이 JSON 객체가 아닙니다")
    username = data.get("username")
    password = data.get("password")
    if not isinstance(username, str) or not isinstance(password, str):
        raise ConfigError("Secrets Manager 시크릿의 username/password가 문자열이 아닙니다")
    username, password = username.strip(), password.strip()
    if not username or not password:
        raise ConfigError("Secrets Manager 시크릿에 username/password가 없습니다")
    return username, password


def load_config() -> Config:
    base_url = os.getenv("DDALKKAK_API_BASE_URL", "").strip()
    if not base_url:
        raise ConfigError("DDALKKAK_API_BASE_URL이 설정되지 않았습니다")

    region = (os.getenv("AWS_REGION") or "").strip() or "ap-northeast-2"
    username = os.getenv("DDALKKAK_USERNAME", "").strip()
    password = os.getenv("DDALKKAK_PASSWORD", "").strip()

    if username and password:
        pass
    elif not username and not password:
        secret_id = (
            os.getenv("SECRETS_MANAGER_SECRET_ARN", "").strip()
            or os.getenv("SECRETS_MANAGER_SECRET_NAME", "").strip()
        )
        if not secret_id:
            raise ConfigError(
                "자격증명이 환경변수에 없고 SECRETS_MANAGER_SECRET_ARN/NAME도 없습니다"
            )
        username, password = _load_credentials_from_secrets(secret_id, region)
    else:
        raise ConfigError(
            "DDALKKAK_USERNAME/PASSWORD 중 하나만 설정되었습니다 — 둘 다 설정하거나 둘 다 비우세요"
        )

    return Config(
        base_url=base_url.rstrip("/"),
        username=username,
        password=password,
        access_token=os.getenv("DDALKKAK_ACCESS_TOKEN", "").strip(),
        refresh_token=os.getenv("DDALKKAK_REFRESH_TOKEN", "").strip(),
        region=region,
        model_id=(os.getenv("BEDROCK_MODEL_ID") or "").strip() or "global.anthropic.claude-sonnet-4-6",
        s3_bucket=os.getenv("S3_BUCKET", "").strip(),
        s3_prefix=(os.getenv("S3_PREFIX") or "").strip() or "agentic-poc/reports/",
        poc_service_ids=_parse_ids(os.getenv("POC_SERVICE_IDS", ""), "POC_SERVICE_IDS"),
        poc_report_ids=_parse_ids(os.getenv("POC_REPORT_IDS", ""), "POC_REPORT_IDS"),
    )
