package com.shishusneh.app.ui.screens

import android.content.Intent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.PictureAsPdf
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.shishusneh.app.ui.components.EmptyState
import com.shishusneh.app.ui.components.ShishuCard
import com.shishusneh.app.utils.DateUtils
import com.shishusneh.app.utils.ReportExporter
import com.shishusneh.app.viewmodel.ProfileViewModel

@Composable
fun ProfileScreen(viewModel: ProfileViewModel = hiltViewModel()) {
    val profile by viewModel.profile.collectAsStateWithLifecycle()
    val context = LocalContext.current
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text("Profile", style = MaterialTheme.typography.headlineMedium)
            Text("Local, offline-first baby care record", style = MaterialTheme.typography.bodyLarge)
        }
        item {
            if (profile == null) {
                EmptyState("Complete onboarding to create baby's profile.")
            } else {
                val baby = profile!!
                ShishuCard {
                    Text(baby.babyName, style = MaterialTheme.typography.titleLarge)
                    Text("Mother: ${baby.motherName}")
                    Text("Gender: ${baby.gender}")
                    Text("Date of birth: ${DateUtils.format(baby.dateOfBirthEpochDay)}")
                    Text("Birth weight: ${baby.birthWeightKg} kg")
                    Text("Birth height: ${baby.birthHeightCm} cm")
                }
                ShishuCard {
                    Text("Export baby report", style = MaterialTheme.typography.titleLarge)
                    Text("Creates a simple PDF from the locally stored profile.")
                    Button(
                        onClick = {
                            val uri = ReportExporter.exportProfileReport(context, baby)
                            val intent = Intent(Intent.ACTION_SEND).apply {
                                type = "application/pdf"
                                putExtra(Intent.EXTRA_STREAM, uri)
                                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                            }
                            context.startActivity(Intent.createChooser(intent, "Share baby report"))
                        },
                        modifier = Modifier.fillMaxWidth().height(52.dp)
                    ) {
                        Icon(Icons.Rounded.PictureAsPdf, contentDescription = null)
                        Text("Export PDF")
                    }
                }
            }
        }
    }
}
