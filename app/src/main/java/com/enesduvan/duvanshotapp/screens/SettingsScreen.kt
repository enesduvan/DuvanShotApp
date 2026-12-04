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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.enesduvan.duvanshotapp.R
import com.enesduvan.duvanshotapp.ui.components.DuvanShotSubTopBar
import com.enesduvan.duvanshotapp.ui.components.PrivacyTrustBadge
import com.enesduvan.duvanshotapp.ui.model.AppLanguage
import com.enesduvan.duvanshotapp.ui.model.ThemeMode
import com.enesduvan.duvanshotapp.ui.theme.color.AppTheme
import com.enesduvan.duvanshotapp.ui.theme.color.LocalCustomColors

@Composable
fun SettingsScreen(
    themeMode: ThemeMode,
    appLanguage: AppLanguage,
    onChangeTheme: (ThemeMode) -> Unit,
    onChangeLanguage: (AppLanguage) -> Unit,
    onOpenPremium: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    var autoDetectEnabled by remember { mutableStateOf(true) }
    var smartAlertsEnabled by remember { mutableStateOf(true) }
    val custom = LocalCustomColors.current

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        DuvanShotSubTopBar(
            title = stringResource(R.string.settings_title),
            onBack = onBack
        )

        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 8.dp, bottom = 32.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            // Appearance & Language
            item {
                SettingsGroup(title = stringResource(R.string.settings_section_appearance)) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            SettingsIconBox(iconRes = R.drawable.ic_palette)
                            Text(
                                text = stringResource(R.string.settings_theme_label),
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }

                        SegmentedSelector(
                            options = listOf(
                                ThemeMode.SYSTEM to R.string.settings_theme_system,
                                ThemeMode.LIGHT to R.string.settings_theme_light,
                                ThemeMode.DARK to R.string.settings_theme_dark
                            ),
                            selected = themeMode,
                            onSelect = onChangeTheme
                        )

                        HorizontalDivider(color = custom.cardBorder)

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            SettingsIconBox(iconRes = R.drawable.ic_language)
                            Text(
                                text = stringResource(R.string.settings_language_label),
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }

                        SegmentedSelector(
                            options = listOf(
                                AppLanguage.SYSTEM to R.string.settings_language_system,
                                AppLanguage.TURKISH to R.string.settings_language_tr,
                                AppLanguage.ENGLISH to R.string.settings_language_en
                            ),
                            selected = appLanguage,
                            onSelect = onChangeLanguage
                        )
                    }
                }
            }

            // Smart Assistant
            item {
                SettingsGroup(title = stringResource(R.string.settings_section_assistant)) {
                    Column {
                        SettingsSwitchRow(
                            iconRes = R.drawable.ic_scan_frame,
                            title = stringResource(R.string.settings_auto_detect),
                            subtitle = stringResource(R.string.settings_auto_detect_desc),
                            checked = autoDetectEnabled,
                            onCheckedChange = { autoDetectEnabled = it }
                        )
                        HorizontalDivider(
                            color = custom.cardBorder,
                            modifier = Modifier.padding(horizontal = 16.dp)
                        )
                        SettingsSwitchRow(
                            iconRes = R.drawable.ic_bell,
                            title = stringResource(R.string.settings_smart_notifications),
                            subtitle = stringResource(R.string.settings_smart_notifications_desc),
                            checked = smartAlertsEnabled,
                            onCheckedChange = { smartAlertsEnabled = it }
                        )
                    }
                }
            }

            // Permissions & Privacy
            item {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    SettingsGroup(title = stringResource(R.string.settings_section_privacy)) {
                        Column {
                            PermissionStatusRow(
                                iconRes = R.drawable.ic_nav_categories,
                                title = stringResource(R.string.settings_perm_media),
                                badgeText = stringResource(R.string.settings_perm_granted),
                                isPositive = true
                            )
                            HorizontalDivider(
                                color = custom.cardBorder,
                                modifier = Modifier.padding(horizontal = 16.dp)
                            )
                            PermissionStatusRow(
                                iconRes = R.drawable.ic_bell,
                                title = stringResource(R.string.settings_perm_notifications),
                                badgeText = stringResource(R.string.settings_perm_optional),
                                isPositive = false
                            )
                        }
                    }

                    PrivacyTrustBadge(
                        title = stringResource(R.string.settings_privacy_card_title),
                        description = stringResource(R.string.settings_privacy_card_desc)
                    )
                }
            }

            // General & Premium Showcase
            item {
                SettingsGroup(title = stringResource(R.string.settings_section_general)) {
                    Column {
                        Surface(
                            onClick = onOpenPremium,
                            color = MaterialTheme.colorScheme.surface
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(38.dp)
                                        .clip(RoundedCornerShape(11.dp))
                                        .background(custom.premiumContainer),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        painter = painterResource(id = R.drawable.ic_crown),
                                        contentDescription = null,
                                        tint = custom.premiumGold,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = stringResource(R.string.settings_premium_row),
                                        style = MaterialTheme.typography.titleSmall,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = stringResource(R.string.settings_premium_row_desc),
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

                        HorizontalDivider(
                            color = custom.cardBorder,
                            modifier = Modifier.padding(horizontal = 16.dp)
                        )

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = stringResource(R.string.settings_version_label),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = stringResource(R.string.settings_version_value),
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SettingsGroup(
    title: String,
    content: @Composable () -> Unit
) {
    val custom = LocalCustomColors.current
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            text = title,
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(horizontal = 4.dp)
        )
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, custom.cardBorder),
            content = content
        )
    }
}

