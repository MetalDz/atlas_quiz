package com.example.data

import com.example.model.AppLanguage
import com.example.model.AtlasQuestion

object AtlasQuestions {
    val all: List<AtlasQuestion> =
        atlasQuestions1To30 + atlasQuestions31To58 + atlasQuestions59To104

    private val byId: Map<Int, AtlasQuestion> = all.associateBy { it.id }

    private val enTranslations: Map<Int, QuestionTranslation> =
        atlasQuestionsEn1To58 + atlasQuestionsEn59To104

    private val normalizedSearchIndex: Map<Int, String> by lazy(LazyThreadSafetyMode.NONE) {
        all.associate { q ->
            val en = enTranslations[q.id]
            val raw = buildString {
                append(q.title).append(' ')
                append(q.enSubtitle).append(' ')
                q.paragraphs.forEach { append(it).append(' ') }
                if (en != null) {
                    append(en.title).append(' ')
                    en.paragraphs.forEach { append(it).append(' ') }
                }
            }
            q.id to normalizeArabicSearch(raw)
        }
    }

    fun get(id: Int): AtlasQuestion? = byId[id]

    fun titleFor(q: AtlasQuestion, language: AppLanguage): String =
        if (language == AppLanguage.EN) enTranslations[q.id]?.title ?: q.title else q.title

    fun paragraphsFor(q: AtlasQuestion, language: AppLanguage): List<String> =
        if (language == AppLanguage.EN) enTranslations[q.id]?.paragraphs ?: q.paragraphs else q.paragraphs

    fun subtitleFor(q: AtlasQuestion, language: AppLanguage): String {
        if (language == AppLanguage.AR) return q.enSubtitle
        return q.enSubtitle.replace(Regex("^تطبيق \\d+\\s*/\\s*"), "Practice ")
    }

    fun matchesSearch(id: Int, normalizedQuery: String): Boolean {
        if (normalizedQuery.isEmpty()) return true
        return normalizedSearchIndex[id]?.contains(normalizedQuery) == true
    }

    fun hasEnglishTranslation(id: Int): Boolean = enTranslations.containsKey(id)

    fun relatedIdsFor(id: Int): List<Int> {
        val list = mutableListOf<Int>()
        AtlasLabs.all.values
            .filter { it.relatedConceptId == id && it.id != id }
            .forEach { list.add(it.id) }
        if (id == 74) list.add(14)
        if (id == 14) list.add(74)
        if (id == 15) list.add(83)
        if (id == 43) list.add(95)
        if (id == 45) {
            list.add(44)
            list.add(88)
        }
        val lab = AtlasLabs.get(id)
        if (lab != null && lab.relatedConceptId != id) {
            list.add(lab.relatedConceptId)
        }
        return list.distinct().sorted()
    }

    fun normalizeArabicSearch(input: String): String {
        val arabicIndic = "٠١٢٣٤٥٦٧٨٩"
        val sb = StringBuilder(input.length)
        for (ch in input.lowercase()) {
            when (ch) {
                'أ', 'إ', 'آ' -> sb.append('ا')
                else -> {
                    val idx = arabicIndic.indexOf(ch)
                    if (idx >= 0) sb.append(('0' + idx)) else sb.append(ch)
                }
            }
        }
        return sb.toString().trim()
    }
}

