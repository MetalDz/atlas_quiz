package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Build
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.rounded.Build
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.AtlasQuestions
import com.example.data.AtlasUiStrings
import com.example.model.AppTab
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.IndexScreen
import com.example.ui.screens.LabsScreen
import com.example.ui.screens.QuestionDetailScreen
import com.example.ui.screens.ToolsScreen
import com.example.ui.theme.AtlasTheme
import com.example.ui.theme.LocalAtlasStrings
import com.example.viewmodel.AtlasViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: AtlasViewModel = viewModel()
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()

            SideEffect {
                val barStyle = if (uiState.darkMode) {
                    SystemBarStyle.dark(Color.Transparent.toArgb())
                } else {
                    SystemBarStyle.light(Color.Transparent.toArgb(), Color.Transparent.toArgb())
                }
                enableEdgeToEdge(statusBarStyle = barStyle, navigationBarStyle = barStyle)
            }

            AtlasTheme(
                darkTheme = uiState.darkMode,
                language = uiState.language
            ) {
                AtlasAppShell(viewModel = viewModel)
            }
        }
    }
}

private fun AppTab.localizedLabel(strings: AtlasUiStrings): String = when (this) {
    AppTab.HOME -> strings.tabHome
    AppTab.INDEX -> strings.tabIndex
    AppTab.LABS -> strings.tabLabs
    AppTab.TOOLS -> strings.tabTools
}

@Composable
private fun AppTabIcon(tab: AppTab, selected: Boolean, contentDescription: String) {
    when (tab) {
        AppTab.HOME -> Icon(
            imageVector = if (selected) Icons.Rounded.Home else Icons.Outlined.Home,
            contentDescription = contentDescription
        )
        AppTab.INDEX -> Icon(
            painter = painterResource(
                if (selected) R.drawable.ic_menu_book else R.drawable.ic_menu_book_outlined
            ),
            contentDescription = contentDescription,
            modifier = Modifier.size(24.dp)
        )
        AppTab.LABS -> Icon(
            painter = painterResource(
                if (selected) R.drawable.ic_science else R.drawable.ic_science_outlined
            ),
            contentDescription = contentDescription,
            modifier = Modifier.size(24.dp)
        )
        AppTab.TOOLS -> Icon(
            imageVector = if (selected) Icons.Rounded.Build else Icons.Outlined.Build,
            contentDescription = contentDescription
        )
    }
}

