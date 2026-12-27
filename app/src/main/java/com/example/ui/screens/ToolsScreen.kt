package com.example.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Search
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
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.AtlasBasicsData
import com.example.data.AtlasLabEngine
import com.example.data.AtlasQuestions
import com.example.data.AtlasReferences
import com.example.model.ConsolidationRow
import com.example.model.JournalDocResult
import com.example.model.ToolSection
import com.example.ui.components.AtlasEmptyState
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LocalAtlasColors
import com.example.ui.theme.LocalAtlasStrings
import kotlin.math.abs
import kotlin.math.roundToLong

@Composable
fun ToolsScreen(
    section: ToolSection,
    // Coding sandbox state
    invoiceQtyInput: String,
    invoiceNetText: String?,
    invoiceError: String?,
    customDrCents: String,
    customCrCents: String,
    journalDocs: List<JournalDocResult>,
    lastJournalFeedback: String?,
    lastJournalAccepted: Boolean?,
    // Consolidation worksheet state
    remainingFractionPct: Float,
    // Sources search
    sourceSearchQuery: String,
    // Callbacks
    onSectionChange: (ToolSection) -> Unit,
    onInvoiceQtyChange: (String) -> Unit,
    onComputeInvoice: () -> Unit,
    onUpdateCustomJournal: (String, String) -> Unit,
    onTestJournalPost: (String, Long, Long) -> Unit,
    onNextCustomDocRef: () -> String,
    onClearJournalDocs: () -> Unit,
    onRemainingPctChange: (Float) -> Unit,
    onSourceSearchChange: (String) -> Unit,
    onResetProgress: () -> Unit,
    modifier: Modifier = Modifier
) {
    val strings = LocalAtlasStrings.current

    Column(
        modifier = modifier
            .fillMaxSize()
            .widthIn(max = 840.dp)
    ) {
        Surface(
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 1.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = strings.toolsTitle,
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
                SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                    ToolSection.entries.forEachIndexed { idx, item ->
                        val itemLabel = when (item) {
                            ToolSection.CODING -> strings.toolCoding
                            ToolSection.CONSOLIDATION -> strings.toolConsolidation
                            ToolSection.SOURCES -> strings.toolSources
                        }
                        SegmentedButton(
                            shape = SegmentedButtonDefaults.itemShape(
                                index = idx,
                                count = ToolSection.entries.size
                            ),
                            selected = section == item,
                            onClick = { onSectionChange(item) },
                            modifier = Modifier.testTag("tool_tab_${item.name.lowercase()}")
                        ) {
                            Text(
                                text = itemLabel,
                                style = MaterialTheme.typography.labelMedium,
                                maxLines = 1
                            )
                        }
                    }
                }
            }
        }

        when (section) {
            ToolSection.CODING -> CodingSandboxContent(
                invoiceQtyInput = invoiceQtyInput,
                invoiceNetText = invoiceNetText,
                invoiceError = invoiceError,
                customDrCents = customDrCents,
                customCrCents = customCrCents,
                journalDocs = journalDocs,
                lastJournalFeedback = lastJournalFeedback,
                lastJournalAccepted = lastJournalAccepted,
                onInvoiceQtyChange = onInvoiceQtyChange,
                onComputeInvoice = onComputeInvoice,
                onUpdateCustomJournal = onUpdateCustomJournal,
                onTestJournalPost = onTestJournalPost,
                onNextCustomDocRef = onNextCustomDocRef,
                onClearJournalDocs = onClearJournalDocs
            )
            ToolSection.CONSOLIDATION -> ConsolidationWorksheetContent(
                remainingFractionPct = remainingFractionPct,
                onRemainingPctChange = onRemainingPctChange
            )
            ToolSection.SOURCES -> SourcesAndPracticeContent(
                searchQuery = sourceSearchQuery,
                onSearchChange = onSourceSearchChange,
                onResetProgress = onResetProgress
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun CodingSandboxContent(
    invoiceQtyInput: String,
    invoiceNetText: String?,
    invoiceError: String?,
    customDrCents: String,
    customCrCents: String,
    journalDocs: List<JournalDocResult>,
    lastJournalFeedback: String?,
    lastJournalAccepted: Boolean?,
    onInvoiceQtyChange: (String) -> Unit,
    onComputeInvoice: () -> Unit,
    onUpdateCustomJournal: (String, String) -> Unit,
    onTestJournalPost: (String, Long, Long) -> Unit,
    onNextCustomDocRef: () -> String,
    onClearJournalDocs: () -> Unit
) {
    val context = LocalContext.current
    val ext = LocalAtlasColors.current
    val strings = LocalAtlasStrings.current
    var sourceTab by remember { mutableIntStateOf(0) } // 0 = basics.html, 1 = basics.py

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // 1. basics.html simulator
        item(contentType = "invoice_sim") {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = strings.invoiceSimTitle,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.secondary
                    )
                    Text(
                        text = strings.invoiceSimDesc,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedTextField(
                            value = invoiceQtyInput,
                            onValueChange = onInvoiceQtyChange,
                            label = { Text(strings.invoiceQtyLabel) },
                            singleLine = true,
                            textStyle = MaterialTheme.typography.bodyMedium.copy(
                                fontFamily = JetBrainsMonoFontFamily,
                                textDirection = TextDirection.Ltr
                            ),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedContainerColor = ext.inputBg,
                                unfocusedContainerColor = ext.inputBg
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("basics_qty_input")
                        )
                        Button(
                            onClick = onComputeInvoice,
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.testTag("basics_calc_button")
                        ) {
                            Text(strings.btnCalculate)
                        }
                    }
                    if (!invoiceError.isNullOrBlank()) {
                        Text(
                            text = invoiceError,
                            style = MaterialTheme.typography.bodySmall,
                            color = ext.errorText
                        )
                    } else if (!invoiceNetText.isNullOrBlank()) {
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = ext.diffBg,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = strings.invoiceTotalLabel,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = ext.diffText
                                )
                                Text(
                                    text = invoiceNetText,
                                    style = MaterialTheme.typography.headlineSmall.copy(
                                        fontFamily = JetBrainsMonoFontFamily,
                                        textDirection = TextDirection.Ltr
                                    ),
                                    color = ext.diffText
                                )
                            }
                        }
                    }
                }
            }
        }

        // 2. basics.py SQLite Double-Entry Validator Simulator
        item(contentType = "journal_sim") {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = strings.journalSimTitle,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.secondary
                    )
                    Text(
                        text = strings.journalSimDesc,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedTextField(
                            value = customDrCents,
                            onValueChange = { onUpdateCustomJournal(it, customCrCents) },
                            label = { Text(strings.drCentsLabel) },
                            singleLine = true,
                            textStyle = MaterialTheme.typography.bodySmall.copy(
                                fontFamily = JetBrainsMonoFontFamily,
                                textDirection = TextDirection.Ltr
                            ),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedContainerColor = ext.inputBg,
                                unfocusedContainerColor = ext.inputBg
                            ),
                            modifier = Modifier.weight(1f)
                        )
                        OutlinedTextField(
                            value = customCrCents,
                            onValueChange = { onUpdateCustomJournal(customDrCents, it) },
                            label = { Text(strings.crCentsLabel) },
                            singleLine = true,
                            textStyle = MaterialTheme.typography.bodySmall.copy(
                                fontFamily = JetBrainsMonoFontFamily,
                                textDirection = TextDirection.Ltr
                            ),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedContainerColor = ext.inputBg,
                                unfocusedContainerColor = ext.inputBg
                            ),
                            modifier = Modifier.weight(1f)
                        )
                    }
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(
                            onClick = { onTestJournalPost("J1", 5970L, 5970L) },
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.testTag("test_j1_button")
                        ) {
                            Text(strings.testJ1Btn)
                        }
                        FilledTonalButton(
                            onClick = { onTestJournalPost("J2", 5970L, 5969L) },
                            colors = ButtonDefaults.filledTonalButtonColors(
                                containerColor = ext.errorBg,
                                contentColor = ext.errorText
                            ),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.testTag("test_j2_button")
                        ) {
                            Text(strings.testJ2Btn)
                        }
                        OutlinedButton(
                            onClick = {
                                val dr = AtlasQuestions.normalizeArabicSearch(customDrCents).toLongOrNull() ?: 0L
                                val cr = AtlasQuestions.normalizeArabicSearch(customCrCents).toLongOrNull() ?: 0L
                                onTestJournalPost(onNextCustomDocRef(), dr, cr)
                            },
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.testTag("post_custom_journal_button")
                        ) {
                            Text(strings.postCustomBtn)
                        }
                        IconButton(
                            onClick = onClearJournalDocs,
                            modifier = Modifier.testTag("clear_journal_docs_button")
                        ) {
                            Icon(
                                painter = painterResource(R.drawable.ic_delete_outline),
                                contentDescription = strings.clearDocsDesc,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                    }
                    if (!lastJournalFeedback.isNullOrBlank()) {
                        val isPositive = lastJournalAccepted == true
                        val isNeutral = lastJournalAccepted == null
                        val bgColor = when {
                            isNeutral -> ext.noteBg
                            isPositive -> ext.diffBg
                            else -> ext.errorBg
                        }
                        val fgColor = when {
                            isNeutral -> MaterialTheme.colorScheme.onSurfaceVariant
                            isPositive -> ext.diffText
                            else -> ext.errorText
                        }
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = bgColor,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("journal_feedback_banner")
                        ) {
                            Text(
                                text = lastJournalFeedback,
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.SemiBold,
                                color = fgColor,
                                modifier = Modifier.padding(10.dp)
                            )
                        }
                    }
                    if (journalDocs.isNotEmpty()) {
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            journalDocs.forEach { doc ->
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = ext.noteBg,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(
                                        modifier = Modifier.padding(10.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        if (doc.accepted) {
                                            Icon(
                                                imageVector = Icons.Rounded.CheckCircle,
                                                contentDescription = null,
                                                tint = ext.diffText,
                                                modifier = Modifier.size(18.dp)
                                            )
                                        } else {
                                            Icon(
                                                painter = painterResource(R.drawable.ic_error_outline),
                                                contentDescription = null,
                                                tint = ext.errorText,
                                                modifier = Modifier.size(18.dp)
                                            )
                                        }
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = "${doc.docRef} — ${if (doc.accepted) strings.journalSavedStatus else strings.journalRolledBackStatus}",
                                                style = MaterialTheme.typography.labelMedium,
                                                color = MaterialTheme.colorScheme.onSurface
                                            )
                                            Text(
                                                text = "DR ${doc.totalDrCents} | CR ${doc.totalCrCents}",
                                                style = MaterialTheme.typography.labelSmall.copy(
                                                    fontFamily = JetBrainsMonoFontFamily,
                                                    textDirection = TextDirection.Ltr
                                                ),
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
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

        // 3. Full Source Code Viewer (basics.html & basics.py)
        item(contentType = "source_viewer") {
            val code = if (sourceTab == 0) AtlasBasicsData.basicsHtmlSource else AtlasBasicsData.basicsPythonSource
            val fileName = if (sourceTab == 0) "basics.html" else "basics.py"
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = ext.codeBg,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf("basics.html", "basics.py").forEachIndexed { idx, label ->
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = if (sourceTab == idx) ext.noteBorder else Color.White.copy(alpha = 0.1f),
                                    modifier = Modifier.clickable { sourceTab = idx }
                                ) {
                                    Text(
                                        text = label,
                                        style = MaterialTheme.typography.labelMedium.copy(
                                            fontFamily = JetBrainsMonoFontFamily,
                                            textDirection = TextDirection.Ltr
                                        ),
                                        color = Color.White,
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                                    )
                                }
                            }
                        }
                        IconButton(
                            onClick = {
                                val cb = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                                cb.setPrimaryClip(ClipData.newPlainText(fileName, code))
                                Toast.makeText(context, strings.copiedFileToast(fileName), Toast.LENGTH_SHORT).show()
                            }
                        ) {
                            Icon(
                                painter = painterResource(R.drawable.ic_content_copy),
                                contentDescription = strings.copyCodeDesc,
                                tint = ext.headerMuted,
                                modifier = Modifier.size(20.dp)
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
                    )
                }
            }
        }
    }
}

