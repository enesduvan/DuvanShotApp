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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.enesduvan.duvanshotapp.R
import com.enesduvan.duvanshotapp.ui.components.CategoryFilterRow
import com.enesduvan.duvanshotapp.ui.model.SampleUiData
import com.enesduvan.duvanshotapp.ui.model.ScreenshotCategory
import com.enesduvan.duvanshotapp.ui.model.ScreenshotUiItem
import com.enesduvan.duvanshotapp.ui.theme.color.AppTheme
import com.enesduvan.duvanshotapp.ui.theme.color.LocalCustomColors

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SearchScreen(
    screenshots: List<ScreenshotUiItem>,
    initialCategory: ScreenshotCategory? = null,
    onOpenScreenshot: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var query by remember { mutableStateOf("") }
    var selectedCategory by remember(initialCategory) { mutableStateOf(initialCategory) }
    var filterHasDate by remember { mutableStateOf(false) }
    var filterHasAmount by remember { mutableStateOf(false) }
    var filterHasReminder by remember { mutableStateOf(false) }

    val custom = LocalCustomColors.current

    val filteredItems = remember(
        screenshots,
        query,
        selectedCategory,
        filterHasDate,
        filterHasAmount,
        filterHasReminder
    ) {
        screenshots.filter { item ->
            val matchesCategory = selectedCategory == null || item.category == selectedCategory
            val matchesDate = !filterHasDate || item.hasDate
            val matchesAmount = !filterHasAmount || item.hasAmountOrIban
            val matchesReminder = !filterHasReminder || item.hasReminder
            val trimmed = query.trim()
            val matchesQuery = trimmed.isEmpty() ||
                item.title.contains(trimmed, ignoreCase = true) ||
                item.subtitleHighlight.contains(trimmed, ignoreCase = true) ||
                item.ocrText.contains(trimmed, ignoreCase = true) ||
                item.extractedFields.any { it.value.contains(trimmed, ignoreCase = true) }

            matchesCategory && matchesDate && matchesAmount && matchesReminder && matchesQuery
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 20.dp, end = 20.dp, top = 18.dp, bottom = 10.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = stringResource(R.string.search_title),
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground
            )

            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = {
                    Text(
                        text = stringResource(R.string.search_placeholder),
                        style = MaterialTheme.typography.bodyMedium,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                },
                leadingIcon = {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_nav_search),
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(20.dp)
                    )
                },
                trailingIcon = {
                    if (query.isNotEmpty()) {
                        IconButton(onClick = { query = "" }) {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_close),
                                contentDescription = stringResource(R.string.cd_clear_search),
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                },
                singleLine = true,
                shape = CircleShape,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = MaterialTheme.colorScheme.surface,
                    unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = custom.cardBorder
                )
            )
        }

        CategoryFilterRow(
            selectedCategory = selectedCategory,
            onSelectCategory = { selectedCategory = it }
        )

        Spacer(modifier = Modifier.height(6.dp))

        // Smart Attribute Filter Chips
        LazyRow(
            contentPadding = PaddingValues(horizontal = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            item {
                AttributeFilterChip(
                    selected = filterHasDate,
                    label = stringResource(R.string.search_filter_dates),
                    iconRes = R.drawable.ic_calendar,
                    onClick = { filterHasDate = !filterHasDate }
                )
            }
            item {
                AttributeFilterChip(
                    selected = filterHasAmount,
                    label = stringResource(R.string.search_filter_amounts),
                    iconRes = R.drawable.ic_cat_invoice,
                    onClick = { filterHasAmount = !filterHasAmount }
                )
            }
            item {
                AttributeFilterChip(
                    selected = filterHasReminder,
                    label = stringResource(R.string.search_filter_reminders),
                    iconRes = R.drawable.ic_bell,
                    onClick = { filterHasReminder = !filterHasReminder }
                )
            }
        }

        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 12.dp, bottom = 96.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (query.isBlank() && selectedCategory == null && !filterHasDate && !filterHasAmount && !filterHasReminder) {
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = stringResource(R.string.search_recent_queries),
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            SampleUiData.recentQueries.forEach { suggestion ->
                                Surface(
                                    onClick = { query = suggestion },
                                    shape = CircleShape,
                                    color = MaterialTheme.colorScheme.surface,
                                    border = BorderStroke(1.dp, custom.cardBorder)
                                ) {
                                    Text(
                                        text = suggestion,
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            item {
                Text(
                    text = pluralStringResource(
                        R.plurals.search_results_count,
                        filteredItems.size,
                        filteredItems.size
                    ),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            if (filteredItems.isEmpty()) {
                item {
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 16.dp),
                        shape = RoundedCornerShape(24.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, custom.cardBorder)
                    ) {
                        Column(
                            modifier = Modifier.padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(56.dp)
                                    .clip(CircleShape)
                                    .background(MaterialTheme.colorScheme.primaryContainer),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    painter = painterResource(id = R.drawable.ic_nav_search),
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(26.dp)
                                )
                            }
                            Text(
                                text = stringResource(R.string.search_empty_title),
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                                textAlign = TextAlign.Center
                            )
                            Text(
                                text = stringResource(R.string.search_empty_desc),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                textAlign = TextAlign.Center
                            )
                            OutlinedButton(
                                onClick = {
                                    query = ""
                                    selectedCategory = null
                                    filterHasDate = false
                                    filterHasAmount = false
                                    filterHasReminder = false
                                },
                                shape = CircleShape,
                                border = BorderStroke(1.dp, custom.cardBorder)
                            ) {
                                Text(stringResource(R.string.search_reset_filters))
                            }
                        }
                    }
                }
            } else {
                items(filteredItems, key = { it.id }) { item ->
                    SearchResultCard(
                        item = item,
                        query = query.trim(),
                        highlightBackground = custom.highlightMatch,
                        onClick = { onOpenScreenshot(item.id) }
                    )
                }
            }
        }
    }
}

