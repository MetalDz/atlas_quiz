package com.example.data

import com.example.model.AppLanguage
import com.example.model.AtlasQuestion
import java.text.Normalizer

object AtlasQuestions {
    val all: List<AtlasQuestion> =
        atlasQuestions1To30 + atlasQuestions31To58 + atlasQuestions59To104

    private val byId: Map<Int, AtlasQuestion> = all.associateBy { it.id }

    private val enTranslations: Map<Int, QuestionTranslation> =
        atlasQuestionsEn1To58 + atlasQuestionsEn59To104

    private val frTranslations: Map<Int, QuestionTranslation> =
        atlasQuestionsFr1To58 + atlasQuestionsFr59To104

    private val practicePrefixRegex = Regex("^تطبيق \\d+\\s*/\\s*")

    private val normalizedSearchIndex: Map<Int, String> by lazy(LazyThreadSafetyMode.NONE) {
        all.associate { q ->
            val en = enTranslations[q.id]
            val fr = frTranslations[q.id]
            val raw = buildString(256) {
                append(q.title).append(' ')
                append(q.enSubtitle).append(' ')
                q.paragraphs.forEach { append(it).append(' ') }
                if (en != null) {
                    append(en.title).append(' ')
                    en.paragraphs.forEach { append(it).append(' ') }
                }
                if (fr != null) {
                    append(fr.title).append(' ')
                    fr.paragraphs.forEach { append(it).append(' ') }
                }
            }
            q.id to normalizeArabicSearch(raw)
        }
    }

    fun get(id: Int): AtlasQuestion? = byId[id]

    fun titleFor(q: AtlasQuestion, language: AppLanguage): String = when (language) {
        AppLanguage.AR -> q.title
        AppLanguage.EN -> enTranslations[q.id]?.title ?: q.title
        AppLanguage.FR -> frTranslations[q.id]?.title ?: q.title
    }

    fun paragraphsFor(q: AtlasQuestion, language: AppLanguage): List<String> = when (language) {
        AppLanguage.AR -> q.paragraphs
        AppLanguage.EN -> enTranslations[q.id]?.paragraphs ?: q.paragraphs
        AppLanguage.FR -> frTranslations[q.id]?.paragraphs ?: q.paragraphs
    }

    fun subtitleFor(q: AtlasQuestion, language: AppLanguage): String = when (language) {
        AppLanguage.AR -> q.enSubtitle
        AppLanguage.EN -> practicePrefixRegex.replace(q.enSubtitle, "Practice ")
        AppLanguage.FR -> practicePrefixRegex.replace(q.enSubtitle, "Pratique ")
    }

    fun matchesSearch(id: Int, normalizedQuery: String): Boolean {
        if (normalizedQuery.isEmpty()) return true
        return normalizedSearchIndex[id]?.contains(normalizedQuery) == true
    }

    fun hasEnglishTranslation(id: Int): Boolean = enTranslations.containsKey(id)

    fun hasFrenchTranslation(id: Int): Boolean = frTranslations.containsKey(id)

    private val relatedCache: Map<Int, List<Int>> by lazy(LazyThreadSafetyMode.NONE) {
        all.associate { q -> q.id to computeRelatedIds(q.id) }
    }

    private fun computeRelatedIds(id: Int): List<Int> {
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

    fun relatedIdsFor(id: Int): List<Int> = relatedCache[id].orEmpty()

    fun normalizeArabicSearch(input: String): String {
        val trimmed = input.trim()
        if (trimmed.isEmpty()) return ""
        val hasNonAscii = trimmed.any { it.code > 127 }
        val source = if (hasNonAscii) {
            Normalizer.normalize(trimmed.lowercase(), Normalizer.Form.NFD)
        } else {
            return trimmed.lowercase()
        }
        val sb = StringBuilder(source.length)
        for (ch in source) {
            when {
                ch in '\u0300'..'\u036F' -> Unit // Strip Latin diacritics (é→e, ô→o, ç→c)
                ch in '\u064B'..'\u0655' || ch == '\u0670' -> Unit // Strip Arabic tashkeel & alef hamza/madda marks
                ch == 'أ' || ch == 'إ' || ch == 'آ' -> sb.append('ا')
                ch in '٠'..'٩' -> sb.append('0' + (ch - '٠'))
                else -> sb.append(ch)
            }
        }
        return sb.toString()
    }
}
