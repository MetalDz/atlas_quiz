package com.example.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.core.content.FileProvider
import com.example.R
import com.example.data.AtlasLabEngine
import com.example.data.AtlasLabs
import com.example.data.AtlasQuestions
import com.example.data.AtlasReferences
import com.example.data.AtlasUiStrings
import com.example.model.AppLanguage
import com.example.model.AtlasQuestion
import com.example.model.LabDefinition
import com.example.model.LabEvaluation
import com.example.model.ToolSection
import com.example.ui.components.AtlasDiamondBadge
import com.example.ui.components.LabComparisonTable
import com.example.ui.components.LabNumericDeltaBars
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LocalAtlasColors
import com.example.ui.theme.LocalAtlasLanguage
import com.example.ui.theme.LocalAtlasStrings
import java.io.File

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun QuestionDetailScreen(
    question: AtlasQuestion,
    isBookmarked: Boolean,
    isLabCompleted: Boolean,
    labInputs: List<String>,
    labError: String?,
    labEvaluation: LabEvaluation?,
    selectedPerspectiveIndex: Int?,
    perspectiveNote: String?,
    onBack: () -> Unit,
    onToggleBookmark: () -> Unit,
    onOpenQuestion: (Int, Boolean) -> Unit,
    onUpdateLabInput: (Int, String) -> Unit,
    onCalculateLab: () -> Unit,
    onLoadBase: () -> Unit,
    onLoadAlt: () -> Unit,
    onClearLab: () -> Unit,
    onSelectPerspective: (Int) -> Unit,
    onBuildCsv: () -> Pair<String, String>?,
    onOpenToolSection: (ToolSection) -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }

    val context = LocalContext.current
    val ext = LocalAtlasColors.current
    val strings = LocalAtlasStrings.current
    val language = LocalAtlasLanguage.current
    val layoutDirection = LocalLayoutDirection.current

    val lab = remember(question.id, language) { AtlasLabs.get(question.id, language) }
    val relatedIds = remember(question.id) { AtlasQuestions.relatedIdsFor(question.id) }
    val localizedTitle = remember(question.id, language) { AtlasQuestions.titleFor(question, language) }
    val localizedParagraphs = remember(question.id, language) { AtlasQuestions.paragraphsFor(question, language) }
    val localizedSubtitle = remember(question.id, language) { AtlasQuestions.subtitleFor(question, language) }
    var refsExpanded by remember(question.id) { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .widthIn(max = 840.dp)
    ) {
        // Sticky Top Navigation Bar
        Surface(
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 2.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 6.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier.testTag("detail_back_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = strings.backDesc,
                        tint = MaterialTheme.colorScheme.onSurface
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = strings.questionOfTotal(question.code),
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = localizedSubtitle,
                        style = MaterialTheme.typography.labelSmall.copy(textDirection = TextDirection.Ltr),
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                IconButton(
                    onClick = onToggleBookmark,
                    modifier = Modifier.testTag("detail_bookmark_button")
                ) {
                    Icon(
                        painter = painterResource(
                            if (isBookmarked) R.drawable.ic_bookmark else R.drawable.ic_bookmark_border
                        ),
                        contentDescription = if (isBookmarked) strings.removeBookmarkDesc else strings.addBookmarkDesc,
                        tint = if (isBookmarked) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Question Header & Prev/Next
            item(contentType = "header") {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        if (lab != null) {
                            AtlasDiamondBadge(
                                text = if (isLabCompleted) strings.labCompletedBadge else strings.hasLabBadge,
                                isCompleted = isLabCompleted
                            )
                        } else {
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = MaterialTheme.colorScheme.secondaryContainer
                            ) {
                                Text(
                                    text = if (question.isCodingQuestion) strings.codingBadge else strings.conceptBadge,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                )
                            }
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            if (question.id > 1) {
                                OutlinedButton(
                                    onClick = { onOpenQuestion(question.id - 1, false) },
                                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier.testTag("prev_question_button")
                                ) {
                                    Text(strings.prevBtn, style = MaterialTheme.typography.labelMedium)
                                }
                            }
                            if (question.id < 104) {
                                OutlinedButton(
                                    onClick = { onOpenQuestion(question.id + 1, false) },
                                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier.testTag("next_question_button")
                                ) {
                                    Text(strings.nextBtn, style = MaterialTheme.typography.labelMedium)
                                }
                            }
                        }
                    }
                    Text(
                        text = localizedTitle,
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
            }

            // Paragraphs (with .note styling on index 1 or dark code block on Q59-63)
            item(contentType = "body") {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    localizedParagraphs.forEachIndexed { idx, paragraph ->
                        when {
                            idx == 1 && question.isCodingQuestion -> {
                                CodeSnippetCard(
                                    label = strings.codeSnippetLabel,
                                    copyDesc = strings.copyCodeDesc,
                                    code = paragraph,
                                    onCopy = {
                                        copyToClipboard(
                                            context = context,
                                            label = "atlas_snippet_${question.id}",
                                            content = paragraph,
                                            toastMsg = strings.codeCopiedToast
                                        )
                                    }
                                )
                            }
                            idx == 1 -> {
                                val borderColor = ext.noteBorder
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(ext.noteBg)
                                        .drawBehind {
                                            val lineX = if (layoutDirection == LayoutDirection.Rtl) {
                                                size.width - 2.dp.toPx()
                                            } else {
                                                2.dp.toPx()
                                            }
                                            drawLine(
                                                color = borderColor,
                                                start = Offset(lineX, 0f),
                                                end = Offset(lineX, size.height),
                                                strokeWidth = 4.dp.toPx()
                                            )
                                        }
                                        .padding(start = 16.dp, end = 14.dp, top = 12.dp, bottom = 12.dp)
                                ) {
                                    Text(
                                        text = paragraph,
                                        style = MaterialTheme.typography.bodyLarge,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                            else -> {
                                Text(
                                    text = paragraph,
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = MaterialTheme.colorScheme.onBackground
                                )
                            }
                        }
                    }
                }
            }

            // Contextual deep links for Q07 (Consolidation Worksheet) & Q59-63 (Coding Sandbox)
            if (question.id == 7) {
                item(contentType = "deep_link") {
                    FilledTonalButton(
                        onClick = { onOpenToolSection(ToolSection.CONSOLIDATION) },
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("open_q7_worksheet_button")
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.ic_table_chart),
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.size(8.dp))
                        Text(strings.openWorksheetBtn, style = MaterialTheme.typography.labelLarge)
                    }
                }
            }

            if (question.isCodingQuestion) {
                item(contentType = "deep_link") {
                    FilledTonalButton(
                        onClick = { onOpenToolSection(ToolSection.CODING) },
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("open_coding_sandbox_button")
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.ic_calculate),
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.size(8.dp))
                        Text(strings.openCodingBtn, style = MaterialTheme.typography.labelLarge)
                    }
                }
            }

            // Interactive Lab Card (if question has a lab)
            if (lab != null) {
                item(contentType = "lab") {
                    InteractiveLabSection(
                        lab = lab,
                        language = language,
                        strings = strings,
                        inputs = labInputs,
                        errorMessage = labError,
                        evaluation = labEvaluation,
                        selectedPerspectiveIndex = selectedPerspectiveIndex,
                        perspectiveNote = perspectiveNote,
                        onUpdateInput = onUpdateLabInput,
                        onCalculate = onCalculateLab,
                        onLoadBase = onLoadBase,
                        onLoadAlt = onLoadAlt,
                        onClear = onClearLab,
                        onSelectPerspective = onSelectPerspective,
                        onExportCsv = {
                            val export = onBuildCsv()
                            if (export != null) {
                                shareCsvFile(context, export.first, export.second, strings)
                            }
                        }
                    )
                }
            }

            // Related Questions Chips
            if (relatedIds.isNotEmpty()) {
                item(contentType = "related") {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = strings.relatedQuestionsTitle,
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.secondary
                        )
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            relatedIds.forEach { relId ->
                                val relQ = AtlasQuestions.get(relId)
                                if (relQ != null) {
                                    val relTitle = AtlasQuestions.titleFor(relQ, language)
                                    Surface(
                                        shape = RoundedCornerShape(10.dp),
                                        color = MaterialTheme.colorScheme.surface,
                                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                                        modifier = Modifier
                                            .minimumInteractiveComponentSize()
                                            .clickable { onOpenQuestion(relId, true) }
                                            .testTag("related_q_$relId")
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                                        ) {
                                            Text(
                                                text = strings.qPrefix(relQ.code),
                                                style = MaterialTheme.typography.labelLarge,
                                                color = MaterialTheme.colorScheme.primary
                                            )
                                            Text(
                                                text = relTitle,
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurface,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Expandable References Section
            if (question.refIds.isNotEmpty()) {
                item(contentType = "refs") {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.fillMaxWidth()) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { refsExpanded = !refsExpanded }
                                    .padding(horizontal = 14.dp, vertical = 14.dp)
                                    .testTag("references_accordion_toggle"),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = strings.referencesToggle(question.refIds.size),
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Icon(
                                    painter = painterResource(
                                        if (refsExpanded) R.drawable.ic_expand_less else R.drawable.ic_expand_more
                                    ),
                                    contentDescription = if (refsExpanded) strings.hideRefsDesc else strings.showRefsDesc,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(22.dp)
                                )
                            }
                            AnimatedVisibility(visible = refsExpanded) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(start = 14.dp, end = 14.dp, bottom = 14.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                                    question.refIds.forEach { refId ->
                                        val ref = AtlasReferences.get(refId)
                                        if (ref != null) {
                                            Row(
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .minimumInteractiveComponentSize()
                                                    .clip(RoundedCornerShape(8.dp))
                                                    .clickable(enabled = ref.url.isNotBlank()) {
                                                        openExternalUrl(context, ref.url, strings.openLinkErrorToast)
                                                    }
                                                    .padding(vertical = 8.dp),
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                                            ) {
                                                Text(
                                                    text = "[${ref.id}]",
                                                    style = MaterialTheme.typography.labelMedium.copy(
                                                        fontFamily = JetBrainsMonoFontFamily,
                                                        textDirection = TextDirection.Ltr
                                                    ),
                                                    color = MaterialTheme.colorScheme.primary
                                                )
                                                Text(
                                                    text = ref.label,
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = if (ref.url.isNotBlank()) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                                                    modifier = Modifier.weight(1f)
                                                )
                                                if (ref.url.isNotBlank()) {
                                                    Icon(
                                                        painter = painterResource(R.drawable.ic_open_in_new),
                                                        contentDescription = strings.openLinkDesc,
                                                        tint = MaterialTheme.colorScheme.primary,
                                                        modifier = Modifier.size(16.dp)
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            item(contentType = "spacer") { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}

@Composable
private fun CodeSnippetCard(
    label: String,
    copyDesc: String,
    code: String,
    onCopy: () -> Unit
) {
    val ext = LocalAtlasColors.current
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(ext.codeBg)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 14.dp, end = 6.dp, top = 4.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = ext.headerMuted
            )
            IconButton(
                onClick = onCopy,
                modifier = Modifier.testTag("copy_snippet_button")
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_content_copy),
                    contentDescription = copyDesc,
                    tint = ext.headerMuted,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
        Text(
            text = code,
            style = MaterialTheme.typography.bodySmall.copy(
                fontFamily = JetBrainsMonoFontFamily,
                textDirection = TextDirection.Ltr
            ),
            color = ext.codeText,
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(start = 14.dp, end = 14.dp, bottom = 14.dp)
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun InteractiveLabSection(
    lab: LabDefinition,
    language: AppLanguage,
    strings: AtlasUiStrings,
    inputs: List<String>,
    errorMessage: String?,
    evaluation: LabEvaluation?,
    selectedPerspectiveIndex: Int?,
    perspectiveNote: String?,
    onUpdateInput: (Int, String) -> Unit,
    onCalculate: () -> Unit,
    onLoadBase: () -> Unit,
    onLoadAlt: () -> Unit,
    onClear: () -> Unit,
    onSelectPerspective: (Int) -> Unit,
    onExportCsv: () -> Unit
) {
    val ext = LocalAtlasColors.current
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.5.dp, ext.noteBorder.copy(alpha = 0.55f)),
        tonalElevation = 1.dp,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("interactive_lab_card")
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                AtlasDiamondBadge(text = strings.labLabelPrefix(lab.id), isCompleted = evaluation != null)
                Text(
                    text = lab.title,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.weight(1f)
                )
            }

            Text(
                text = strings.labStepsGuide,
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.primary
            )

            Surface(
                shape = RoundedCornerShape(10.dp),
                color = ext.noteBg
            ) {
                Text(
                    text = strings.labChangeHint(
                        lab.fields[lab.altFieldIndex],
                        AtlasLabEngine.formatInput(lab.baseValues[lab.altFieldIndex]),
                        AtlasLabEngine.formatInput(lab.altFieldValue)
                    ),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(10.dp)
                )
            }

            // Special Perspective Switchers for Lab 102 & Lab 103
            if (lab.id == 102 || lab.id == 103) {
                val labels = if (lab.id == 102) {
                    AtlasLabs.lab102Perspectives
                } else {
                    AtlasLabs.lab103PerspectivesFor(language).map { it.label }
                }
                val heading = if (lab.id == 102) strings.lab102Heading else strings.lab103Heading
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = ext.amberBg.copy(alpha = 0.65f),
                    border = BorderStroke(1.dp, ext.amber.copy(alpha = 0.35f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = heading,
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            labels.forEachIndexed { idx, label ->
                                val active = selectedPerspectiveIndex == idx
                                if (active) {
                                    Button(
                                        onClick = { onSelectPerspective(idx) },
                                        shape = RoundedCornerShape(10.dp),
                                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                                        modifier = Modifier.testTag("perspective_btn_$idx")
                                    ) {
                                        Text(label, style = MaterialTheme.typography.labelMedium)
                                    }
                                } else {
                                    OutlinedButton(
                                        onClick = { onSelectPerspective(idx) },
                                        shape = RoundedCornerShape(10.dp),
                                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                                        modifier = Modifier.testTag("perspective_btn_$idx")
                                    ) {
                                        Text(label, style = MaterialTheme.typography.labelMedium)
                                    }
                                }
                            }
                        }
                        Text(
                            text = if (!perspectiveNote.isNullOrBlank()) {
                                perspectiveNote
                            } else if (lab.id == 102) {
                                strings.lab102DefaultHint
                            } else {
                                strings.lab103DefaultHint
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = if (!perspectiveNote.isNullOrBlank()) {
                                MaterialTheme.colorScheme.onSurface
                            } else {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            }
                        )
                    }
                }
            }

            // Input Fields Grid (2 columns, crisp cream-tinted LTR numeric fields)
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                lab.fields.chunked(2).forEachIndexed { rowIdx, pair ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        pair.forEachIndexed { colIdx, fieldLabel ->
                            val idx = rowIdx * 2 + colIdx
                            val isAltSuggested = idx == lab.altFieldIndex
                            val allowsNegative = fieldLabel.contains("±")
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = fieldLabel,
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = if (isAltSuggested) FontWeight.Bold else FontWeight.Medium,
                                    color = if (isAltSuggested) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis
                                )
                                OutlinedTextField(
                                    value = inputs.getOrElse(idx) { "" },
                                    onValueChange = { onUpdateInput(idx, it) },
                                    singleLine = true,
                                    textStyle = MaterialTheme.typography.bodyMedium.copy(
                                        fontFamily = JetBrainsMonoFontFamily,
                                        textDirection = TextDirection.Ltr
                                    ),
                                    keyboardOptions = KeyboardOptions(
                                        keyboardType = if (allowsNegative) KeyboardType.Text else KeyboardType.Decimal
                                    ),
                                    shape = RoundedCornerShape(10.dp),
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedContainerColor = ext.inputBg,
                                        unfocusedContainerColor = ext.inputBg,
                                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                                        unfocusedBorderColor = if (isAltSuggested) ext.noteBorder else ext.inputBorder
                                    ),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("lab_input_$idx")
                                )
                            }
                        }
                        if (pair.size == 1) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }

            // Action Buttons Row
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = onCalculate,
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.testTag("lab_calculate_button")
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_calculate),
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.size(6.dp))
                    Text(strings.btnCalculate, style = MaterialTheme.typography.labelLarge)
                }
                FilledTonalButton(
                    onClick = onLoadAlt,
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.filledTonalButtonColors(
                        containerColor = ext.amberBg,
                        contentColor = ext.amber
                    ),
                    modifier = Modifier.testTag("lab_alt_button")
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_swap_horiz),
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.size(4.dp))
                    Text(strings.btnTryAlt, style = MaterialTheme.typography.labelLarge)
                }
                OutlinedButton(
                    onClick = onLoadBase,
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.testTag("lab_base_button")
                ) {
                    Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.size(4.dp))
                    Text(strings.btnResetBase, style = MaterialTheme.typography.labelMedium)
                }
                TextButton(
                    onClick = onClear,
                    modifier = Modifier.testTag("lab_clear_button")
                ) {
                    Text(strings.btnClear, style = MaterialTheme.typography.labelMedium)
                }
            }

            // Validation Error Banner
            if (!errorMessage.isNullOrBlank()) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = ext.errorBg,
                    border = BorderStroke(1.dp, ext.errorText.copy(alpha = 0.3f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("lab_error_banner")
                ) {
                    Text(
                        text = errorMessage,
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.SemiBold,
                        color = ext.errorText,
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }

            // Comparison Results Table & Delta Bar Chart
            if (evaluation != null) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.testTag("lab_results_container")
                ) {
                    LabComparisonTable(
                        headers = lab.headers,
                        baseOutputs = evaluation.baseOutputs,
                        trialOutputs = evaluation.trialOutputs
                    )

                    val sep = if (language == AppLanguage.AR) "، " else ", "
                    Text(
                        text = if (evaluation.changedFields.isNotEmpty()) {
                            strings.changedFieldsPrefix(evaluation.changedFields.joinToString(sep))
                        } else {
                            strings.baseResultHint
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    LabNumericDeltaBars(
                        headers = lab.headers,
                        baseOutputs = evaluation.baseOutputs,
                        trialOutputs = evaluation.trialOutputs
                    )

                    OutlinedButton(
                        onClick = onExportCsv,
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.testTag("lab_export_csv_button")
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.ic_file_download),
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.size(6.dp))
                        Text(strings.btnExportCsv, style = MaterialTheme.typography.labelLarge)
                    }
                }
            }
        }
    }
}

private fun copyToClipboard(context: Context, label: String, content: String, toastMsg: String) {
    val cb = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
    cb.setPrimaryClip(ClipData.newPlainText(label, content))
    Toast.makeText(context, toastMsg, Toast.LENGTH_SHORT).show()
}

private fun openExternalUrl(context: Context, url: String, errorToast: String) {
    runCatching {
        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
    }.onFailure {
        Toast.makeText(context, errorToast, Toast.LENGTH_SHORT).show()
    }
}

private fun shareCsvFile(
    context: Context,
    filename: String,
    csvContent: String,
    strings: AtlasUiStrings
) {
    runCatching {
        val dir = File(context.cacheDir, "exports").apply { mkdirs() }
        val file = File(dir, filename)
        file.writeText(csvContent, Charsets.UTF_8)
        val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/csv"
            putExtra(Intent.EXTRA_STREAM, uri)
            putExtra(Intent.EXTRA_SUBJECT, filename)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        context.startActivity(Intent.createChooser(intent, strings.csvShareTitle(filename)))
    }.onFailure {
        Toast.makeText(context, strings.exportErrorToast, Toast.LENGTH_SHORT).show()
    }
}