@Composable
private fun AttributeFilterChip(
    selected: Boolean,
    label: String,
    iconRes: Int,
    onClick: () -> Unit
) {
    val custom = LocalCustomColors.current
    FilterChip(
        selected = selected,
        onClick = onClick,
        leadingIcon = {
            Icon(
                painter = painterResource(id = iconRes),
                contentDescription = null,
                modifier = Modifier.size(15.dp)
            )
        },
        label = {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium
            )
        },
        shape = CircleShape,
        border = FilterChipDefaults.filterChipBorder(
            enabled = true,
            selected = selected,
            borderColor = custom.cardBorder,
            selectedBorderColor = MaterialTheme.colorScheme.primary
        )
    )
}

@Composable
private fun SearchResultCard(
    item: ScreenshotUiItem,
    query: String,
    highlightBackground: Color,
    onClick: () -> Unit
) {
    val custom = LocalCustomColors.current
    val accentPair = item.category.accentPair()
    val highlightedSnippet = remember(item.ocrText, query, highlightBackground) {
        buildHighlightedSnippet(
            source = item.ocrText.replace("\n", " • "),
            query = query,
            highlightBg = highlightBackground
        )
    }

    Surface(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, custom.cardBorder)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = item.imageRes),
                contentDescription = item.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(width = 64.dp, height = 84.dp)
                    .clip(RoundedCornerShape(14.dp))
            )

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Surface(
                        shape = CircleShape,
                        color = accentPair.badgeContainer
                    ) {
                        Text(
                            text = stringResource(item.category.shortLabelRes),
                            style = MaterialTheme.typography.labelSmall,
                            color = accentPair.onContainer,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                    Text(
                        text = item.capturedAt,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Text(
                    text = item.title,
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold),
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Text(
                    text = highlightedSnippet,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

private fun buildHighlightedSnippet(
    source: String,
    query: String,
    highlightBg: Color
): AnnotatedString {
    if (query.isBlank()) return AnnotatedString(source)
    val index = source.indexOf(query, ignoreCase = true)
    if (index < 0) return AnnotatedString(source)

    val snippetStart = (index - 24).coerceAtLeast(0)
    val prefix = if (snippetStart > 0) "…" else ""
    val cropped = prefix + source.substring(snippetStart)
    val adjustedIndex = index - snippetStart + prefix.length

    return buildAnnotatedString {
        append(cropped)
        addStyle(
            style = SpanStyle(
                background = highlightBg,
                fontWeight = FontWeight.SemiBold
            ),
            start = adjustedIndex,
            end = (adjustedIndex + query.length).coerceAtMost(cropped.length)
        )
    }
}

@Preview(showBackground = true, name = "Search Light")
@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES, name = "Search Dark")
@Composable
private fun SearchScreenPreview() {
    AppTheme {
        SearchScreen(
            screenshots = SampleUiData.screenshots,
            onOpenScreenshot = {}
        )
    }
}
