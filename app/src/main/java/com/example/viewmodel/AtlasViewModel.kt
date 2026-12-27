package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.example.data.AtlasLabEngine
import com.example.data.AtlasLabs
import com.example.data.AtlasPreferences
import com.example.data.AtlasQuestions
import com.example.data.AtlasStrings
import com.example.model.AppLanguage
import com.example.model.AppTab
import com.example.model.AtlasQuestion
import com.example.model.JournalDocResult
import com.example.model.JournalEntryLine
import com.example.model.LabEvaluation
import com.example.model.LabFilter
import com.example.model.QuestionFilter
import com.example.model.ToolSection
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.math.BigDecimal
import java.math.RoundingMode

data class AtlasUiState(
    val activeTab: AppTab = AppTab.HOME,
    val selectedQuestionId: Int? = null,
    val backStack: List<Int> = emptyList(),
    val searchQuery: String = "",
    val questionFilter: QuestionFilter = QuestionFilter.ALL,
    val labFilter: LabFilter = LabFilter.ALL,
    val toolSection: ToolSection = ToolSection.CODING,
    val sourceSearchQuery: String = "",
    val completedLabs: Set<Int> = emptySet(),
    val bookmarks: Set<Int> = emptySet(),
    val darkMode: Boolean = false,
    val language: AppLanguage = AppLanguage.AR,
    // Active lab state
    val labInputs: List<String> = emptyList(),
    val labError: String? = null,
    val labEvaluation: LabEvaluation? = null,
    val selectedPerspectiveIndex: Int? = null,
    val perspectiveNote: String? = null,
    // Coding sandbox (Q59-63)
    val invoiceQtyInput: String = "3",
    val invoiceNetText: String? = "59.70",
    val invoiceError: String? = null,
    val customDrCents: String = "5970",
    val customCrCents: String = "5970",
    val journalDocs: List<JournalDocResult> = emptyList(),
    val lastJournalFeedback: String? = null,
    val lastJournalAccepted: Boolean? = null,
    // Consolidation Worksheet (Q07)
    val remainingFractionPct: Float = 33.3333f
)

class AtlasViewModel(application: Application) : AndroidViewModel(application) {

    private val prefs = AtlasPreferences(application)
    private var nextJournalSeq = 3

    private val initialLang = prefs.getLanguage()
    private val initialStrings = AtlasStrings.of(initialLang)

    private val _uiState = MutableStateFlow(
        AtlasUiState(
            completedLabs = prefs.getCompletedLabs(),
            bookmarks = prefs.getBookmarks(),
            darkMode = prefs.isDarkMode(),
            language = initialLang,
            journalDocs = listOf(
                JournalDocResult(
                    docRef = "J1",
                    lines = listOf(
                        JournalEntryLine(1, "AR", 5970, 0),
                        JournalEntryLine(2, "Sales", 0, 5970)
                    ),
                    totalDrCents = 5970,
                    totalCrCents = 5970,
                    accepted = true,
                    message = initialStrings.journalAcceptedMsg("J1")
                )
            )
        )
    )
    val uiState: StateFlow<AtlasUiState> = _uiState.asStateFlow()

    fun nextCustomDocRef(): String = "J${nextJournalSeq++}"

    fun selectTab(tab: AppTab) {
        _uiState.update {
            it.copy(
                activeTab = tab,
                selectedQuestionId = null,
                backStack = emptyList()
            )
        }
    }

    fun openToolsSection(section: ToolSection) {
        _uiState.update {
            it.copy(
                activeTab = AppTab.TOOLS,
                toolSection = section,
                selectedQuestionId = null,
                backStack = emptyList()
            )
        }
    }

    fun setToolSection(section: ToolSection) {
        _uiState.update { it.copy(toolSection = section) }
    }

