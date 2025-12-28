package com.devhjs.liargame

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.hilt.navigation.compose.hiltViewModel
import com.devhjs.liargame.ui.navigation.LiarGameNavGraph
import com.devhjs.liargame.ui.theme.LiarGameTheme
import com.devhjs.liargame.ui.viewmodel.GameViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LiarGameTheme {
                val viewModel: GameViewModel = hiltViewModel()
                LiarGameNavGraph(viewModel = viewModel)
            }
        }
    }
}