@Composable
private fun SettingsIconBox(iconRes: Int) {
    Box(
        modifier = Modifier
            .size(36.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(MaterialTheme.colorScheme.primaryContainer),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            painter = painterResource(id = iconRes),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(18.dp)
        )
    }
}

@Composable
private fun <T> SegmentedSelector(
    options: List<Pair<T, Int>>,
    selected: T,
    onSelect: (T) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(CircleShape)
            .background(MaterialTheme.colorScheme.surfaceContainerLow)
            .padding(4.dp),
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        options.forEach { (value, labelRes) ->
            val isSelected = value == selected
            Surface(
                onClick = { onSelect(value) },
                modifier = Modifier.weight(1f),
                shape = CircleShape,
                color = if (isSelected) MaterialTheme.colorScheme.surface
                else MaterialTheme.colorScheme.surfaceContainerLow,
                shadowElevation = if (isSelected) 1.dp else 0.dp
            ) {
                Box(
                    modifier = Modifier.padding(vertical = 8.dp, horizontal = 6.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = stringResource(labelRes),
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium
                        ),
                        color = if (isSelected) MaterialTheme.colorScheme.primary
                        else MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

@Composable
private fun SettingsSwitchRow(
    iconRes: Int,
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        SettingsIconBox(iconRes = iconRes)
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange
        )
    }
}

@Composable
private fun PermissionStatusRow(
    iconRes: Int,
    title: String,
    badgeText: String,
    isPositive: Boolean
) {
    val custom = LocalCustomColors.current
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        SettingsIconBox(iconRes = iconRes)
        Text(
            text = title,
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.weight(1f)
        )
        Surface(
            shape = CircleShape,
            color = if (isPositive) custom.success.badgeContainer
            else MaterialTheme.colorScheme.surfaceContainerHigh
        ) {
            Text(
                text = badgeText,
                style = MaterialTheme.typography.labelSmall,
                color = if (isPositive) custom.success.onContainer
                else MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
            )
        }
    }
}

@Preview(showBackground = true, name = "Settings Light")
@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES, name = "Settings Dark")
@Composable
private fun SettingsScreenPreview() {
    AppTheme {
        SettingsScreen(
            themeMode = ThemeMode.SYSTEM,
            appLanguage = AppLanguage.SYSTEM,
            onChangeTheme = {},
            onChangeLanguage = {},
            onOpenPremium = {},
            onBack = {}
        )
    }
}
