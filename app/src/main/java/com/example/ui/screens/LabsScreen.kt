package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.AtlasLabs
import com.example.model.LabDefinition
import com.example.model.LabDomain
import com.example.model.LabFilter
import com.example.ui.components.AtlasDiamondBadge
import com.example.ui.components.AtlasEmptyState
import com.example.ui.components.AtlasProgressCard
import com.example.ui.theme.LocalAtlasLanguage
import com.example.ui.theme.LocalAtlasStrings

@Composable
fun LabsScreen(
    completedLabs: Set<Int>,
    labFilter: LabFilter,
    onFilterChange: (LabFilter) -> Unit,
    onOpenQuestion: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val strings = LocalAtlasStrings.current
    val language = LocalAtlasLanguage.current

    val grouped = remember(completedLabs, labFilter, language) {
        LabDomain.entries.mapNotNull { domain ->
            val filtered = domain.ids.mapNotNull { AtlasLabs.get(it, language) }.filter { lab ->
                when (labFilter) {
                    LabFilter.ALL -> true
                    LabFilter.PENDING -> lab.id !in completedLabs
                    LabFilter.COMPLETED -> lab.id in completedLabs
                }
            }
            if (filtered.isEmpty()) null else domain to filtered
        }
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .widthIn(max = 840.dp),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item(key = "labs_header", contentType = "header") {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    text = strings.labsTitle,
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onBackground
                )
                AtlasProgressCard(completedCount = completedLabs.size, totalCount = 44)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    LabFilter.entries.forEach { filter ->
                        val label = when (filter) {
                            LabFilter.ALL -> strings.labFilterAll
                            LabFilter.PENDING -> strings.labFilterPending
                            LabFilter.COMPLETED -> strings.labFilterCompleted
                        }
                        FilterChip(
                            selected = filter == labFilter,
                            onClick = { onFilterChange(filter) },
                            label = { Text(label, style = MaterialTheme.typography.labelMedium) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primary,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                            ),
                            modifier = Modifier.testTag("lab_filter_${filter.name.lowercase()}")
                        )
                    }
                }
            }
        }

        if (grouped.isEmpty()) {
            item(key = "labs_empty", contentType = "empty") {
                AtlasEmptyState(
                    title = if (labFilter == LabFilter.COMPLETED) strings.labsEmptyDoneTitle else strings.labsEmptyPendingTitle,
                    subtitle = if (labFilter == LabFilter.COMPLETED) strings.labsEmptyDoneSub else strings.labsEmptyPendingSub
                )
            }
        } else {
            grouped.forEach { (domain, labs) ->
                item(key = "domain_${domain.name}", contentType = "domain_header") {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 6.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = strings.domainLabels[domain.name] ?: domain.label,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.secondary
                        )
                        Text(
                            text = "${labs.count { it.id in completedLabs }} / ${labs.size}",
                            style = MaterialTheme.typography.labelMedium.copy(textDirection = TextDirection.Ltr),
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                items(
                    items = labs,
                    key = { "lab_${it.id}" },
                    contentType = { "lab_card" }
                ) { lab ->
                    LabDirectoryCard(
                        lab = lab,
                        isCompleted = lab.id in completedLabs,
                        onClick = { onOpenQuestion(lab.id) }
                    )
                }
            }
        }
    }
}

@Composable
private fun LabDirectoryCard(
    lab: LabDefinition,
    isCompleted: Boolean,
    onClick: () -> Unit
) {
    val strings = LocalAtlasStrings.current
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .testTag("lab_card_${lab.id}")
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = MaterialTheme.colorScheme.primaryContainer
            ) {
                Text(
                    text = lab.id.toString().padStart(2, '0'),
                    style = MaterialTheme.typography.titleMedium.copy(textDirection = TextDirection.Ltr),
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 9.dp)
                )
            }
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text(
                    text = lab.title,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "${strings.suggestedChangePrefix}${lab.fields[lab.altFieldIndex]}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            AtlasDiamondBadge(
                text = if (isCompleted) strings.completedBadge else strings.fieldsCountSuffix(lab.fields.size),
                isCompleted = isCompleted
            )
        }
    }
}
