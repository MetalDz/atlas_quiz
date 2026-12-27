package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.AtlasLabEngine
import com.example.model.LabCellValue
import com.example.ui.theme.LocalAtlasColors
import com.example.ui.theme.LocalAtlasStrings
import kotlin.math.abs
import kotlin.math.max

@Composable
fun AtlasDiamondBadge(
    text: String,
    isCompleted: Boolean = false,
    modifier: Modifier = Modifier
) {
    val ext = LocalAtlasColors.current
    Surface(
        shape = RoundedCornerShape(8.dp),
        color = if (isCompleted) ext.diffBg else ext.amberBg,
        border = BorderStroke(1.dp, if (isCompleted) ext.noteBorder.copy(alpha = 0.5f) else ext.amber.copy(alpha = 0.35f)),
        modifier = modifier
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            if (isCompleted) {
                Icon(
                    imageVector = Icons.Rounded.CheckCircle,
                    contentDescription = LocalAtlasStrings.current.completedBadge,
                    tint = ext.diffText,
                    modifier = Modifier.size(13.dp)
                )
            } else {
                Text(
                    text = "◆",
                    color = ext.amber,
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold
                )
            }
            Text(
                text = text,
                color = if (isCompleted) ext.diffText else ext.amber,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun AtlasHeroBackdrop(modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    val ext = LocalAtlasColors.current
    val isRtl = LocalLayoutDirection.current == LayoutDirection.Rtl
    val gradientColors = remember(ext.headerBg) {
        listOf(
            ext.headerBg,
            ext.headerBg.copy(
                red = (ext.headerBg.red * 0.72f + 0.04f).coerceAtMost(1f),
                green = (ext.headerBg.green * 1.18f).coerceAtMost(1f),
                blue = (ext.headerBg.blue * 1.05f).coerceAtMost(1f)
            )
        )
    }
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(22.dp))
    ) {
        Spacer(
            modifier = Modifier
                .matchParentSize()
                .drawWithCache {
                    val w = size.width
                    val h = size.height
                    val bgBrush = Brush.linearGradient(colors = gradientColors)
                    val gridColor = Color.White.copy(alpha = 0.06f)
                    val step = 42.dp.toPx()
                    val cx = if (isRtl) w * 0.14f else w * 0.86f
                    val cy = h * 0.48f
                    val r = minOf(w, h) * 0.34f
                    val diamond = Path().apply {
                        moveTo(cx, cy - r)
                        lineTo(cx + r, cy)
                        lineTo(cx, cy + r)
                        lineTo(cx - r, cy)
                        close()
                    }
                    val innerR = r * 0.58f
                    val inner = Path().apply {
                        moveTo(cx, cy - innerR)
                        lineTo(cx + innerR, cy)
                        lineTo(cx, cy + innerR)
                        lineTo(cx - innerR, cy)
                        close()
                    }
                    val outerColor = Color(0xFF4CC9BD).copy(alpha = 0.16f)
                    val innerColor = Color(0xFFF0AC4B).copy(alpha = 0.18f)
                    val outerStroke = Stroke(width = 3f)
                    val innerStroke = Stroke(width = 2.5f)
                    onDrawBehind {
                        drawRect(brush = bgBrush)
                        var x = 0f
                        while (x < w) {
                            drawLine(gridColor, Offset(x, 0f), Offset(x, h), strokeWidth = 1f)
                            x += step
                        }
                        var y = 0f
                        while (y < h) {
                            drawLine(gridColor, Offset(0f, y), Offset(w, y), strokeWidth = 1f)
                            y += step
                        }
                        drawPath(diamond, color = outerColor, style = outerStroke)
                        drawPath(inner, color = innerColor, style = innerStroke)
                    }
                }
        )
        content()
    }
}

@Composable
fun AtlasProgressCard(
    completedCount: Int,
    totalCount: Int = 44,
    modifier: Modifier = Modifier
) {
    val ext = LocalAtlasColors.current
    val strings = LocalAtlasStrings.current
    val progress = (completedCount.toFloat() / totalCount.coerceAtLeast(1)).coerceIn(0f, 1f)
    val pctText = remember(completedCount, totalCount) {
        AtlasLabEngine.formatNumber(progress * 100.0)
    }
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = strings.progressTitle,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "$completedCount / $totalCount",
                    style = MaterialTheme.typography.labelLarge.copy(textDirection = TextDirection.Ltr),
                    color = MaterialTheme.colorScheme.primary
                )
            }
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(4.dp)),
                color = MaterialTheme.colorScheme.primary,
                trackColor = ext.noteBg,
                strokeCap = StrokeCap.Round
            )
            Text(
                text = if (completedCount == 0) {
                    strings.progressEmptyHint
                } else {
                    strings.progressPctFormat(pctText)
                },
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun AtlasEmptyState(
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 40.dp, horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Icon(
            painter = painterResource(R.drawable.ic_search_off),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.65f),
            modifier = Modifier.size(44.dp)
        )
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.Center
        )
        Text(
            text = subtitle,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun LabComparisonTable(
    headers: List<String>,
    baseOutputs: List<LabCellValue>,
    trialOutputs: List<LabCellValue>,
    modifier: Modifier = Modifier
) {
    val ext = LocalAtlasColors.current
    val strings = LocalAtlasStrings.current
    val formattedRows = remember(headers, baseOutputs, trialOutputs) {
        headers.indices.map { idx ->
            val b = AtlasLabEngine.formatCell(baseOutputs[idx])
            val t = AtlasLabEngine.formatCell(trialOutputs[idx])
            Triple(b, t, b != t)
        }
    }
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(12.dp))
            .background(MaterialTheme.colorScheme.surface)
    ) {
        // Table Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(ext.noteBg)
                .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = strings.tableMetric,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.secondary,
                modifier = Modifier.weight(1.25f)
            )
            Text(
                text = strings.tableBase,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.secondary,
                textAlign = TextAlign.Center,
                modifier = Modifier.weight(1f)
            )
            Text(
                text = strings.tableTrial,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                textAlign = TextAlign.Center,
                modifier = Modifier.weight(1f)
            )
        }

        headers.forEachIndexed { idx, label ->
            val baseCell = baseOutputs[idx]
            val trialCell = trialOutputs[idx]
            val (baseText, trialText, isDiff) = formattedRows[idx]
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(if (isDiff) ext.diffBg.copy(alpha = 0.65f) else Color.Transparent)
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = label,
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.weight(1.25f)
                )
                Text(
                    text = baseText,
                    style = MaterialTheme.typography.bodySmall.copy(
                        textDirection = if (baseCell is LabCellValue.NumberValue) TextDirection.Ltr else TextDirection.Content
                    ),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.weight(1f).padding(horizontal = 4.dp)
                )
                Text(
                    text = trialText,
                    style = MaterialTheme.typography.bodySmall.copy(
                        textDirection = if (trialCell is LabCellValue.NumberValue) TextDirection.Ltr else TextDirection.Content
                    ),
                    fontWeight = if (isDiff) FontWeight.Bold else FontWeight.Medium,
                    color = if (isDiff) ext.diffText else MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.weight(1f).padding(horizontal = 4.dp)
                )
            }
        }
    }
}

