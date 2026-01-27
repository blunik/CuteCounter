package com.example.cutecounter.ui.presentation.screen

import android.media.MediaPlayer
import android.view.HapticFeedbackConstants
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cutecounter.domain.Counter
import com.example.cutecounter.ui.theme.CuteCounterTheme
import com.example.cutecounter.ui.theme.SecondaryBackground

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun CounterDetailScreen(
    counter: Counter,
    onIncrement: (value: Int) -> Unit,
    onDecrement: (value: Int) -> Unit,
    onReset: () -> Unit,
) {
    val context = LocalContext.current

    fun playClickSound() {
        MediaPlayer.create(context, android.provider.Settings.System.DEFAULT_NOTIFICATION_URI)
            .apply {
                setOnCompletionListener { release() }
                start()
            }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        color = Color.Black,
                        text = counter.name,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth(),
                        fontSize = 40.sp,
                    )
                },
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            verticalArrangement = Arrangement.Bottom,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = counter.value.toString(),
                style = MaterialTheme.typography.displayLarge,
                fontSize = 240.sp,
                color = Color.Black
            )

            Spacer(modifier = Modifier.height(40.dp))



            Row {
                Button(
                    shape = RoundedCornerShape(20.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = SecondaryBackground,
                        contentColor = Color.Black
                    ),
                    onClick = {
                        playClickSound()
                        onIncrement(5)
                    }) { Text("+5", fontSize = 30.sp, color = Color.Black) }
                Spacer(modifier = Modifier.width(40.dp))
                Button(
                    shape = RoundedCornerShape(20.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = SecondaryBackground,
                        contentColor = Color.Black
                    ),
                    onClick = {
                        playClickSound()
                        onIncrement(5)
                    }) { Text("+10", fontSize = 30.sp, color = Color.Black) }
            }

            Spacer(modifier = Modifier.height(36.dp))

            Row {
                Button(
                    modifier = Modifier.width(160.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = SecondaryBackground,
                        contentColor = Color.Black
                    ),
                    onClick = {
                        if (counter.value > 0) {
                            playClickSound()
                            onDecrement(1)
                        }
                    },
                ) {
                    Text("-", fontSize = 80.sp, color = Color.Black)
                }

                Spacer(modifier = Modifier.width(60.dp))

                Button(
                    modifier = Modifier.width(160.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = SecondaryBackground,
                        contentColor = Color.Black
                    ),
                    onClick = {
                        playClickSound()
                        onIncrement(1)
                    },
                    enabled = true
                ) {
                    Text("+", fontSize = 80.sp, color = Color.Black)
                }


            }
            Button(
                modifier = Modifier
                    .padding(top = 24.dp)
                    .width(220.dp),
                shape = RoundedCornerShape(20.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFEF5350), // мягкий красный
                    contentColor = Color.White
                ),
                onClick = {
                    onReset()
                },
            ) {
                Text("Reset", fontSize = 28.sp)
            }

            Spacer(modifier = Modifier.height(60.dp))
        }


    }
}


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun CounterDetailsScreenPreview() {
    CuteCounterTheme {
        CounterDetailScreen(
            counter = Counter(1L, "Счетчик", 10),
            onDecrement = {},
            onIncrement = {},
            onReset = {})
    }
}