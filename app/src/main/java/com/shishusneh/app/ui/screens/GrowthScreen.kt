package com.shishusneh.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.shishusneh.app.R
import com.shishusneh.app.ui.components.EmptyState
import com.shishusneh.app.ui.components.ErrorText
import com.shishusneh.app.ui.components.FormField
import com.shishusneh.app.ui.components.GrowthLineChart
import com.shishusneh.app.ui.components.ShishuCard
import com.shishusneh.app.viewmodel.GrowthViewModel

@Composable
fun GrowthScreen(viewModel: GrowthViewModel = hiltViewModel()) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Text("Growth Tracker", style = MaterialTheme.typography.headlineMedium)
            Text("Monthly weight, height and head circumference", style = MaterialTheme.typography.bodyLarge)
        }
        item {
            ShishuCard {
                Text("Add monthly entry", style = MaterialTheme.typography.titleLarge)
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    FormField(state.entry.month, viewModel::updateMonth, "Month", Modifier.weight(1f))
                    FormField(state.entry.weight, viewModel::updateWeight, "Weight kg", Modifier.weight(1f))
                }
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    FormField(state.entry.height, viewModel::updateHeight, "Height cm", Modifier.weight(1f))
                    FormField(state.entry.head, viewModel::updateHead, "Head cm", Modifier.weight(1f))
                }
                ErrorText(state.entry.error)
                Button(onClick = viewModel::addRecord, modifier = Modifier.fillMaxWidth().height(52.dp)) {
                    Icon(Icons.Rounded.Add, contentDescription = null)
                    Text("Add record")
                }
            }
        }
        item {
            ShishuCard {
                Text("Health status", style = MaterialTheme.typography.titleLarge)
                Text(state.status, style = MaterialTheme.typography.bodyLarge)
            }
        }
        item {
            if (state.records.isEmpty()) {
                EmptyState(stringResource(R.string.empty_growth))
            } else {
                ShishuCard {
                    Text("Weight and height trend", style = MaterialTheme.typography.titleLarge)
                    GrowthLineChart(records = state.records)
                }
            }
        }
        items(state.records.size) { index ->
            val record = state.records[index]
            ShishuCard {
                Text("Month ${record.month}", style = MaterialTheme.typography.titleLarge)
                Text("Weight ${record.weightKg} kg  |  Height ${record.heightCm} cm  |  Head ${record.headCircumferenceCm} cm")
            }
        }
    }
}
