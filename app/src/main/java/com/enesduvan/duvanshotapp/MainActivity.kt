package com.enesduvan.duvanshotapp

import android.content.Context
import android.content.res.Configuration
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.enesduvan.duvanshotapp.screens.AnalysisResultScreen
import com.enesduvan.duvanshotapp.screens.AnalysisScreen
import com.enesduvan.duvanshotapp.screens.CategoryScreen
import com.enesduvan.duvanshotapp.screens.DetailScreen
import com.enesduvan.duvanshotapp.screens.HomeScreen
import com.enesduvan.duvanshotapp.screens.MainActivityViewModel
import com.enesduvan.duvanshotapp.screens.PremiumScreen
import com.enesduvan.duvanshotapp.screens.SearchScreen
import com.enesduvan.duvanshotapp.screens.SettingsScreen
import com.enesduvan.duvanshotapp.screens.StatisticsScreen
import com.enesduvan.duvanshotapp.ui.components.DuvanShotBottomBar
import com.enesduvan.duvanshotapp.ui.components.MainNavTab
import com.enesduvan.duvanshotapp.ui.components.SampleAnalysisPickerSheet
import com.enesduvan.duvanshotapp.ui.model.AppLanguage
import com.enesduvan.duvanshotapp.ui.model.SampleUiData
import com.enesduvan.duvanshotapp.ui.model.ScreenshotCategory
import com.enesduvan.duvanshotapp.ui.model.ScreenshotUiItem
import com.enesduvan.duvanshotapp.ui.model.SmartActionType
import com.enesduvan.duvanshotapp.ui.model.ThemeMode
import com.enesduvan.duvanshotapp.ui.theme.color.AppTheme
import java.util.Locale
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DuvanShotAppRoot()
        }
    }
}

private object AppRoutes {
    const val HOME = "home"
    const val CATEGORIES = "categories"
    const val SEARCH = "search"
    const val SEARCH_WITH_CAT = "search?category={category}"
    const val STATS = "stats"
    const val ANALYSIS = "analysis/{screenshotId}"
    const val RESULT = "result/{screenshotId}"
    const val DETAIL = "detail/{screenshotId}"
    const val SETTINGS = "settings"
    const val PREMIUM = "premium"

    fun search(category: ScreenshotCategory? = null): String =
        if (category == null) SEARCH else "search?category=${category.name}"

    fun analysis(id: String): String = "analysis/$id"
    fun result(id: String): String = "result/$id"
    fun detail(id: String): String = "detail/$id"
}

@Composable
fun DuvanShotAppRoot() {
    var themeMode by remember { mutableStateOf(ThemeMode.SYSTEM) }
    var appLanguage by remember { mutableStateOf(AppLanguage.SYSTEM) }

    val isDark = when (themeMode) {
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
    }

    val baseContext = LocalContext.current
    val baseConfig = LocalConfiguration.current
    val localizedContext = remember(baseContext, appLanguage) {
        createLocalizedContext(baseContext, appLanguage)
    }
    val localizedConfig = remember(baseConfig, localizedContext) {
        localizedContext.resources.configuration
    }

    CompositionLocalProvider(
        LocalContext provides localizedContext,
        LocalConfiguration provides localizedConfig
    ) {
        AppTheme(darkTheme = isDark) {
            DuvanShotMainContent(
                themeMode = themeMode,
                appLanguage = appLanguage,
                onChangeTheme = { themeMode = it },
                onChangeLanguage = { appLanguage = it }
            )
        }
    }
}

