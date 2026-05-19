package com.shishusneh.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Vaccines
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.shishusneh.app.ui.components.IconBubble
import com.shishusneh.app.ui.components.ShishuCard
import com.shishusneh.app.utils.DateUtils
import com.shishusneh.app.viewmodel.VaccineViewModel

@Composable
fun VaccinesScreen(viewModel: VaccineViewModel = hiltViewModel()) {
    val vaccines by viewModel.vaccines.collectAsStateWithLifecycle()
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text("Vaccination Calendar", style = MaterialTheme.typography.headlineMedium)
            Text("Based on India's infant immunization schedule", style = MaterialTheme.typography.bodyLarge)
        }
        items(vaccines.size) { index ->
            val vaccine = vaccines[index]
            ShishuCard {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
                    IconBubble(Icons.Rounded.Vaccines)
                    androidx.compose.foundation.layout.Column(Modifier.weight(1f)) {
                        Text(vaccine.vaccineName, style = MaterialTheme.typography.titleLarge)
                        Text("Due ${DateUtils.format(vaccine.dueDateEpochDay)}", style = MaterialTheme.typography.bodyLarge)
                        Text(vaccine.diseasePrevented, style = MaterialTheme.typography.bodyLarge)
                        Text(if (vaccine.completed) "Completed" else "Pending", color = if (vaccine.completed) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.primary)
                    }
                    Checkbox(checked = vaccine.completed, onCheckedChange = { viewModel.toggle(vaccine, it) })
                }
            }
        }
    }
}
