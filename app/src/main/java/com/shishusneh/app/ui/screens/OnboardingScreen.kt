package com.shishusneh.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ChildCare
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.shishusneh.app.R
import com.shishusneh.app.ui.components.ErrorText
import com.shishusneh.app.ui.components.FormField
import com.shishusneh.app.ui.components.ShishuCard
import com.shishusneh.app.viewmodel.OnboardingViewModel

@Composable
fun OnboardingScreen(viewModel: OnboardingViewModel = hiltViewModel()) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        Spacer(Modifier.height(12.dp))
        Icon(Icons.Rounded.ChildCare, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
        Text(stringResource(R.string.onboarding_title), style = MaterialTheme.typography.headlineLarge)
        Text(stringResource(R.string.tagline), style = MaterialTheme.typography.bodyLarge)
        ShishuCard {
            FormField(state.motherName, viewModel::updateMotherName, stringResource(R.string.mother_name))
            FormField(state.babyName, viewModel::updateBabyName, stringResource(R.string.baby_name))
            Text(stringResource(R.string.baby_gender), style = MaterialTheme.typography.labelLarge)
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                listOf("Girl", "Boy", "Other").forEach { gender ->
                    FilterChip(selected = state.gender == gender, onClick = { viewModel.updateGender(gender) }, label = { Text(gender) })
                }
            }
            FormField(state.dob, viewModel::updateDob, "${stringResource(R.string.baby_dob)} (YYYY-MM-DD)")
            FormField(state.birthWeight, viewModel::updateBirthWeight, stringResource(R.string.birth_weight))
            FormField(state.birthHeight, viewModel::updateBirthHeight, stringResource(R.string.birth_height))
            ErrorText(state.error)
            Button(
                onClick = viewModel::save,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
            ) {
                Text(stringResource(R.string.save_profile))
            }
        }
        Text(
            "Works offline after setup. Reminders are saved on this phone.",
            modifier = Modifier.align(Alignment.CenterHorizontally),
            style = MaterialTheme.typography.bodyLarge
        )
    }
}
