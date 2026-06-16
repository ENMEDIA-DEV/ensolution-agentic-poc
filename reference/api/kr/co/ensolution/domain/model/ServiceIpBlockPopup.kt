package kr.co.ensolution.domain.model

data class ServiceIpBlockPopup(
    val title: String = "즐겨찾기에 추가해 주세요.",
    val content: String =
        buildString {
            appendLine("고객님의 과다한 클릭은 광고비 부담을")
            appendLine("증가시키므로 즐겨찾기를 통해서")
            appendLine("사이트에 접속하시기 바랍니다.")
            appendLine("")
            appendLine("광고클릭을 자제해 주시면")
            appendLine("더 좋은 서비스로 보답하겠습니다.")
        },
    val count: Long = 3,
    val isActive: Boolean = false,
) {
    fun updateTitle(title: String) = copy(title = title)

    fun updateContent(content: String) = copy(content = content)

    fun updateCount(count: Long) = copy(count = count)

    fun updateIsActive(isActive: Boolean) = copy(isActive = isActive)
}
