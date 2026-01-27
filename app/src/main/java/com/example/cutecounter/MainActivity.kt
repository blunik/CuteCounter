package com.example.cutecounter

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.cutecounter.domain.CounterProviders
import com.example.cutecounter.ui.presentation.CounterViewModel
import com.example.cutecounter.ui.presentation.navigation.Screen
import com.example.cutecounter.ui.presentation.screen.CounterDetailScreen
import com.example.cutecounter.ui.presentation.screen.CounterListScreen
import com.example.cutecounter.ui.theme.CuteCounterTheme

class MainActivity : ComponentActivity() {
    private lateinit var viewModel: CounterViewModel
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        viewModel = CounterProviders.provideCounterViewModel(this)

        setContent {
            CuteCounterTheme {
                val navController = rememberNavController()


                NavHost(navController, startDestination = Screen.CounterList.route) {
                    composable(route = Screen.CounterList.route) {

                        val counters by viewModel.counters.collectAsState()

                        CounterListScreen(
                            counters = counters,
                            onAddCounter = { name -> viewModel.addCounter(name) },
                            onCounterDetailClick = { id ->
                                navController.navigate(route = Screen.CounterDetail.createRoute(id))
                            },
                            onDeleteCounter = { viewModel.deleteCounter(it) }
                        )
                    }

                    composable(
                        route = Screen.CounterDetail.route,
                        arguments = listOf(navArgument("counterId") {
                            type =
                                NavType.LongType
                        })
                    ) { backStackEntry ->

                        val counterId = backStackEntry.arguments?.getLong("counterId") ?: 0

                        val counter =
                            viewModel.counters.collectAsState().value.find { it.id == counterId }
                                ?: return@composable

                        CounterDetailScreen(
                            counter = counter,
                            onIncrement = { viewModel.increment(counter.id, value = it) },
                            onDecrement = { viewModel.decrement(counter.id, value = it) },
                            onReset = { viewModel.onReset(counter.id) }
                        )
                    }
                }
            }
        }
    }


}

