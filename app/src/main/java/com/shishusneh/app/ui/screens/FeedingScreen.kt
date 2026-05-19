package com.shishusneh.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.LocalDining
import androidx.compose.material.icons.rounded.WaterDrop
import androidx.compose.material3.AssistChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.shishusneh.app.ui.components.IconBubble
import com.shishusneh.app.ui.components.ShishuCard
import com.shishusneh.app.ui.theme.BabyBlue
import com.shishusneh.app.viewmodel.FeedingViewModel

@Composable
fun FeedingScreen(viewModel: FeedingViewModel = hiltViewModel()) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text("Feeding Guide", style = MaterialTheme.typography.headlineMedium)
            Text("Breastfeeding, complementary feeding and mother hydration", style = MaterialTheme.typography.bodyLarge)
        }
        item {
            ShishuCard(color = BabyBlue.copy(alpha = 0.18f)) {
                IconBubble(Icons.Rounded.WaterDrop, BabyBlue)
                Text("Tip of the Day", style = MaterialTheme.typography.titleLarge)
                Text(state.tipOfDay?.tip ?: "Loading a caring tip...", style = MaterialTheme.typography.bodyLarge)
            }
        }
        items(state.tips.size) { index ->
            val tip = state.tips[index]
            ShishuCard {
                IconBubble(Icons.Rounded.LocalDining)
                Text(tip.category, style = MaterialTheme.typography.titleLarge)
                Text(tip.tip, style = MaterialTheme.typography.bodyLarge)
                AssistChip(onClick = {}, label = { Text("${tip.ageRangeMonths} months") })
            }
        }
        item {
            ShishuCard {
                Text("Emergency health tips", style = MaterialTheme.typography.titleLarge)
                Text("Seek urgent care if baby has fast breathing, blue lips, convulsions, poor feeding, high fever, repeated vomiting or unusual sleepiness.", style = MaterialTheme.typography.bodyLarge)
            }
        }
    }
}