@Composable
private fun DuvanShotMainContent(
    themeMode: ThemeMode,
    appLanguage: AppLanguage,
    onChangeTheme: (ThemeMode) -> Unit,
    onChangeLanguage: (AppLanguage) -> Unit
) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    val screenshots = remember {
        mutableStateListOf<ScreenshotUiItem>().apply { addAll(SampleUiData.screenshots) }
    }
    val suggestions = remember { SampleUiData.homeSuggestions }
    var showSamplePicker by remember { mutableStateOf(false) }

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val context = LocalContext.current
    @Suppress("DEPRECATION")
    val clipboard = LocalClipboardManager.current

    val showMessage: (String) -> Unit = { msg ->
        scope.launch {
            snackbarHostState.currentSnackbarData?.dismiss()
            snackbarHostState.showSnackbar(msg)
        }
    }

    val handleSmartAction: (ScreenshotUiItem, SmartActionType) -> Unit = { item, action ->
        when (action) {
            SmartActionType.CREATE_REMINDER -> {
                showMessage(context.getString(R.string.msg_reminder_preview, item.title))
            }
            SmartActionType.ADD_CALENDAR -> {
                showMessage(context.getString(R.string.msg_calendar_preview, item.title))
            }
            SmartActionType.ADD_COLLECTION -> {
                val catName = context.getString(item.category.labelRes)
                showMessage(context.getString(R.string.msg_collection_added, catName))
            }
            SmartActionType.COPY_TEXT -> {
                clipboard.setText(AnnotatedString(item.ocrText))
                showMessage(context.getString(R.string.msg_copied_clipboard))
            }
            SmartActionType.COPY_IBAN -> {
                val ibanField = item.extractedFields.firstOrNull { it.copyable }?.value ?: item.ocrText
                clipboard.setText(AnnotatedString(ibanField))
                showMessage(context.getString(R.string.msg_copied_clipboard))
            }
            SmartActionType.SAVE_PDF -> {
                showMessage(context.getString(R.string.msg_pdf_preview))
            }
            SmartActionType.TRANSLATE -> {
                navController.navigate(AppRoutes.detail(item.id))
            }
            SmartActionType.SHARE -> {
                showMessage(context.getString(R.string.msg_share_preview))
            }
            SmartActionType.ADD_CONTACT -> {
                showMessage(context.getString(R.string.msg_contact_preview))
            }
            SmartActionType.OPEN_MAP -> {
                showMessage(context.getString(R.string.msg_map_preview))
            }
        }
    }

    val currentMainTabRoute = when {
        currentRoute == AppRoutes.HOME -> MainNavTab.HOME.route
        currentRoute == AppRoutes.CATEGORIES -> MainNavTab.CATEGORIES.route
        currentRoute?.startsWith(AppRoutes.SEARCH) == true -> MainNavTab.SEARCH.route
        currentRoute == AppRoutes.STATS -> MainNavTab.STATS.route
        else -> null
    }

    val showBottomBar = currentMainTabRoute != null
    val showAnalyzeFab = currentRoute == AppRoutes.HOME || currentRoute == AppRoutes.CATEGORIES

    val galleryViewModel: MainActivityViewModel = viewModel()
    val selectedGalleryUri by galleryViewModel.selectedImageUri.collectAsState()

    val galleryPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri: Uri? ->
        galleryViewModel.onImageSelected(uri)
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        bottomBar = {
            if (showBottomBar) {
                DuvanShotBottomBar(
                    currentRoute = currentMainTabRoute,
                    onSelectTab = { tab ->
                        val target = when (tab) {
                            MainNavTab.HOME -> AppRoutes.HOME
                            MainNavTab.CATEGORIES -> AppRoutes.CATEGORIES
                            MainNavTab.SEARCH -> AppRoutes.SEARCH
                            MainNavTab.STATS -> AppRoutes.STATS
                        }
                        navController.navigate(target) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }
        },
        floatingActionButton = {
            if (showAnalyzeFab) {
                FloatingActionButton(
                    onClick = {
                        /*showSamplePicker = true //örnek data */
                        galleryPickerLauncher.launch(
                            PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                        )},
                    shape = CircleShape,
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_scan_frame),
                        contentDescription = stringResource(R.string.cd_new_analysis),
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    top = if (showBottomBar) innerPadding.calculateTopPadding() else 0.dp,
                    bottom = if (showBottomBar) innerPadding.calculateBottomPadding() else 0.dp
                )
        ) {
            NavHost(
                navController = navController,
                startDestination = AppRoutes.HOME
            ) {
                composable(AppRoutes.HOME) {
                    HomeScreen(
                        screenshots = screenshots,
                        suggestions = suggestions,
                        onSuggestionAction = { suggestion, action ->
                            val target = screenshots.firstOrNull { it.id == suggestion.screenshotId }
                                ?: screenshots.first()
                            handleSmartAction(target, action)
                        },
                        onOpenScreenshot = { id ->
                            navController.navigate(AppRoutes.detail(id))
                        },
                        onOpenCategories = {
                            navController.navigate(AppRoutes.CATEGORIES) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        onOpenSettings = { navController.navigate(AppRoutes.SETTINGS) },
                        onOpenPremium = { navController.navigate(AppRoutes.PREMIUM) },
                        onStartQuickAnalysis = { showSamplePicker = true }
                    )
                }

                composable(AppRoutes.CATEGORIES) {
                    CategoryScreen(
                        screenshots = screenshots,
                        onSelectCategory = { category ->
                            navController.navigate(AppRoutes.search(category))
                        },
                        onOpenSearch = {
                            navController.navigate(AppRoutes.SEARCH)
                        },
                        onStartAnalysis = { showSamplePicker = true }
                    )
                }

                composable(
                    route = AppRoutes.SEARCH_WITH_CAT,
                    arguments = listOf(
                        navArgument("category") {
                            type = NavType.StringType
                            nullable = true
                            defaultValue = null
                        }
                    )
                ) { entry ->
                    val catArg = entry.arguments?.getString("category")
                    val initialCategory = catArg?.let { name ->
                        ScreenshotCategory.entries.firstOrNull { it.name == name }
                    }
                    SearchScreen(
                        screenshots = screenshots,
                        initialCategory = initialCategory,
                        onOpenScreenshot = { id ->
                            navController.navigate(AppRoutes.detail(id))
                        }
                    )
                }

                composable(AppRoutes.STATS) {
                    StatisticsScreen()
                }

                composable(
                    route = AppRoutes.ANALYSIS,
                    arguments = listOf(navArgument("screenshotId") { type = NavType.StringType })
                ) { entry ->
                    val id = entry.arguments?.getString("screenshotId")
                    val item = screenshots.firstOrNull { it.id == id } ?: screenshots.first()
                    AnalysisScreen(
                        screenshot = item,
                        onCancel = { navController.popBackStack() },
                        onAnalysisFinished = { finishedId ->
                            navController.navigate(AppRoutes.result(finishedId)) {
                                popUpTo(AppRoutes.ANALYSIS) { inclusive = true }
                            }
                        }
                    )
                }

                composable(
                    route = AppRoutes.RESULT,
                    arguments = listOf(navArgument("screenshotId") { type = NavType.StringType })
                ) { entry ->
                    val id = entry.arguments?.getString("screenshotId")
                    val item = screenshots.firstOrNull { it.id == id } ?: screenshots.first()
                    AnalysisResultScreen(
                        screenshot = item,
                        onBack = { navController.popBackStack() },
                        onDone = {
                            navController.navigate(AppRoutes.HOME) {
                                popUpTo(AppRoutes.HOME) { inclusive = true }
                            }
                        },
                        onOpenDetail = { targetId ->
                            navController.navigate(AppRoutes.detail(targetId))
                        },
                        onActionTriggered = handleSmartAction,
                        onCategoryChanged = { newCat ->
                            val idx = screenshots.indexOfFirst { it.id == item.id }
                            if (idx >= 0) {
                                screenshots[idx] = screenshots[idx].copy(category = newCat)
                            }
                            showMessage(
                                context.getString(
                                    R.string.msg_category_updated,
                                    context.getString(newCat.labelRes)
                                )
                            )
                        }
                    )
                }

                composable(
                    route = AppRoutes.DETAIL,
                    arguments = listOf(navArgument("screenshotId") { type = NavType.StringType })
                ) { entry ->
                    val id = entry.arguments?.getString("screenshotId")
                    val item = screenshots.firstOrNull { it.id == id } ?: screenshots.first()
                    DetailScreen(
                        screenshot = item,
                        onBack = { navController.popBackStack() },
                        onActionTriggered = handleSmartAction,
                        onCopyField = { value ->
                            clipboard.setText(AnnotatedString(value))
                            showMessage(context.getString(R.string.msg_copied_clipboard))
                        },
                        onCategoryChanged = { newCat ->
                            val idx = screenshots.indexOfFirst { it.id == item.id }
                            if (idx >= 0) {
                                screenshots[idx] = screenshots[idx].copy(category = newCat)
                            }
                            showMessage(
                                context.getString(
                                    R.string.msg_category_updated,
                                    context.getString(newCat.labelRes)
                                )
                            )
                        },
                        onUpdateOcrText = { updatedText ->
                            val idx = screenshots.indexOfFirst { it.id == item.id }
                            if (idx >= 0) {
                                screenshots[idx] = screenshots[idx].copy(ocrText = updatedText)
                            }
                            showMessage(context.getString(R.string.msg_note_saved))
                        }
                    )
                }

                composable(AppRoutes.SETTINGS) {
                    SettingsScreen(
                        themeMode = themeMode,
                        appLanguage = appLanguage,
                        onChangeTheme = onChangeTheme,
                        onChangeLanguage = onChangeLanguage,
                        onOpenPremium = { navController.navigate(AppRoutes.PREMIUM) },
                        onBack = { navController.popBackStack() }
                    )
                }

                composable(AppRoutes.PREMIUM) {
                    PremiumScreen(
                        onBack = { navController.popBackStack() }
                    )
                }
            }
        }
    }
    /*
    if (showSamplePicker) {
        galleryPickerLauncher.launch(
            PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
        )
        SampleAnalysisPickerSheet(
            samples = screenshots,
            onPickSample = { sample ->
                navController.navigate(AppRoutes.analysis(sample.id))
            },
            onDismiss = { showSamplePicker = false }
        )
    }*/
}

private fun createLocalizedContext(base: Context, language: AppLanguage): Context {
    if (language == AppLanguage.SYSTEM) return base
    val locale = when (language) {
        AppLanguage.TURKISH -> Locale.forLanguageTag("tr")
        AppLanguage.ENGLISH -> Locale.forLanguageTag("en")
        AppLanguage.SYSTEM -> return base
    }
    val config = Configuration(base.resources.configuration)
    config.setLocale(locale)
    return base.createConfigurationContext(config)
}

@Preview(showBackground = true)
@Composable
private fun DuvanShotAppPreview() {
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
