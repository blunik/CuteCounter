package com.example.cutecounter.ui.presentation.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cutecounter.domain.Counter
import com.example.cutecounter.ui.theme.CommonBackground
import com.example.cutecounter.ui.theme.CuteCounterTheme

@Composable
internal fun CounterListScreen(
    counters: List<Counter>,
    onAddCounter: (String) -> Unit,
    onCounterDetailClick: (Long) -> Unit,
) {
    var counterNewName by remember { mutableStateOf("") }
    var showDialog by remember { mutableStateOf(false) }
    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = { showDialog = true }) {
                Text("+")
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(top = 48.dp)
        ) {
            items(counters) { counter ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                        .clickable { onCounterDetailClick(counter.id) }
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.SpaceBetween,
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {

                        Text(
                            modifier = Modifier.fillMaxWidth(),
                            text = counter.name,
                            style = MaterialTheme.typography.bodyLarge,
                            fontSize = 60.sp,
                            textAlign = TextAlign.Center,
                        )
                        Text(
                            modifier = Modifier.fillMaxWidth(),
                            text = counter.value.toString(),
                            style = MaterialTheme.typography.bodyLarge,
                            fontSize = 60.sp,
                            textAlign = TextAlign.Center,

                        )
                    }
                }
            }

        }

        if (showDialog) {
            AlertDialog(
                onDismissRequest = { showDialog = false },
                title = { Text("Create new counter") },
                text = {
                    TextField(
                        value = counterNewName,
                        onValueChange = { counterNewName = it },
                        placeholder = { Text("Enter name") }
                    )

                },
                confirmButton = {
                    TextButton(onClick = {
                        if (counterNewName.isNotBlank()) {
                            onAddCounter(counterNewName.trim())
                            counterNewName = ""
                            showDialog = false
                        }
                    }) {
                        Text("Confirm")
                    }
                },
                dismissButton = {
                    TextButton(onClick = {
                        counterNewName = ""
                        showDialog = false
                    }) {
                        Text("Cancel")
                    }
                }
            )
        }

    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun CounterListScreenPreview() {
    CuteCounterTheme {
        CounterListScreen(
            counters = listOf(Counter(1L, "Счетчик", 10), Counter(2L, "Счетчик", 10)),
            onAddCounter = {},
            onCounterDetailClick = {},
        )
    }
}