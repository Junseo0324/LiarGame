package com.devhjs.liargame.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.devhjs.liargame.domain.model.GameState
import com.devhjs.liargame.ui.viewmodel.GameViewModel

@Composable
fun ResultScreen(viewModel: GameViewModel) {
    val gameState by viewModel.gameState.collectAsState()
    val players by viewModel.players.collectAsState()
    
    if (gameState !is GameState.Result) return
    
    val resultState = gameState as GameState.Result
    val actualLiars = players.filter { resultState.liarIds.contains(it.id) }
    
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Game Over", style = MaterialTheme.typography.headlineLarge)
        
        Spacer(modifier = Modifier.height(32.dp))
        
        Card(
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer)
        ) {
            Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Text("The Liar was...", style = MaterialTheme.typography.titleMedium)
                actualLiars.forEach { liar ->
                    Text("Player ${liar.id + 1}", style = MaterialTheme.typography.displaySmall)
                }
            }
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Card(
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
        ) {
            Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Text("The Keyword was", style = MaterialTheme.typography.titleMedium)
                Text(resultState.keyword, style = MaterialTheme.typography.displayMedium)
            }
        }
        
        Spacer(modifier = Modifier.height(48.dp))
        
        Button(onClick = { viewModel.resetGame() }) {
            Text("Play Again")
        }
    }
}
