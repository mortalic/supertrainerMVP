package com.example.soccertrainingmvp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.soccertrainingmvp.ui.theme.SoccerTrainingMVPTheme
import com.example.soccertrainingmvp.ui.vm.DrillViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SoccerTrainingMVPTheme {
                Surface(Modifier.fillMaxSize()) {
                    DrillScreen()
                }
            }
        }
    }
}
@Composable
fun DrillScreen(vm: DrillViewModel = viewModel()) {
    val drills by vm.drills.collectAsState()
    var text by remember { mutableStateOf("") }

    LaunchedEffect(Unit) { vm.seedIfEmpty() }

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("Drill Library", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(12.dp))

        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(
                value = text,
                onValueChange = { text = it },
                modifier = Modifier.weight(1f),
                label = { Text("New drill name") },
                singleLine = true
            )
            Button(
                onClick = { vm.add(text); text = "" },
                enabled = text.trim().isNotEmpty()
            ) { Text("Add") }
        }

        Spacer(Modifier.height(12.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(drills, key = { it.id }) { drill ->
                Card {
                    Row(
                        Modifier.fillMaxWidth().padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(Modifier.weight(1f)) {
                            Text(drill.name, style = MaterialTheme.typography.titleMedium)
                            if (drill.notes.isNotBlank()) {
                                Spacer(Modifier.height(4.dp))
                                Text(drill.notes, style = MaterialTheme.typography.bodyMedium)
                            }
                        }
                        TextButton(onClick = { vm.delete(drill.id) }) { Text("Delete") }
                    }
                }
            }
        }
    }
}
