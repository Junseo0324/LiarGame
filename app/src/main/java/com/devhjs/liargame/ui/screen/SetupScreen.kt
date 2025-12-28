package com.devhjs.liargame.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.devhjs.liargame.domain.model.GameConfig
import com.devhjs.liargame.ui.viewmodel.GameViewModel

import com.devhjs.liargame.ui.component.CustomSlider

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SetupScreen(viewModel: GameViewModel) {
    var totalPlayers by remember { mutableFloatStateOf(3f) }
    var liarCount by remember { mutableFloatStateOf(1f) }
    var selectedCategory by remember { mutableStateOf("랜덤") }
    var categories by remember { mutableStateOf(listOf("랜덤")) }

    LaunchedEffect(Unit) {
        val cats = viewModel.getCategories()
        categories = listOf("랜덤") + cats
    }

    Scaffold(
        topBar = { CenterAlignedTopAppBar(title = { Text("Liar Game Setup") }) }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            Column {
                Text("Total Players: ${totalPlayers.toInt()}", style = MaterialTheme.typography.titleMedium)
                CustomSlider(
                    value = totalPlayers,
                    onValueChange = { totalPlayers = it },
                    valueRange = 3f..20f,
                    steps = 16
                )
            }

            Column {
                Text("Liar Count: ${liarCount.toInt()}", style = MaterialTheme.typography.titleMedium)
                CustomSlider(
                    value = liarCount,
                    onValueChange = { liarCount = it },
                    valueRange = 1f..((totalPlayers.toInt() / 2).coerceAtLeast(1).toFloat()),
                    steps = ((totalPlayers.toInt() / 2).coerceAtLeast(1) - 1).coerceAtLeast(0)
                )
            }

            Column {
                Text("Category", style = MaterialTheme.typography.titleMedium)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    categories.forEach { category ->
                         FilterChip(
                             selected = selectedCategory == category,
                             onClick = { selectedCategory = category },
                             label = { Text(category) }
                         )
                    }
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = {
                    viewModel.startGame(
                        GameConfig(
                            totalPlayers = totalPlayers.toInt(),
                            liarCount = liarCount.toInt(),
                            category = selectedCategory
                        )
                    )
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Start Game")
            }
        }
    }
}
