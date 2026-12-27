package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.ArrowDropDown
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.AtlasLabs
import com.example.model.AppLanguage
import com.example.model.ToolSection
import com.example.ui.components.AtlasDiamondBadge
import com.example.ui.components.AtlasHeroBackdrop
import com.example.ui.components.AtlasProgressCard
import com.example.ui.theme.LocalAtlasColors
import com.example.ui.theme.LocalAtlasStrings

@Composable
fun HomeScreen(
    completedLabs: Set<Int>,
    darkMode: Boolean,
    currentLanguage: AppLanguage,
    onToggleDarkMode: () -> Unit,
    onSelectLanguage: (AppLanguage) -> Unit,
    onOpenQuestion: (Int) -> Unit,
    onOpenToolsSection: (ToolSection) -> Unit,
    modifier: Modifier = Modifier
) {
    val ext = LocalAtlasColors.current
    val strings = LocalAtlasStrings.current
    var langMenuExpanded by remember { mutableStateOf(false) }
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .widthIn(max = 840.dp),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Editorial Hero Cover
        item(key = "hero") {
            AtlasHeroBackdrop {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = strings.brandTitle,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.ExtraBold,
                                color = ext.headerText
                            )
                            Text(
                                text = strings.heroEyebrow,
                                style = MaterialTheme.typography.labelSmall,
                                color = ext.headerMuted
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = strings.heroMeta,
                                style = MaterialTheme.typography.bodySmall,
                                color = ext.headerText.copy(alpha = 0.85f)
                            )
                        }
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            // Live AR / EN / FR language selector dropdown (48dp touch target)
                            Box {
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = Color.White.copy(alpha = 0.14f),
                                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.3f)),
                                    modifier = Modifier
                                        .minimumInteractiveComponentSize()
                                        .clickable { langMenuExpanded = true }
                                        .semantics { contentDescription = strings.switchLangDesc }
                                        .testTag("language_toggle_button")
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.padding(start = 10.dp, end = 4.dp, top = 6.dp, bottom = 6.dp)
                                    ) {
                                        Text(
                                            text = currentLanguage.shortPill,
                                            style = MaterialTheme.typography.labelMedium,
                                            fontWeight = FontWeight.Bold,
                                            color = ext.headerText
                                        )
                                        Icon(
                                            imageVector = Icons.Rounded.ArrowDropDown,
                                            contentDescription = null,
                                            tint = ext.headerText,
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }
                                }
                                DropdownMenu(
                                    expanded = langMenuExpanded,
                                    onDismissRequest = { langMenuExpanded = false }
                                ) {
                                    AppLanguage.entries.forEach { lang ->
                                        val isSelected = lang == currentLanguage
                                        DropdownMenuItem(
                                            text = {
                                                Row(
                                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                                    verticalAlignment = Alignment.CenterVertically
                                                ) {
                                                    Text(
                                                        text = lang.shortPill,
                                                        style = MaterialTheme.typography.labelMedium,
                                                        fontWeight = FontWeight.Bold,
                                                        color = MaterialTheme.colorScheme.primary
                                                    )
                                                    Text(
                                                        text = lang.nativeLabel,
                                                        style = MaterialTheme.typography.bodyMedium,
                                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                                        color = MaterialTheme.colorScheme.onSurface
                                                    )
                                                }
                                            },
                                            trailingIcon = if (isSelected) {
                                                {
                                                    Icon(
                                                        imageVector = Icons.Rounded.Check,
                                                        contentDescription = null,
                                                        tint = MaterialTheme.colorScheme.primary,
                                                        modifier = Modifier.size(18.dp)
                                                    )
                                                }
                                            } else null,
                                            onClick = {
                                                langMenuExpanded = false
                                                onSelectLanguage(lang)
                                            },
                                            modifier = Modifier.testTag("language_option_${lang.code}")
                                        )
                                    }
                                }
                            }
                            IconButton(
                                onClick = onToggleDarkMode,
                                modifier = Modifier.testTag("theme_toggle_button")
                            ) {
                                Icon(
                                    painter = painterResource(
                                        if (darkMode) R.drawable.ic_light_mode else R.drawable.ic_dark_mode
                                    ),
                                    contentDescription = if (darkMode) strings.lightModeDesc else strings.darkModeDesc,
                                    tint = ext.headerText
                                )
                            }
                        }
                    }

                    Text(
                        text = strings.heroHeadline,
                        style = MaterialTheme.typography.displaySmall,
                        color = ext.headerText
                    )

                    Text(
                        text = strings.heroBody,
                        style = MaterialTheme.typography.bodyMedium,
                        color = ext.headerText.copy(alpha = 0.88f)
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Button(
                            onClick = { onOpenQuestion(42) },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = ext.noteBorder,
                                contentColor = Color.White
                            ),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.testTag("start_lab_42_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.PlayArrow,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.size(6.dp))
                            Text(strings.heroCta, style = MaterialTheme.typography.labelLarge)
                        }
                    }
                }
            }
        }

        // Progress tracker
        item(key = "progress") {
            AtlasProgressCard(completedCount = completedLabs.size, totalCount = 44)
        }

        // Recommended Session Path
        item(key = "session_path") {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = ext.noteBg,
                border = BorderStroke(1.dp, ext.noteBorder.copy(alpha = 0.45f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = strings.firstSessionTitle,
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.secondary
                    )
                    Text(
                        text = strings.firstSessionDesc,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        strings.firstPathLabels.forEach { (id, label) ->
                            val isDone = id in completedLabs
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = if (isDone) ext.diffBg else MaterialTheme.colorScheme.surface,
                                border = BorderStroke(1.dp, if (isDone) ext.noteBorder else MaterialTheme.colorScheme.outlineVariant),
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable { onOpenQuestion(id) }
                                    .testTag("path_card_$id")
                            ) {
                                Column(
                                    modifier = Modifier.padding(vertical = 10.dp, horizontal = 8.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(2.dp)
                                ) {
                                    Text(
                                        text = id.toString(),
                                        style = MaterialTheme.typography.titleLarge,
                                        color = if (isDone) ext.diffText else MaterialTheme.colorScheme.primary
                                    )
                                    Text(
                                        text = label,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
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

        // Featured 8 Cover Shortcuts
        item(key = "shortcuts_header") {
            Text(
                text = strings.quickShortcutsTitle,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.padding(top = 4.dp)
            )
        }

        item(key = "shortcuts_grid") {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                strings.coverShortcuts.chunked(2).forEach { pair ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        pair.forEach { (id, title) ->
                            val hasLab = AtlasLabs.hasLab(id)
                            val isDone = id in completedLabs
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = MaterialTheme.colorScheme.surface,
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable { onOpenQuestion(id) }
                                    .testTag("shortcut_card_$id")
                            ) {
                                Column(
                                    modifier = Modifier.padding(14.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = id.toString().padStart(2, '0'),
                                            style = MaterialTheme.typography.titleMedium,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.secondary
                                        )
                                        if (hasLab) {
                                            AtlasDiamondBadge(
                                                text = if (isDone) strings.doneBadge else strings.labBadge,
                                                isCompleted = isDone
                                            )
                                        }
                                    }
                                    Text(
                                        text = title,
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontWeight = FontWeight.SemiBold,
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

        // Attached Special Modules
        item(key = "tools_header") {
            Text(
                text = strings.attachedToolsTitle,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.padding(top = 4.dp)
            )
        }

        item(key = "tools_banners") {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                ToolShortcutBanner(
                    iconRes = R.drawable.ic_table_chart,
                    title = strings.consolidationBannerTitle,
                    subtitle = strings.consolidationBannerSub,
                    onClick = { onOpenToolsSection(ToolSection.CONSOLIDATION) },
                    testTag = "open_consolidation_tool"
                )
                ToolShortcutBanner(
                    iconRes = R.drawable.ic_code,
                    title = strings.codingBannerTitle,
                    subtitle = strings.codingBannerSub,
                    onClick = { onOpenToolsSection(ToolSection.CODING) },
                    testTag = "open_coding_tool"
                )
                ToolShortcutBanner(
                    iconRes = R.drawable.ic_menu_book,
                    title = strings.sourcesBannerTitle,
                    subtitle = strings.sourcesBannerSub,
                    onClick = { onOpenToolsSection(ToolSection.SOURCES) },
                    testTag = "open_sources_tool"
                )
            }
        }

        // Disclaimer Footer
        item(key = "disclaimer") {
            Text(
                text = strings.homeDisclaimer,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = 4.dp, bottom = 12.dp)
            )
        }
    }
}

@Composable
private fun ToolShortcutBanner(
    iconRes: Int,
    title: String,
    subtitle: String,
    onClick: () -> Unit,
    testTag: String
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .testTag(testTag)
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.primaryContainer
            ) {
                Icon(
                    painter = painterResource(iconRes),
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier
                        .padding(10.dp)
                        .size(22.dp)
                )
            }
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(18.dp)
            )
        }
    }
}