@Composable
private fun ConsolidationWorksheetContent(
    remainingFractionPct: Float,
    onRemainingPctChange: (Float) -> Unit
) {
    val ext = LocalAtlasColors.current
    val strings = LocalAtlasStrings.current
    // Intercompany sale = 120, cost = 90 => total unrealized profit = 30
    val remainingRatio = remainingFractionPct / 100.0
    val unrealizedProfit = 30.0 * remainingRatio
    val subInventory = 120.0 * remainingRatio

    val rows = remember(remainingFractionPct, strings.wsRows) {
        val labels = strings.wsRows
        listOf(
            ConsolidationRow(labels[0], 500.0, 300.0, -120.0, 0.0, 680.0),
            ConsolidationRow(labels[1], 350.0, 200.0, -120.0, unrealizedProfit, 430.0 + unrealizedProfit),
            ConsolidationRow(labels[2], 150.0, 100.0, 0.0, -unrealizedProfit, 250.0 - unrealizedProfit, isHighlight = true),
            ConsolidationRow(labels[3], 0.0, subInventory, 0.0, -unrealizedProfit, subInventory - unrealizedProfit),
            ConsolidationRow(labels[4], 50.0, 0.0, -50.0, 0.0, 0.0),
            ConsolidationRow(labels[5], 0.0, 50.0, -50.0, 0.0, 0.0)
        )
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item(contentType = "worksheet_table") {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = strings.wsTitle,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.secondary
                    )
                    Text(
                        text = strings.wsDesc,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        val isThird = abs(remainingFractionPct - 33.3333f) < 1f
                        val isHalf = abs(remainingFractionPct - 50f) < 1f
                        if (isThird) {
                            Button(
                                onClick = { onRemainingPctChange(33.3333f) },
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.weight(1f).testTag("consolidation_third_btn")
                            ) { Text(strings.wsThirdBtn, maxLines = 1) }
                        } else {
                            OutlinedButton(
                                onClick = { onRemainingPctChange(33.3333f) },
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.weight(1f).testTag("consolidation_third_btn")
                            ) { Text(strings.wsThirdBtn, maxLines = 1) }
                        }
                        if (isHalf) {
                            Button(
                                onClick = { onRemainingPctChange(50f) },
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.weight(1f).testTag("consolidation_half_btn")
                            ) { Text(strings.wsHalfBtn, maxLines = 1) }
                        } else {
                            OutlinedButton(
                                onClick = { onRemainingPctChange(50f) },
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.weight(1f).testTag("consolidation_half_btn")
                            ) { Text(strings.wsHalfBtn, maxLines = 1) }
                        }
                    }

                    Column {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(strings.wsRemainingLabel, style = MaterialTheme.typography.labelMedium)
                            Text(
                                text = "${AtlasLabEngine.formatNumber(remainingFractionPct.toDouble())}%  (${strings.wsDeferredProfitLabel(AtlasLabEngine.formatNumber(unrealizedProfit))})",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        Slider(
                            value = remainingFractionPct,
                            onValueChange = { onRemainingPctChange((it * 3f).roundToLong() / 3f) },
                            valueRange = 0f..100f
                        )
                    }

                    // Table (horizontally scrollable on compact phones for clean readability)
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(12.dp))
                            .horizontalScroll(rememberScrollState())
                    ) {
                        Row(
                            modifier = Modifier
                                .background(ext.noteBg)
                                .padding(horizontal = 10.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            WorksheetHeaderCell(strings.wsColItem, 128.dp)
                            WorksheetHeaderCell(strings.wsColParent, 62.dp)
                            WorksheetHeaderCell(strings.wsColSub, 62.dp)
                            WorksheetHeaderCell(strings.wsColElim, 68.dp)
                            WorksheetHeaderCell(strings.wsColAdj, 64.dp)
                            WorksheetHeaderCell(strings.wsColConsol, 68.dp, isPrimary = true)
                        }
                        rows.forEach { row ->
                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                            Row(
                                modifier = Modifier
                                    .background(if (row.isHighlight) ext.diffBg.copy(alpha = 0.65f) else Color.Transparent)
                                    .padding(horizontal = 10.dp, vertical = 9.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = row.account,
                                    style = MaterialTheme.typography.bodySmall,
                                    fontWeight = if (row.isHighlight) FontWeight.Bold else FontWeight.Medium,
                                    modifier = Modifier.widthIn(min = 128.dp, max = 128.dp)
                                )
                                WorksheetValueCell(row.parent, 62.dp)
                                WorksheetValueCell(row.subsidiary, 62.dp)
                                WorksheetValueCell(row.elimination, 68.dp)
                                WorksheetValueCell(row.adjustment, 64.dp, showSign = true)
                                WorksheetValueCell(row.consolidated, 68.dp, isBold = true, isPrimary = row.isHighlight)
                            }
                        }
                    }
                }
            }
        }

        // 4-step review checklist (PDF p.60)
        item(contentType = "worksheet_checklist") {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = ext.noteBg,
                border = BorderStroke(1.dp, ext.noteBorder.copy(alpha = 0.4f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = strings.wsReviewTitle,
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.secondary
                    )
                    strings.wsChecklist.forEach { step ->
                        Text(
                            text = step,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun WorksheetHeaderCell(text: String, width: Dp, isPrimary: Boolean = false) {
    Text(
        text = text,
        style = MaterialTheme.typography.labelSmall,
        fontWeight = FontWeight.Bold,
        color = if (isPrimary) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondary,
        textAlign = TextAlign.Center,
        modifier = Modifier.widthIn(min = width, max = width)
    )
}

@Composable
private fun WorksheetValueCell(
    value: Double,
    width: Dp,
    isBold: Boolean = false,
    isPrimary: Boolean = false,
    showSign: Boolean = false
) {
    val ext = LocalAtlasColors.current
    val formatted = AtlasLabEngine.formatNumber(value)
    val display = if (showSign && value > 0.001) "+$formatted" else formatted
    Text(
        text = display,
        style = MaterialTheme.typography.bodySmall.copy(textDirection = TextDirection.Ltr),
        fontWeight = if (isBold) FontWeight.Bold else FontWeight.Normal,
        color = if (isPrimary) ext.diffText else MaterialTheme.colorScheme.onSurface,
        textAlign = TextAlign.Center,
        modifier = Modifier.widthIn(min = width, max = width)
    )
}

@Composable
private fun SourcesAndPracticeContent(
    searchQuery: String,
    onSearchChange: (String) -> Unit,
    onResetProgress: () -> Unit
) {
    val context = LocalContext.current
    val ext = LocalAtlasColors.current
    val strings = LocalAtlasStrings.current
    val normalized = remember(searchQuery) { AtlasQuestions.normalizeArabicSearch(searchQuery) }
    val filteredRefs = remember(normalized) {
        AtlasReferences.all.values.filter { ref ->
            normalized.isEmpty() ||
                ref.id == normalized ||
                AtlasQuestions.normalizeArabicSearch(ref.label).contains(normalized)
        }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Professional practice & IFRS 18 card (PDF p.59)
        item(contentType = "practice_notes") {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = ext.amberBg.copy(alpha = 0.55f),
                border = BorderStroke(1.dp, ext.amber.copy(alpha = 0.35f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = strings.practiceTitle,
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    strings.practiceNotes.forEach { note ->
                        Text(
                            text = "• $note",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }

        // Start guide summary (START.txt)
        item(contentType = "start_guide") {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = ext.noteBg,
                border = BorderStroke(1.dp, ext.noteBorder.copy(alpha = 0.4f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = strings.startGuideTitle,
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.weight(1f)
                        )
                        OutlinedButton(
                            onClick = {
                                onResetProgress()
                                Toast.makeText(context, strings.resetProgressToast, Toast.LENGTH_SHORT).show()
                            },
                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier.testTag("reset_progress_button")
                        ) {
                            Text(strings.resetProgressBtn, style = MaterialTheme.typography.labelSmall)
                        }
                    }
                    strings.startGuideNotes.forEach { line ->
                        Text(
                            text = "• $line",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }

        // Reference Search Header
        item(contentType = "refs_header") {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = strings.refsDirTitle(filteredRefs.size),
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = strings.refsDirSub,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = onSearchChange,
                    placeholder = { Text(strings.refsSearchPlaceholder) },
                    leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = strings.searchDesc) },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { onSearchChange("") }) {
                                Icon(Icons.Rounded.Close, contentDescription = strings.clearSearchDesc)
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }

        if (filteredRefs.isEmpty()) {
            item(contentType = "empty") {
                AtlasEmptyState(
                    title = strings.refsEmptyTitle,
                    subtitle = strings.refsEmptySub
                )
            }
        } else {
            items(
                items = filteredRefs,
                key = { "ref_${it.id}" },
                contentType = { "ref_card" }
            ) { ref ->
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(enabled = ref.url.isNotBlank()) {
                            runCatching {
                                context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(ref.url)))
                            }.onFailure {
                                Toast.makeText(context, strings.openLinkErrorToast, Toast.LENGTH_SHORT).show()
                            }
                        }
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = MaterialTheme.colorScheme.primaryContainer
                        ) {
                            Text(
                                text = ref.id,
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontFamily = JetBrainsMonoFontFamily,
                                    textDirection = TextDirection.Ltr
                                ),
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                        Text(
                            text = ref.label,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface,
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
        item(contentType = "spacer") { Spacer(modifier = Modifier.height(12.dp)) }
    }
}
