package com.example.model

import androidx.compose.runtime.Immutable

enum class AppLanguage(val code: String, val nativeLabel: String, val shortPill: String) {
    AR("ar", "العربية", "AR"),
    EN("en", "English", "EN"),
    FR("fr", "Français", "FR")
}

enum class AppTab(val label: String) {
    HOME("الرئيسية"),
    INDEX("الفهرس"),
    LABS("المختبرات"),
    TOOLS("الأدوات")
}

enum class QuestionFilter(val label: String) {
    ALL("جميع الأسئلة"),
    FIRST("01–58 • المفاهيم"),
    SECOND("59–104 • التطبيق"),
    LABS_ONLY("المختبرات فقط"),
    BOOKMARKED("المحفوظات")
}

enum class LabFilter(val label: String) {
    ALL("الكل (44)"),
    PENDING("غير مجرّب"),
    COMPLETED("مكتمل")
}

enum class ToolSection(val label: String) {
    CODING("مختبر البرمجة"),
    CONSOLIDATION("ورقة التوحيد"),
    SOURCES("المصادر والممارسة")
}

enum class LabDomain(val label: String, val ids: List<Int>) {
    ACCOUNTING("المحاسبة والضرائب", listOf(64, 65, 67, 68, 77, 78, 80)),
    TRADE("التكاليف والتجارة", listOf(42, 56, 66, 70, 71, 74, 76, 82)),
    FINANCE("التمويل والاستثمار", listOf(72, 73, 75, 79, 81, 83, 86, 87, 96, 98, 99)),
    MARKETS("الأسواق والمشتقات", listOf(84, 85, 89, 90, 91, 92, 93, 94, 95, 100, 101)),
    GOVERNANCE("الحوكمة والشرعية", listOf(44, 88, 104)),
    SYSTEMS("الأنظمة والتحسين", listOf(97, 102, 103))
}

@Immutable
data class AtlasQuestion(
    val id: Int,
    val title: String,
    val enSubtitle: String,
    val refIds: List<String>,
    val paragraphs: List<String>
) {
    val code: String = id.toString().padStart(2, '0')
    val isCodingQuestion: Boolean = id in 59..63
}

@Immutable
data class AtlasReference(
    val id: String,
    val label: String,
    val url: String
)

@Immutable
sealed interface LabCellValue {
    @Immutable
    data class NumberValue(val value: Double) : LabCellValue

    @Immutable
    data class TextValue(val text: String) : LabCellValue
}

@Immutable
data class LabDefinition(
    val id: Int,
    val relatedConceptId: Int,
    val title: String,
    val fields: List<String>,
    val baseValues: List<Double>,
    val altFieldIndex: Int,
    val altFieldValue: Double,
    val description: String,
    val headers: List<String>
) {
    val altValues: List<Double>
        get() = baseValues.toMutableList().also { it[altFieldIndex] = altFieldValue }
}

@Immutable
data class LabEvaluation(
    val labId: Int,
    val baseInputs: List<Double>,
    val trialInputs: List<Double>,
    val baseOutputs: List<LabCellValue>,
    val trialOutputs: List<LabCellValue>,
    val changedFields: List<String>
)

@Immutable
data class LabPerspectivePreset(
    val label: String,
    val note: String,
    val values: List<Double>? = null
)

@Immutable
data class ConsolidationRow(
    val account: String,
    val parent: Double,
    val subsidiary: Double,
    val elimination: Double,
    val adjustment: Double,
    val consolidated: Double,
    val isHighlight: Boolean = false
)

@Immutable
data class JournalEntryLine(
    val seq: Int,
    val account: String,
    val drCents: Long,
    val crCents: Long
)

@Immutable
data class JournalDocResult(
    val docRef: String,
    val lines: List<JournalEntryLine>,
    val totalDrCents: Long,
    val totalCrCents: Long,
    val accepted: Boolean,
    val message: String
)
