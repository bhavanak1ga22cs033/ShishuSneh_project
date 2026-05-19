package com.shishusneh.app.navigation

import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.LocalDining
import androidx.compose.material.icons.rounded.MonitorWeight
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.TaskAlt
import androidx.compose.material.icons.rounded.Vaccines
import androidx.compose.ui.graphics.vector.ImageVector
import com.shishusneh.app.R

sealed class BottomDestination(
    val route: String,
    @StringRes val label: Int,
    val icon: ImageVector
) {
    data object Home : BottomDestination("home", R.string.nav_home, Icons.Rounded.Home)
    data object Growth : BottomDestination("growth", R.string.nav_growth, Icons.Rounded.MonitorWeight)
    data object Vaccines : BottomDestination("vaccines", R.string.nav_vaccines, Icons.Rounded.Vaccines)
    data object Feeding : BottomDestination("feeding", R.string.nav_feeding, Icons.Rounded.LocalDining)
    data object Milestones : BottomDestination("milestones", R.string.nav_milestones, Icons.Rounded.TaskAlt)
    data object Profile : BottomDestination("profile", R.string.nav_profile, Icons.Rounded.Person)
}

object Routes {
    const val Onboarding = "onboarding"
}

val bottomDestinations = listOf(
    BottomDestination.Home,
    BottomDestination.Growth,
    BottomDestination.Vaccines,
    BottomDestination.Feeding,
    BottomDestination.Milestones,
    BottomDestination.Profile
)
