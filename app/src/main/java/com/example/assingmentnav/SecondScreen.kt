package com.example.assingmentnav

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun SecondScreen(navController: NavController) {
    var clickers by remember { mutableStateOf(0) }
    var startSet by remember { mutableStateOf(0) }
    var add by remember { mutableStateOf(30) }

    var click by remember { mutableStateOf(false) }
    val coroutineScope = rememberCoroutineScope()

    var timerJob: Job? by remember { mutableStateOf(null) }

    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxSize()
    ) {
        val hour = startSet / 3600
        val min = (startSet % 3600) / 60
        val sec = startSet % 60

        Text(
            text = "CountDown: %02d:%02d:%02d".format(hour, min, sec),
            fontSize = 30.sp
        )
        Row {
            Button(onClick = { startSet += add }) {
                // Add time
                Text(text = "+")
            }
            Spacer(modifier = Modifier.width(30.dp))
            Button(onClick = {
                startSet -= add
                if (startSet < 0) {
                    startSet = 0
                }
            }) {
                // Subtract time
                Text(text = "-")
            }
        }

        Button(
            onClick = {
                click = !click
                if(click){
                    timerJob = coroutineScope.launch {
                        repeat(startSet){
                            delay(1000)
                            startSet--
                        }
                    }

                }else{timerJob?.cancel()}
            }

        ) {
            // Start timer
            Text(text = if (click) "Stop Timer" else "Start Timer")
        }

        Spacer(modifier = Modifier.height(30.dp))

        Button(
            onClick = {
                if (click && startSet > 0) {
                    clickers++
                }
            },
            enabled = click && startSet > 0,

            modifier = Modifier.size(100.dp, 100.dp),
            shape = RoundedCornerShape(8.dp)
        ) {
            // Click counter
            Text(text = "CLICK!")
        }

        Spacer(modifier = Modifier.height(30.dp))

        Button(onClick = {
            startSet = 0
            clickers = 0
        }) {
            // Reset timer
            Text(text = "Reset")
        }

        Text(text = "Clicks: $clickers")
    }
}

@Preview(showBackground = true)
@Composable
fun SecondScreenPreview() {
    val navController = rememberNavController()
    SecondScreen(navController = navController)
}
