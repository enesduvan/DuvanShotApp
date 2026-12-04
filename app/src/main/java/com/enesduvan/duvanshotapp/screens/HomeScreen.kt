package com.enesduvan.duvanshotapp.screens

import android.content.res.Configuration
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.enesduvan.duvanshotapp.R
import com.enesduvan.duvanshotapp.ui.components.AnnotatedScreenshotTile
import com.enesduvan.duvanshotapp.ui.components.CategoryFilterRow
import com.enesduvan.duvanshotapp.ui.components.DuvanShotMainTopBar
import com.enesduvan.duvanshotapp.ui.components.SectionHeader
import com.enesduvan.duvanshotapp.ui.components.SmartSuggestionCard
import com.enesduvan.duvanshotapp.ui.model.SampleUiData
import com.enesduvan.duvanshotapp.ui.model.ScreenshotCategory
import com.enesduvan.duvanshotapp.ui.model.ScreenshotUiItem
import com.enesduvan.duvanshotapp.ui.model.SmartActionType
import com.enesduvan.duvanshotapp.ui.model.SmartSuggestionUi
import com.enesduvan.duvanshotapp.ui.theme.color.AppTheme
import com.enesduvan.duvanshotapp.ui.theme.color.LocalCustomColors

@Composable
fun HomeScreen(
    screenshots: List<ScreenshotUiItem>,
    suggestions: List<SmartSuggestionUi>,
    onSuggestionAction: (SmartSuggestionUi, SmartActionType) -> Unit,
    onOpenScreenshot: (String) -> Unit,
    onOpenCategories: () -> Unit,
    onOpenSettings: () -> Unit,
    onOpenPremium: () -> Unit,
    onStartQuickAnalysis: () -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedCategory by remember { mutableStateOf<ScreenshotCategory?>(null) }

    val filteredScreenshots = remember(screenshots, selectedCategory) {
        if (selectedCategory == null) screenshots
        else screenshots.filter { it.category == selectedCategory }
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(bottom = 96.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        item {
            DuvanShotMainTopBar(
                onOpenSettings = onOpenSettings,
                onOpenPremium = onOpenPremium
            )
        }

        // Assistant status banner
        item {
            AssistantStatusBanner(
                suggestionCount = suggestions.size,
                onClick = onStartQuickAnalysis,
                modifier = Modifier.padding(horizontal = 20.dp)
            )
        }

        // Smart actionable suggestion cards
        if (suggestions.isNotEmpty()) {
            item {
                SectionHeader(
                    title = stringResource(R.string.home_priority_title),
                    modifier = Modifier.padding(horizontal = 20.dp)
                )
            }
            items(suggestions.take(2), key = { it.id }) { suggestion ->
                SmartSuggestionCard(
                    suggestion = suggestion,
                    onActionClick = { onSuggestionAction(suggestion, suggestion.primaryAction) },
                    onCardClick = { onOpenScreenshot(suggestion.screenshotId) },
                    modifier = Modifier.padding(horizontal = 20.dp)
                )
            }
        }

        // Quick category filter strip
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(
                    title = stringResource(R.string.home_quick_categories),
                    actionLabel = stringResource(R.string.home_see_all),
                    onActionClick = onOpenCategories,
                    modifier = Modifier.padding(horizontal = 20.dp)
                )
                CategoryFilterRow(
                    selectedCategory = selectedCategory,
                    onSelectCategory = { selectedCategory = it }
                )
            }
        }

        // Annotated recent analyses strip
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                SectionHeader(
                    title = stringResource(R.string.home_recent_title),
                    actionLabel = stringResource(R.string.home_see_all),
                    onActionClick = onOpenCategories,
                    modifier = Modifier.padding(horizontal = 20.dp)
                )
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(filteredScreenshots, key = { it.id }) { item ->
                        AnnotatedScreenshotTile(
                            item = item,
                            onClick = { onOpenScreenshot(item.id) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun AssistantStatusBanner(
    suggestionCount: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val custom = LocalCustomColors.current
    Surface(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f),
        border = BorderStroke(1.dp, custom.cardBorder)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.surface),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_sparkle),
                    contentDescription = stringResource(R.string.cd_notifications),
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(20.dp)
                )
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = pluralStringResource(
                        R.plurals.suggestion_count,
                        suggestionCount,
                        suggestionCount
                    ),
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = stringResource(R.string.home_banner_sub),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Icon(
                painter = painterResource(id = R.drawable.ic_chevron_right),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(18.dp)
            )
        }
    }
}

@Preview(showBackground = true, name = "Home Light")
@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES, name = "Home Dark")
@Composable
private fun HomeScreenPreview() {
    AppTheme {
        HomeScreen(
            screenshots = SampleUiData.screenshots,
            suggestions = SampleUiData.homeSuggestions,
            onSuggestionAction = { _, _ -> },
            onOpenScreenshot = {},
            onOpenCategories = {},
            onOpenSettings = {},
            onOpenPremium = {},
            onStartQuickAnalysis = {}
        )
    }
}
