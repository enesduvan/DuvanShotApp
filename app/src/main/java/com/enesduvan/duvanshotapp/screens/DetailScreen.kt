package com.enesduvan.duvanshotapp.screens

import android.content.res.Configuration
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.enesduvan.duvanshotapp.R
import com.enesduvan.duvanshotapp.ui.components.CategoryPickerBottomSheet
import com.enesduvan.duvanshotapp.ui.components.DuvanShotSubTopBar
import com.enesduvan.duvanshotapp.ui.components.SectionHeader
import com.enesduvan.duvanshotapp.ui.model.SampleUiData
import com.enesduvan.duvanshotapp.ui.model.ScreenshotCategory
import com.enesduvan.duvanshotapp.ui.model.ScreenshotUiItem
import com.enesduvan.duvanshotapp.ui.model.SmartActionType
import com.enesduvan.duvanshotapp.ui.theme.color.AppTheme
import com.enesduvan.duvanshotapp.ui.theme.color.LocalCustomColors

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun DetailScreen(
    screenshot: ScreenshotUiItem,
    onBack: () -> Unit,
    onActionTriggered: (ScreenshotUiItem, SmartActionType) -> Unit,
    onCopyField: (String) -> Unit,
    onCategoryChanged: (ScreenshotCategory) -> Unit,
    onUpdateOcrText: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedTab by remember { mutableIntStateOf(0) }
    var isEditingText by remember { mutableStateOf(false) }
    var draftText by remember(screenshot.ocrText) { mutableStateOf(screenshot.ocrText) }
    var showCategorySheet by remember { mutableStateOf(false) }
    var showFullscreenImage by remember { mutableStateOf(false) }

    val custom = LocalCustomColors.current
    val categoryAccent = screenshot.category.accentPair()

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        DuvanShotSubTopBar(
            title = stringResource(R.string.detail_title),
            onBack = onBack,
            trailingContent = {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Surface(
                        onClick = { onActionTriggered(screenshot, SmartActionType.SHARE) },
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, custom.cardBorder)
                    ) {
                        Box(
                            modifier = Modifier.size(40.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_share),
                                contentDescription = stringResource(R.string.cd_share),
                                tint = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }
            }
        )

        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 4.dp, bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Original Screenshot Viewer Card
            item {
                Surface(
                    onClick = { showFullscreenImage = true },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    border = BorderStroke(1.dp, custom.cardBorder)
                ) {
                    Column {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(250.dp)
                                .padding(12.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(MaterialTheme.colorScheme.surfaceContainer)
                        ) {
                            Image(
                                painter = painterResource(id = screenshot.imageRes),
                                contentDescription = screenshot.title,
                                contentScale = ContentScale.Fit,
                                modifier = Modifier.fillMaxSize()
                            )

                            Surface(
                                onClick = { showCategorySheet = true },
                                shape = CircleShape,
                                color = categoryAccent.badgeContainer,
                                modifier = Modifier
                                    .align(Alignment.TopStart)
                                    .padding(10.dp)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Icon(
                                        painter = painterResource(id = screenshot.category.iconRes),
                                        contentDescription = null,
                                        tint = categoryAccent.accent,
                                        modifier = Modifier.size(14.dp)
                                    )
                                    Text(
                                        text = stringResource(screenshot.category.labelRes),
                                        style = MaterialTheme.typography.labelMedium,
                                        color = categoryAccent.onContainer
                                    )
                                }
                            }
                        }

                        // Metadata footer
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(start = 16.dp, end = 16.dp, bottom = 14.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            MetadataItem(
                                label = stringResource(R.string.detail_captured_at),
                                value = screenshot.capturedAt
                            )
                            MetadataItem(
                                label = stringResource(R.string.detail_resolution),
                                value = screenshot.resolution
                            )
                            MetadataItem(
                                label = stringResource(R.string.detail_file_size),
                                value = screenshot.fileSize
                            )
                        }
                    }
                }
            }

            // Title & Key Extracted Info
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = screenshot.title,
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    SectionHeader(title = stringResource(R.string.detail_key_info))

                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        screenshot.extractedFields.forEach { field ->
                            Surface(
                                onClick = {
                                    if (field.copyable) onCopyField(field.value)
                                },
                                shape = RoundedCornerShape(14.dp),
                                color = MaterialTheme.colorScheme.surface,
                                border = BorderStroke(1.dp, custom.cardBorder)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Column {
                                        Text(
                                            text = stringResource(field.labelRes),
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                        Text(
                                            text = field.value,
                                            style = MaterialTheme.typography.titleSmall.copy(
                                                fontWeight = FontWeight.SemiBold
                                            ),
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                    if (field.copyable) {
                                        Icon(
                                            painter = painterResource(id = R.drawable.ic_copy),
                                            contentDescription = stringResource(R.string.action_copy_text),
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

            // User-Controlled Suggested Actions
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    SectionHeader(title = stringResource(R.string.detail_suggested_actions))
                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        screenshot.suggestedActions.forEach { action ->
                            Surface(
                                onClick = { onActionTriggered(screenshot, action) },
                                shape = CircleShape,
                                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.2f))
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 9.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Icon(
                                        painter = painterResource(id = action.iconRes),
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Text(
                                        text = stringResource(action.labelRes),
                                        style = MaterialTheme.typography.labelLarge,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Tabbed Text Workspace: OCR Text / Summary / Translate
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, custom.cardBorder)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        val tabTitles = listOf(
                            R.string.detail_tab_ocr,
                            R.string.detail_tab_summary,
                            R.string.detail_tab_translate
                        )
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.surfaceContainerLow)
                                .padding(4.dp),
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            tabTitles.forEachIndexed { index, titleRes ->
                                val selected = selectedTab == index
                                Surface(
                                    onClick = {
                                        selectedTab = index
                                        isEditingText = false
                                    },
                                    modifier = Modifier.weight(1f),
                                    shape = CircleShape,
                                    color = if (selected) MaterialTheme.colorScheme.surface
                                    else MaterialTheme.colorScheme.surfaceContainerLow,
                                    shadowElevation = if (selected) 1.dp else 0.dp
                                ) {
                                    Box(
                                        modifier = Modifier.padding(vertical = 8.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = stringResource(titleRes),
                                            style = MaterialTheme.typography.labelLarge,
                                            color = if (selected) MaterialTheme.colorScheme.primary
                                            else MaterialTheme.colorScheme.onSurfaceVariant,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    }
                                }
                            }
                        }

                        when (selectedTab) {
                            0 -> {
                                if (isEditingText) {
                                    OutlinedTextField(
                                        value = draftText,
                                        onValueChange = { draftText = it },
                                        modifier = Modifier.fillMaxWidth(),
                                        minLines = 5,
                                        shape = RoundedCornerShape(14.dp)
                                    )
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.End
                                    ) {
                                        TextButton(onClick = {
                                            draftText = screenshot.ocrText
                                            isEditingText = false
                                        }) {
                                            Text(stringResource(R.string.detail_cancel_edit))
                                        }
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Button(
                                            onClick = {
                                                onUpdateOcrText(draftText)
                                                isEditingText = false
                                            },
                                            shape = CircleShape
                                        ) {
                                            Text(stringResource(R.string.detail_save_edit))
                                        }
                                    }
                                } else {
                                    Text(
                                        text = screenshot.ocrText,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    HorizontalDivider(color = custom.cardBorder)
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                                    ) {
                                        OutlinedButton(
                                            onClick = { onCopyField(screenshot.ocrText) },
                                            modifier = Modifier.weight(1f),
                                            shape = CircleShape,
                                            border = BorderStroke(1.dp, custom.cardBorder)
                                        ) {
                                            Icon(
                                                painter = painterResource(id = R.drawable.ic_copy),
                                                contentDescription = null,
                                                modifier = Modifier.size(16.dp)
                                            )
                                            Spacer(modifier = Modifier.width(6.dp))
                                            Text(stringResource(R.string.action_copy_text))
                                        }
                                        OutlinedButton(
                                            onClick = { isEditingText = true },
                                            modifier = Modifier.weight(1f),
                                            shape = CircleShape,
                                            border = BorderStroke(1.dp, custom.cardBorder)
                                        ) {
                                            Icon(
                                                painter = painterResource(id = R.drawable.ic_edit),
                                                contentDescription = null,
                                                modifier = Modifier.size(16.dp)
                                            )
                                            Spacer(modifier = Modifier.width(6.dp))
                                            Text(stringResource(R.string.detail_edit))
                                        }
                                    }
                                }
                            }

                            1 -> {
                                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                    screenshot.summaryPoints.forEach { bullet ->
                                        Row(
                                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                                            verticalAlignment = Alignment.Top
                                        ) {
                                            Box(
                                                modifier = Modifier
                                                    .padding(top = 7.dp)
                                                    .size(7.dp)
                                                    .clip(CircleShape)
                                                    .background(MaterialTheme.colorScheme.primary)
                                            )
                                            Text(
                                                text = bullet,
                                                style = MaterialTheme.typography.bodyMedium,
                                                color = MaterialTheme.colorScheme.onSurface
                                            )
                                        }
                                    }
                                    HorizontalDivider(color = custom.cardBorder)
                                    OutlinedButton(
                                        onClick = { onCopyField(screenshot.summaryPoints.joinToString("\n")) },
                                        modifier = Modifier.fillMaxWidth(),
                                        shape = CircleShape,
                                        border = BorderStroke(1.dp, custom.cardBorder)
                                    ) {
                                        Icon(
                                            painter = painterResource(id = R.drawable.ic_copy),
                                            contentDescription = null,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(stringResource(R.string.action_copy_text))
                                    }
                                }
                            }

                            else -> {
                                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                    Surface(
                                        shape = CircleShape,
                                        color = MaterialTheme.colorScheme.primaryContainer
                                    ) {
                                        Text(
                                            text = stringResource(R.string.detail_translate_direction),
                                            style = MaterialTheme.typography.labelMedium,
                                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                                        )
                                    }
                                    Text(
                                        text = screenshot.translatedText,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    HorizontalDivider(color = custom.cardBorder)
                                    OutlinedButton(
                                        onClick = { onCopyField(screenshot.translatedText) },
                                        modifier = Modifier.fillMaxWidth(),
                                        shape = CircleShape,
                                        border = BorderStroke(1.dp, custom.cardBorder)
                                    ) {
                                        Icon(
                                            painter = painterResource(id = R.drawable.ic_copy),
                                            contentDescription = null,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(stringResource(R.string.action_copy_text))
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    if (showCategorySheet) {
        CategoryPickerBottomSheet(
            currentCategory = screenshot.category,
            onSelectCategory = onCategoryChanged,
            onDismiss = { showCategorySheet = false }
        )
    }

    if (showFullscreenImage) {
        Dialog(
            onDismissRequest = { showFullscreenImage = false },
            properties = DialogProperties(usePlatformDefaultWidth = false)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.scrim.copy(alpha = 0.92f))
            ) {
                Image(
                    painter = painterResource(id = screenshot.imageRes),
                    contentDescription = screenshot.title,
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp)
                )
                Surface(
                    onClick = { showFullscreenImage = false },
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.surface,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(20.dp)
                ) {
                    Box(
                        modifier = Modifier.size(42.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_close),
                            contentDescription = stringResource(R.string.cd_close),
                            tint = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun MetadataItem(label: String, value: String) {
    Column {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@Preview(showBackground = true, name = "Detail Light")
@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES, name = "Detail Dark")
@Composable
private fun DetailScreenPreview() {
    AppTheme {
        DetailScreen(
            screenshot = SampleUiData.screenshots.first(),
            onBack = {},
            onActionTriggered = { _, _ -> },
            onCopyField = {},
            onCategoryChanged = {},
            onUpdateOcrText = {}
        )
    }
}
