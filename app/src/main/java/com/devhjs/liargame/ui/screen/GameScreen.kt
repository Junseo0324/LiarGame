package com.devhjs.liargame.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.devhjs.liargame.domain.model.GameState
import com.devhjs.liargame.ui.viewmodel.GameViewModel
import kotlinx.coroutines.delay

@Composable
fun GameScreen(viewModel: GameViewModel) {
    val gameState by viewModel.gameState.collectAsState()
    
    var timeLeft by remember { mutableLongStateOf(0L) }
    
    LaunchedEffect(gameState) {
        if (gameState is GameState.Playing) {
            val endTime = (gameState as GameState.Playing).endTime
            while (true) {
                timeLeft = (endTime - System.currentTimeMillis()).coerceAtLeast(0L)
                if (timeLeft == 0L) {
                    // Time over, maybe auto vibrate?
                }
                delay(100L) // update every 0.1s
            }
        }
    }
    
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = formatTime(timeLeft),
            style = MaterialTheme.typography.displayLarge
        )
        
        Spacer(modifier = Modifier.height(32.dp))
        
        Button(onClick = { 
            // Reveal Liar
            viewModel.finishGame(emptyList()) // MVP: Just reveal actual liar
        }) {
            Text("End Game & Reveal Liar")
        }
    }
}

fun formatTime(millis: Long): String {
    val totalSeconds = millis / 1000
    val minutes = totalSeconds / 60
    val seconds = totalSeconds % 60
    return "%02d:%02d".format(minutes, seconds)
}
