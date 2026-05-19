package com.shishusneh.app

import android.Manifest
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.shishusneh.app.navigation.BottomDestination
import com.shishusneh.app.navigation.Routes
import com.shishusneh.app.navigation.bottomDestinations
import com.shishusneh.app.ui.screens.FeedingScreen
import com.shishusneh.app.ui.screens.GrowthScreen
import com.shishusneh.app.ui.screens.HomeScreen
import com.shishusneh.app.ui.screens.MilestonesScreen
import com.shishusneh.app.ui.screens.OnboardingScreen
import com.shishusneh.app.ui.screens.ProfileScreen
import com.shishusneh.app.ui.screens.VaccinesScreen
import com.shishusneh.app.ui.theme.ShishuSnehTheme
import com.shishusneh.app.viewmodel.AppViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ShishuSnehTheme {
                NotificationPermissionRequest()
                ShishuSnehApp()
            }
        }
    }
}

@Composable
private fun NotificationPermissionRequest() {
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
        val launcher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) {}
        LaunchedEffect(Unit) {
            launcher.launch(Manifest.permission.POST_NOTIFICATIONS)
        }
    }
}

@Composable
fun ShishuSnehApp(appViewModel: AppViewModel = hiltViewModel()) {
    val profile by appViewModel.profile.collectAsStateWithLifecycle()
    val navController = rememberNavController()
    val startDestination = if (profile == null) Routes.Onboarding else BottomDestination.Home.route
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination
    val showBottomBar = currentDestination?.route != Routes.Onboarding && profile != null

    LaunchedEffect(profile) {
        if (profile != null && currentDestination?.route == Routes.Onboarding) {
            navController.navigate(BottomDestination.Home.route) {
                popUpTo(Routes.Onboarding) { inclusive = true }
            }
        }
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    bottomDestinations.forEach { destination ->
                        val selected = currentDestination?.hierarchy?.any { it.route == destination.route } == true
                        NavigationBarItem(
                            selected = selected,
                            onClick = {
                                navController.navigate(destination.route) {
                                    popUpTo(BottomDestination.Home.route) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = { Icon(destination.icon, contentDescription = null) },
                            label = { Text(stringResource(destination.label)) }
                        )
                    }
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = startDestination,
            modifier = Modifier.padding(padding)
        ) {
            composable(Routes.Onboarding) { OnboardingScreen() }
            composable(BottomDestination.Home.route) { HomeScreen() }
            composable(BottomDestination.Growth.route) { GrowthScreen() }
            composable(BottomDestination.Vaccines.route) { VaccinesScreen() }
            composable(BottomDestination.Feeding.route) { FeedingScreen() }
            composable(BottomDestination.Milestones.route) { MilestonesScreen() }
            composable(BottomDestination.Profile.route) { ProfileScreen() }
        }
    }
}