@Composable
fun LabNumericDeltaBars(
    headers: List<String>,
    baseOutputs: List<LabCellValue>,
    trialOutputs: List<LabCellValue>,
    modifier: Modifier = Modifier
) {
    val numericItems = remember(headers, baseOutputs, trialOutputs) {
        headers.indices.mapNotNull { idx ->
            val b = (baseOutputs[idx] as? LabCellValue.NumberValue)?.value
            val t = (trialOutputs[idx] as? LabCellValue.NumberValue)?.value
            if (b != null && t != null && b != t) Triple(headers[idx], b, t) else null
        }.take(4)
    }

    if (numericItems.isEmpty()) return

    val ext = LocalAtlasColors.current
    val strings = LocalAtlasStrings.current
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(ext.noteBg)
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = strings.visualDiffTitle,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
                LegendDot(color = MaterialTheme.colorScheme.outline, text = strings.tableBase)
                LegendDot(color = MaterialTheme.colorScheme.primary, text = strings.tableTrial)
            }
        }
        numericItems.forEach { (label, baseVal, trialVal) ->
            val scale = max(max(abs(baseVal), abs(trialVal)), 1e-6)
            Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                BarTrack(
                    fraction = (abs(baseVal) / scale).toFloat(),
                    barColor = MaterialTheme.colorScheme.outline,
                    valueText = AtlasLabEngine.formatNumber(baseVal)
                )
                BarTrack(
                    fraction = (abs(trialVal) / scale).toFloat(),
                    barColor = if (trialVal < 0) ext.errorText else MaterialTheme.colorScheme.primary,
                    valueText = AtlasLabEngine.formatNumber(trialVal)
                )
            }
        }
    }
}

@Composable
private fun LegendDot(color: Color, text: String) {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
        Box(
            modifier = Modifier
                .size(8.dp)
                .clip(RoundedCornerShape(2.dp))
                .background(color)
        )
        Text(text = text, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
private fun BarTrack(fraction: Float, barColor: Color, valueText: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Box(
            modifier = Modifier
                .weight(1f)
                .height(8.dp)
                .clip(RoundedCornerShape(4.dp))
                .background(MaterialTheme.colorScheme.surface)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(fraction.coerceIn(0.03f, 1f))
                    .height(8.dp)
                    .clip(RoundedCornerShape(4.dp))
                    .background(barColor)
            )
        }
        Text(
            text = valueText,
            style = MaterialTheme.typography.labelSmall.copy(textDirection = TextDirection.Ltr),
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.width(68.dp),
            textAlign = TextAlign.End
        )
    }
}
