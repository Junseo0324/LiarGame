package com.devhjs.liargame.ui.screen

import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.devhjs.liargame.domain.model.Role
import com.devhjs.liargame.ui.viewmodel.GameViewModel

@Composable
fun RoleCheckScreen(viewModel: GameViewModel) {
    val players by viewModel.players.collectAsState()
    var currentPlayerIndex by remember { mutableIntStateOf(0) }
    var isKeywordVisible by remember { mutableStateOf(false) }

    if (players.isEmpty()) return

    val currentPlayer = players.getOrNull(currentPlayerIndex)

    LaunchedEffect(currentPlayerIndex) {
        if (currentPlayerIndex >= players.size) {
            viewModel.setPlayingPhase()
        }
    }

    if (currentPlayer != null) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                "Player ${currentPlayerIndex + 1}",
                style = MaterialTheme.typography.headlineLarge
            )
            Spacer(modifier = Modifier.height(32.dp))
            
            Text("Pass the phone to Player ${currentPlayerIndex + 1}", style = MaterialTheme.typography.bodyLarge)
            Spacer(modifier = Modifier.height(16.dp))

            // Hold area
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .pointerInput(Unit) {
                        detectTapGestures(
                            onPress = {
                                isKeywordVisible = true
                                tryAwaitRelease()
                                isKeywordVisible = false
                            }
                        )
                    },
                contentAlignment = Alignment.Center
            ) {
                Card(
                    modifier = Modifier.fillMaxSize(),
                    colors = CardDefaults.cardColors(
                        containerColor = if (isKeywordVisible) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant
                    )
                ) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        if (isKeywordVisible) {
                            when (val role = currentPlayer.role) {
                                is Role.Citizen -> {
                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                        Text("CITIZEN", style = MaterialTheme.typography.titleMedium)
                                        Text(role.keyword, style = MaterialTheme.typography.displayMedium)
                                    }
                                }
                                is Role.Liar -> {
                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                        Text("LIAR", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.error)
                                        Text(role.keyword, style = MaterialTheme.typography.displayMedium)
                                    }
                                }
                            }
                        } else {
                            Text("HOLD TO REVEAL", style = MaterialTheme.typography.titleLarge)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = {
                    viewModel.confirmRole(currentPlayer.id)
                    currentPlayerIndex++
                },
                enabled = !isKeywordVisible // Prevent clicking while holding (optional)
            ) {
                Text(if (currentPlayerIndex < players.size - 1) "Next Player" else "Start Game")
            }
        }
    }
}
