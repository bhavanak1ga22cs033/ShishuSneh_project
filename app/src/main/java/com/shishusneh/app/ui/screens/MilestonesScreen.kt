package com.shishusneh.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Checkbox
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.shishusneh.app.ui.components.ShishuCard
import com.shishusneh.app.viewmodel.MilestoneViewModel

@Composable
fun MilestonesScreen(viewModel: MilestoneViewModel = hiltViewModel()) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text("Development Milestones", style = MaterialTheme.typography.headlineMedium)
            Text("${state.completedCount} completed", style = MaterialTheme.typography.bodyLarge)
            LinearProgressIndicator(progress = { state.progress / 100f }, modifier = Modifier.fillMaxWidth().padding(top = 8.dp))
        }
        items(state.milestones.size) { index ->
            val milestone = state.milestones[index]
            ShishuCard {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = milestone.completed, onCheckedChange = { viewModel.toggle(milestone, it) })
                    androidx.compose.foundation.layout.Column(Modifier.weight(1f)) {
                        Text(milestone.title, style = MaterialTheme.typography.titleLarge)
                        Text(milestone.description, style = MaterialTheme.typography.bodyLarge)
                        Text("Usually weeks ${milestone.targetStartWeek}-${milestone.targetEndWeek}", style = MaterialTheme.typography.labelLarge)
                    }
                    Switch(checked = milestone.completed, onCheckedChange = { viewModel.toggle(milestone, it) })
                }
            }
        }
    }
}
