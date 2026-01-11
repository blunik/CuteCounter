package com.example.cutecounter.ui.presentation.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.cutecounter.domain.Counter
import com.example.cutecounter.ui.theme.CuteCounterTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun CounterDetailScreen(
    counter: Counter,
    onIncrement: (value: Int) -> Unit,
    onDecrement: (value: Int) -> Unit,
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(counter.name) },
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                counter.value.toString(),
                style = MaterialTheme.typography.displayLarge
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row {
                TextButton(onClick = {
                    onIncrement(5)
                }) { Text("+5") }

                Spacer(modifier = Modifier.width(8.dp))
                TextButton(onClick = {
                    onIncrement(10)
                }) { Text("+10") }
            }

            Row {
                Button(
                    onClick = {
                        onDecrement(1)
                    },
                    enabled = counter.value > 0
                ){
                    Text("+")
                }

                Spacer(modifier = Modifier.width(8.dp))

                Button(
                    onClick = {
                        onIncrement(1)
                    },
                    enabled = counter.value > 0
                ){
                    Text("+")
                }
            }
        }


    }
}

@Preview(showBackground = true)
@Composable
fun CounterDetailsScreenPreview() {
    CuteCounterTheme {
        CounterDetailScreen(
            counter = Counter(1L, "Счетчик", 10),
            onDecrement = {},
            onIncrement = {})
    }
}