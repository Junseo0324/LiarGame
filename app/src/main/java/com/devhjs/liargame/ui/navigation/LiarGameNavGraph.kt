package com.devhjs.liargame.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.devhjs.liargame.domain.model.GameState
import com.devhjs.liargame.ui.screen.GameScreen
import com.devhjs.liargame.ui.screen.ResultScreen
import com.devhjs.liargame.ui.screen.RoleCheckScreen
import com.devhjs.liargame.ui.screen.SetupScreen
import com.devhjs.liargame.ui.viewmodel.GameViewModel

@Composable
fun LiarGameNavGraph(
    viewModel: GameViewModel,
    navController: NavHostController = rememberNavController()
) {
    val gameState by viewModel.gameState.collectAsState()

    LaunchedEffect(gameState) {
        when (gameState) {
            is GameState.Setup -> navController.navigate("setup") { popUpTo(0) }
            is GameState.RoleCheck -> navController.navigate("role_check") { popUpTo("setup") { inclusive = true } }
            is GameState.Playing -> navController.navigate("game") { popUpTo("role_check") { inclusive = true } }
            is GameState.Result -> navController.navigate("result") { popUpTo("game") { inclusive = true } }
        }
    }

    NavHost(navController = navController, startDestination = "setup") {
        composable("setup") {
            SetupScreen(viewModel = viewModel)
        }
        composable("role_check") {
            RoleCheckScreen(viewModel = viewModel)
        }
        composable("game") {
            GameScreen(viewModel = viewModel)
        }
        composable("result") {
            ResultScreen(viewModel = viewModel)
        }
    }
}