    fun setSearchQuery(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun setQuestionFilter(filter: QuestionFilter) {
        _uiState.update { it.copy(questionFilter = filter) }
    }

    fun setLabFilter(filter: LabFilter) {
        _uiState.update { it.copy(labFilter = filter) }
    }

    fun setSourceSearchQuery(query: String) {
        _uiState.update { it.copy(sourceSearchQuery = query) }
    }

    fun toggleDarkMode() {
        val next = !_uiState.value.darkMode
        prefs.setDarkMode(next)
        _uiState.update { it.copy(darkMode = next) }
    }

    fun toggleLanguage() {
        val entries = AppLanguage.entries
        val nextIndex = (entries.indexOf(_uiState.value.language) + 1) % entries.size
        setLanguage(entries[nextIndex])
    }

    fun setLanguage(nextLang: AppLanguage) {
        val current = _uiState.value
        if (current.language == nextLang) return
        prefs.setLanguage(nextLang)
        val strings = AtlasStrings.of(nextLang)

        val reEvaluated = current.labEvaluation?.let { prev ->
            AtlasLabs.get(prev.labId)?.let { lab ->
                runCatching { AtlasLabEngine.evaluate(lab, prev.trialInputs, nextLang) }.getOrNull()
            }
        }
        val refreshedNote = when {
            current.selectedQuestionId == 102 && current.selectedPerspectiveIndex != null && reEvaluated != null ->
                AtlasLabEngine.lab102PerspectiveNote(
                    current.selectedPerspectiveIndex,
                    reEvaluated.trialInputs,
                    reEvaluated.trialOutputs,
                    nextLang
                )
            current.selectedQuestionId == 103 && current.selectedPerspectiveIndex != null ->
                AtlasLabs.lab103PerspectivesFor(nextLang).getOrNull(current.selectedPerspectiveIndex)?.note
            else -> current.perspectiveNote
        }
        val refreshedDocs = current.journalDocs.map { doc ->
            doc.copy(
                message = if (doc.accepted) {
                    strings.journalAcceptedMsg(doc.docRef)
                } else {
                    strings.journalRejectedMsg(doc.docRef, doc.totalDrCents - doc.totalCrCents)
                }
            )
        }
        _uiState.update {
            it.copy(
                language = nextLang,
                labEvaluation = reEvaluated ?: it.labEvaluation,
                labError = null,
                perspectiveNote = refreshedNote,
                invoiceError = if (it.invoiceError != null) strings.invoiceQtyError else null,
                journalDocs = refreshedDocs,
                lastJournalFeedback = null,
                lastJournalAccepted = null
            )
        }
    }

    fun toggleBookmark(questionId: Int) {
        val updated = _uiState.value.bookmarks.toMutableSet()
        if (!updated.add(questionId)) updated.remove(questionId)
        prefs.setBookmarks(updated)
        _uiState.update { it.copy(bookmarks = updated) }
    }

    fun openQuestion(questionId: Int, pushBackStack: Boolean = true) {
        if (questionId !in 1..104) return
        val lab = AtlasLabs.get(questionId)
        _uiState.update { state ->
            val stack = if (pushBackStack && state.selectedQuestionId != null && state.selectedQuestionId != questionId) {
                state.backStack + state.selectedQuestionId
            } else {
                state.backStack
            }
            val initialInputs = lab?.baseValues?.map { AtlasLabEngine.formatInput(it) }.orEmpty()
            state.copy(
                selectedQuestionId = questionId,
                backStack = stack,
                labInputs = initialInputs,
                labError = null,
                labEvaluation = null,
                selectedPerspectiveIndex = null,
                perspectiveNote = null
            )
        }
    }

    fun navigateBack(): Boolean {
        val state = _uiState.value
        if (state.selectedQuestionId == null) return false
        if (state.backStack.isNotEmpty()) {
            val prevId = state.backStack.last()
            val lab = AtlasLabs.get(prevId)
            _uiState.update {
                it.copy(
                    selectedQuestionId = prevId,
                    backStack = it.backStack.dropLast(1),
                    labInputs = lab?.baseValues?.map { v -> AtlasLabEngine.formatInput(v) }.orEmpty(),
                    labError = null,
                    labEvaluation = null,
                    selectedPerspectiveIndex = null,
                    perspectiveNote = null
                )
            }
        } else {
            _uiState.update {
                it.copy(
                    selectedQuestionId = null,
                    labError = null,
                    labEvaluation = null,
                    selectedPerspectiveIndex = null,
                    perspectiveNote = null
                )
            }
        }
        return true
    }

    fun updateLabInput(index: Int, value: String) {
        _uiState.update { state ->
            if (index !in state.labInputs.indices) return@update state
            val updated = state.labInputs.toMutableList()
            updated[index] = value
            state.copy(
                labInputs = updated,
                labError = null,
                labEvaluation = null,
                perspectiveNote = if (state.selectedQuestionId == 102) null else state.perspectiveNote
            )
        }
    }

    fun calculateLab() {
        val state = _uiState.value
        val id = state.selectedQuestionId ?: return
        val lang = state.language
        val lab = AtlasLabs.get(id, lang) ?: return

        val parsed = mutableListOf<Double>()
        for (i in lab.fields.indices) {
            val raw = state.labInputs.getOrNull(i).orEmpty()
            val value = AtlasLabEngine.parseNumber(raw)
            if (value == null) {
                val msg = when (lang) {
                    AppLanguage.AR -> "أدخل قيمة رقمية صحيحة في حقل: ${lab.fields[i]}"
                    AppLanguage.EN -> "Enter a valid number in \"${lab.fields[i]}\"."
                    AppLanguage.FR -> "Saisissez un nombre valide dans « ${lab.fields[i]} »."
                }
                _uiState.update {
                    it.copy(
                        labError = msg,
                        labEvaluation = null
                    )
                }
                return
            }
            parsed.add(value)
        }

        try {
            val evaluation = AtlasLabEngine.evaluate(lab, parsed, lang)
            val newDone = state.completedLabs + lab.id
            prefs.setCompletedLabs(newDone)
            val pNote = if (lab.id == 102 && state.selectedPerspectiveIndex != null) {
                AtlasLabEngine.lab102PerspectiveNote(
                    state.selectedPerspectiveIndex,
                    parsed,
                    evaluation.trialOutputs,
                    lang
                )
            } else {
                state.perspectiveNote
            }
            _uiState.update {
                it.copy(
                    labEvaluation = evaluation,
                    labError = null,
                    completedLabs = newDone,
                    perspectiveNote = pNote
                )
            }
        } catch (e: IllegalArgumentException) {
            val fallback = when (lang) {
                AppLanguage.AR -> "تعذر الحساب، راجع القيم"
                AppLanguage.EN -> "Unable to calculate; please review the values."
                AppLanguage.FR -> "Calcul impossible ; vérifiez les valeurs."
            }
            _uiState.update {
                it.copy(
                    labError = e.message ?: fallback,
                    labEvaluation = null
                )
            }
        }
    }

    fun loadLabCase(alternative: Boolean) {
        val id = _uiState.value.selectedQuestionId ?: return
        val lab = AtlasLabs.get(id) ?: return
        val target = if (alternative) lab.altValues else lab.baseValues
        _uiState.update {
            it.copy(
                labInputs = target.map { v -> AtlasLabEngine.formatInput(v) },
                labError = null
            )
        }
        calculateLab()
    }

    fun clearLabInputs() {
        val id = _uiState.value.selectedQuestionId ?: return
        val lab = AtlasLabs.get(id) ?: return
        _uiState.update {
            it.copy(
                labInputs = List(lab.fields.size) { "" },
                labError = null,
                labEvaluation = null,
                perspectiveNote = null
            )
        }
    }

    fun selectPerspective(index: Int) {
        val state = _uiState.value
        val id = state.selectedQuestionId ?: return
        if (id == 103) {
            val preset = AtlasLabs.lab103PerspectivesFor(state.language).getOrNull(index) ?: return
            _uiState.update {
                it.copy(
                    selectedPerspectiveIndex = index,
                    perspectiveNote = preset.note,
                    labInputs = preset.values?.map { v -> AtlasLabEngine.formatInput(v) } ?: it.labInputs,
                    labError = null
                )
            }
            calculateLab()
        } else if (id == 102) {
            _uiState.update {
                it.copy(
                    selectedPerspectiveIndex = index,
                    labError = null
                )
            }
            calculateLab()
        }
    }

    fun filteredQuestions(state: AtlasUiState = _uiState.value): List<AtlasQuestion> {
        val s = AtlasQuestions.normalizeArabicSearch(state.searchQuery)
        if (s.isEmpty() && state.questionFilter == QuestionFilter.ALL) {
            return AtlasQuestions.all
        }
        val isDigitsOnly = s.isNotEmpty() && s.all { it.isDigit() }
        val targetId = if (isDigitsOnly) s.toIntOrNull() else null
        return AtlasQuestions.all.filter { q ->
            val filterOk = when (state.questionFilter) {
                QuestionFilter.ALL -> true
                QuestionFilter.FIRST -> q.id <= 58
                QuestionFilter.SECOND -> q.id >= 59
                QuestionFilter.LABS_ONLY -> AtlasLabs.hasLab(q.id)
                QuestionFilter.BOOKMARKED -> q.id in state.bookmarks
            }
            if (!filterOk) return@filter false
            if (s.isEmpty()) return@filter true
            if (isDigitsOnly) q.id == targetId else AtlasQuestions.matchesSearch(q.id, s)
        }
    }

    // Coding Sandbox (Q59 & Q63: basics.html)
    fun updateInvoiceQty(raw: String) {
        _uiState.update {
            it.copy(
                invoiceQtyInput = raw,
                invoiceNetText = null,
                invoiceError = null
            )
        }
    }

    fun computeInvoiceLine() {
        val state = _uiState.value
        val strings = AtlasStrings.of(state.language)
        val raw = AtlasQuestions.normalizeArabicSearch(state.invoiceQtyInput)
        val qty = raw.toLongOrNull()
        if (qty == null || qty <= 0L || qty > 100_000L) {
            _uiState.update {
                it.copy(
                    invoiceNetText = null,
                    invoiceError = strings.invoiceQtyError
                )
            }
            return
        }
        val total = BigDecimal(qty).multiply(BigDecimal("19.90")).setScale(2, RoundingMode.HALF_UP)
        _uiState.update {
            it.copy(
                invoiceNetText = total.toPlainString(),
                invoiceError = null
            )
        }
    }

    // Coding Sandbox (Q60-62: basics.py SQLite double-entry check)
    fun updateCustomJournal(drRaw: String, crRaw: String) {
        _uiState.update { it.copy(customDrCents = drRaw, customCrCents = crRaw) }
    }

    fun testJournalPost(docRef: String, drCents: Long, crCents: Long) {
        val strings = AtlasStrings.of(_uiState.value.language)
        if (drCents <= 0L || crCents <= 0L) {
            _uiState.update {
                it.copy(
                    lastJournalFeedback = strings.journalCheckError,
                    lastJournalAccepted = false
                )
            }
            return
        }
        val balanced = drCents == crCents
        val record = JournalDocResult(
            docRef = docRef,
            lines = listOf(
                JournalEntryLine(1, "AR", drCents, 0),
                JournalEntryLine(2, "Sales", 0, crCents)
            ),
            totalDrCents = drCents,
            totalCrCents = crCents,
            accepted = balanced,
            message = if (balanced) {
                strings.journalAcceptedMsg(docRef)
            } else {
                strings.journalRejectedMsg(docRef, drCents - crCents)
            }
        )
        _uiState.update { state ->
            val updated = if (balanced) {
                listOf(record) + state.journalDocs.filterNot { it.docRef == docRef }
            } else {
                listOf(record) + state.journalDocs.filterNot { it.docRef == docRef && !it.accepted }
            }
            state.copy(
                journalDocs = updated.take(6),
                lastJournalFeedback = record.message,
                lastJournalAccepted = balanced
            )
        }
    }

    fun clearJournalDocs() {
        val strings = AtlasStrings.of(_uiState.value.language)
        nextJournalSeq = 3
        _uiState.update {
            it.copy(
                journalDocs = emptyList(),
                lastJournalFeedback = strings.journalClearedMsg,
                lastJournalAccepted = null
            )
        }
    }

    fun setRemainingFractionPct(pct: Float) {
        _uiState.update { it.copy(remainingFractionPct = pct.coerceIn(0f, 100f)) }
    }

    fun buildActiveLabCsv(): Pair<String, String>? {
        val state = _uiState.value
        val eval = state.labEvaluation ?: return null
        val lab = AtlasLabs.get(eval.labId) ?: return null
        return "ATLAS-${lab.id}.csv" to AtlasLabEngine.buildCsv(lab, eval, state.language)
    }

    fun resetProgress() {
        prefs.setCompletedLabs(emptySet())
        _uiState.update { it.copy(completedLabs = emptySet()) }
    }
}
