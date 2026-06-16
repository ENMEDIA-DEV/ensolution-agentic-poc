package kr.co.ensolution.application.port.`in`

interface UpdateServiceStorageUseCase {
    fun updateStorage(
        id: Long,
        updateStorage: Map<String, Any>,
    ): Map<String, Any>
}