@Composable
private fun AtlasAppShell(viewModel: AtlasViewModel) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val strings = LocalAtlasStrings.current
    val filteredQuestions = remember(
        state.searchQuery,
        state.questionFilter,
        state.bookmarks,
        state.language
    ) {
        viewModel.filteredQuestions(state)
    }
    val activeQuestion = remember(state.selectedQuestionId) {
        state.selectedQuestionId?.let { AtlasQuestions.get(it) }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useRail = maxWidth >= 840.dp

        Scaffold(
            contentWindowInsets = WindowInsets.safeDrawing,
            containerColor = MaterialTheme.colorScheme.background,
            bottomBar = {
                if (!useRail) {
                    NavigationBar(
                        windowInsets = WindowInsets.navigationBars,
                        containerColor = MaterialTheme.colorScheme.surface,
                        tonalElevation = 3.dp
                    ) {
                        AppTab.entries.forEach { tab ->
                            val selected = state.activeTab == tab && activeQuestion == null
                            val tabLabel = tab.localizedLabel(strings)
                            NavigationBarItem(
                                selected = selected,
                                onClick = { viewModel.selectTab(tab) },
                                icon = {
                                    AppTabIcon(
                                        tab = tab,
                                        selected = selected,
                                        contentDescription = tabLabel
                                    )
                                },
                                label = {
                                    Text(
                                        text = tabLabel,
                                        style = MaterialTheme.typography.labelMedium
                                    )
                                },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = MaterialTheme.colorScheme.primary,
                                    selectedTextColor = MaterialTheme.colorScheme.primary,
                                    indicatorColor = MaterialTheme.colorScheme.primaryContainer
                                ),
                                modifier = Modifier.testTag("nav_tab_${tab.name.lowercase()}")
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (useRail) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surface,
                        modifier = Modifier.windowInsetsPadding(WindowInsets.navigationBars)
                    ) {
                        AppTab.entries.forEach { tab ->
                            val selected = state.activeTab == tab && activeQuestion == null
                            val tabLabel = tab.localizedLabel(strings)
                            NavigationRailItem(
                                selected = selected,
                                onClick = { viewModel.selectTab(tab) },
                                icon = {
                                    AppTabIcon(
                                        tab = tab,
                                        selected = selected,
                                        contentDescription = tabLabel
                                    )
                                },
                                label = {
                                    Text(
                                        text = tabLabel,
                                        style = MaterialTheme.typography.labelSmall
                                    )
                                },
                                modifier = Modifier.testTag("rail_tab_${tab.name.lowercase()}")
                            )
                        }
                    }
                }

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxSize(),
                    contentAlignment = Alignment.TopCenter
                ) {
                    val destinationKey = activeQuestion?.let { "q_${it.id}" } ?: "tab_${state.activeTab.name}"
                    AnimatedContent(
                        targetState = destinationKey,
                        transitionSpec = { fadeIn() togetherWith fadeOut() },
                        label = "atlas_nav"
                    ) { target ->
                        if (target.startsWith("q_") && activeQuestion != null) {
                            QuestionDetailScreen(
                                question = activeQuestion,
                                isBookmarked = activeQuestion.id in state.bookmarks,
                                isLabCompleted = activeQuestion.id in state.completedLabs,
                                labInputs = state.labInputs,
                                labError = state.labError,
                                labEvaluation = state.labEvaluation,
                                selectedPerspectiveIndex = state.selectedPerspectiveIndex,
                                perspectiveNote = state.perspectiveNote,
                                onBack = { viewModel.navigateBack() },
                                onToggleBookmark = { viewModel.toggleBookmark(activeQuestion.id) },
                                onOpenQuestion = { id, push -> viewModel.openQuestion(id, push) },
                                onUpdateLabInput = viewModel::updateLabInput,
                                onCalculateLab = viewModel::calculateLab,
                                onLoadBase = { viewModel.loadLabCase(false) },
                                onLoadAlt = { viewModel.loadLabCase(true) },
                                onClearLab = viewModel::clearLabInputs,
                                onSelectPerspective = viewModel::selectPerspective,
                                onBuildCsv = viewModel::buildActiveLabCsv,
                                onOpenToolSection = viewModel::openToolsSection
                            )
                        } else {
                            when (state.activeTab) {
                                AppTab.HOME -> HomeScreen(
                                    completedLabs = state.completedLabs,
                                    darkMode = state.darkMode,
                                    currentLanguage = state.language,
                                    onToggleDarkMode = viewModel::toggleDarkMode,
                                    onSelectLanguage = viewModel::setLanguage,
                                    onOpenQuestion = { id -> viewModel.openQuestion(id) },
                                    onOpenToolsSection = viewModel::openToolsSection
                                )
                                AppTab.INDEX -> IndexScreen(
                                    questions = filteredQuestions,
                                    searchQuery = state.searchQuery,
                                    activeFilter = state.questionFilter,
                                    completedLabs = state.completedLabs,
                                    bookmarks = state.bookmarks,
                                    onSearchChange = viewModel::setSearchQuery,
                                    onFilterChange = viewModel::setQuestionFilter,
                                    onOpenQuestion = { id -> viewModel.openQuestion(id) }
                                )
                                AppTab.LABS -> LabsScreen(
                                    completedLabs = state.completedLabs,
                                    labFilter = state.labFilter,
                                    onFilterChange = viewModel::setLabFilter,
                                    onOpenQuestion = { id -> viewModel.openQuestion(id) }
                                )
                                AppTab.TOOLS -> ToolsScreen(
                                    section = state.toolSection,
                                    invoiceQtyInput = state.invoiceQtyInput,
                                    invoiceNetText = state.invoiceNetText,
                                    invoiceError = state.invoiceError,
                                    customDrCents = state.customDrCents,
                                    customCrCents = state.customCrCents,
                                    journalDocs = state.journalDocs,
                                    lastJournalFeedback = state.lastJournalFeedback,
                                    lastJournalAccepted = state.lastJournalAccepted,
                                    remainingFractionPct = state.remainingFractionPct,
                                    sourceSearchQuery = state.sourceSearchQuery,
                                    onSectionChange = viewModel::setToolSection,
                                    onInvoiceQtyChange = viewModel::updateInvoiceQty,
                                    onComputeInvoice = viewModel::computeInvoiceLine,
                                    onUpdateCustomJournal = viewModel::updateCustomJournal,
                                    onTestJournalPost = viewModel::testJournalPost,
                                    onNextCustomDocRef = viewModel::nextCustomDocRef,
                                    onClearJournalDocs = viewModel::clearJournalDocs,
                                    onRemainingPctChange = viewModel::setRemainingFractionPct,
                                    onSourceSearchChange = viewModel::setSourceSearchQuery,
                                    onResetProgress = viewModel::resetProgress
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
