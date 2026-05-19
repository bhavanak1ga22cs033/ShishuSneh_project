package com.shishusneh.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.MonitorWeight
import androidx.compose.material.icons.rounded.TipsAndUpdates
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.shishusneh.app.ui.components.MetricCard
import com.shishusneh.app.ui.components.ShishuCard
import com.shishusneh.app.ui.theme.Mint
import com.shishusneh.app.ui.theme.RoseSoft
import com.shishusneh.app.utils.DateUtils
import com.shishusneh.app.viewmodel.HomeViewModel

@Composable
fun HomeScreen(viewModel: HomeViewModel = hiltViewModel()) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Text("Namaste, ${state.profile?.motherName.orEmpty()}", style = MaterialTheme.typography.headlineMedium)
            Text("A calm guide for ${state.profile?.babyName ?: "your baby"}", style = MaterialTheme.typography.bodyLarge)
        }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.weight(1f)) {
                    MetricCard(
                        icon = Icons.Rounded.Favorite,
                        title = "Baby age",
                        value = state.profile?.let { DateUtils.babyAgeText(it.dateOfBirthEpochDay) } ?: "-"
                    )
                }
                Column(Modifier.weight(1f)) {
                    MetricCard(
                        icon = Icons.Rounded.MonitorWeight,
                        title = "Latest weight",
                        value = state.latestGrowth?.let { "${it.weightKg} kg" } ?: "Add now",
                        color = Mint
                    )
                }
            }
        }
        item {
            MetricCard(
                icon = Icons.Rounded.CalendarMonth,
                title = "Next vaccination",
                value = state.nextVaccine?.let { "${it.vaccineName}, ${DateUtils.format(it.dueDateEpochDay)}" } ?: "All caught up",
                color = RoseSoft
            )
        }
        item {
            ShishuCard {
                Text("Growth summary", style = MaterialTheme.typography.titleLarge)
                Text(state.growthStatus, style = MaterialTheme.typography.bodyLarge)
            }
        }
        item {
            ShishuCard {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    androidx.compose.material3.Icon(Icons.Rounded.TipsAndUpdates, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Column {
                        Text("Daily feeding tip", style = MaterialTheme.typography.titleLarge)
                        Text(state.tip?.tip ?: "Tips will appear after setup.", style = MaterialTheme.typography.bodyLarge)
                    }
                }
            }
        }
        item {
            ShishuCard {
                Text("Development progress", style = MaterialTheme.typography.titleLarge)
                LinearProgressIndicator(
                    progress = { state.milestoneProgress / 100f },
                    modifier = Modifier.fillMaxWidth()
                )
                Text("${state.milestoneProgress}% milestones completed", style = MaterialTheme.typography.bodyLarge)
            }
        }
    }
}
