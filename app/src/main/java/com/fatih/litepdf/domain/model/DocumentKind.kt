package com.fatih.litepdf.domain.model

enum class DocumentKind(val isTextual: Boolean) {
    PDF(false),
    WORD(true),
    POWERPOINT(true),
    SPREADSHEET(true),
    TEXT(true),
    UNKNOWN(false);

    companion object {
        val openableMimeTypes: Array<String> = arrayOf(
            "application/pdf",
            "application/vnd.openxmlformats-officedocument.wordprocessingml.document",
            "application/vnd.openxmlformats-officedocument.presentationml.presentation",
            "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",
            "application/msword",
            "application/vnd.ms-powerpoint",
            "application/vnd.ms-excel",
            "text/plain",
            "text/csv",
            "application/csv"
        )

        fun detect(mimeType: String?, displayName: String?): DocumentKind {
            val normalizedMime = mimeType?.lowercase().orEmpty()
            val extension = displayName?.substringAfterLast('.', "")?.lowercase().orEmpty()
            return when {
                normalizedMime == "application/pdf" || extension == "pdf" -> PDF
                extension in setOf("doc", "docx") || "word" in normalizedMime -> WORD
                extension in setOf("ppt", "pptx") || "presentation" in normalizedMime || "powerpoint" in normalizedMime -> POWERPOINT
                extension in setOf("xls", "xlsx", "csv") || "spreadsheet" in normalizedMime || "excel" in normalizedMime || normalizedMime.endsWith("/csv") -> SPREADSHEET
                extension in setOf("txt", "md", "log") || normalizedMime.startsWith("text/") -> TEXT
                else -> UNKNOWN
            }
        }
    }
}
