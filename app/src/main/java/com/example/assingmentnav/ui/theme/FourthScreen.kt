package com.example.myapplication
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.math.sign
@Composable
fun FourthScreen(navController: NavController){
    var score by remember {
        mutableStateOf(0)
    }
    var numtoClick by remember {
        mutableStateOf((1..9).random())
    }
    var randomNumButton by remember {
        mutableStateOf((1..9).toList().shuffled())
    }
    var operating by remember {
        mutableStateOf(false)
    }
    var timeLeft by remember {
        mutableStateOf(30)
    }
    var job : Job? by remember {
        mutableStateOf(null)
    }
    Column (verticalArrangement = Arrangement.Center, horizontalAlignment =
    Alignment.CenterHorizontally){
        if (!operating){
            Button(onClick = {
                operating = true
                job = CoroutineScope(Dispatchers.Main).launch {
                    repeat(30) {
                        delay(1000)
                        timeLeft--
                        if (timeLeft == 0){
                            operating = false
                        }
                    }
                }
            }) {
                Text(text = "Start!", fontWeight = FontWeight.Bold)
            }
        } else {
            Text(text = "$numtoClick", fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "Time Left: $timeLeft", fontStyle = FontStyle.Italic)
            LazyVerticalGrid(columns = GridCells.Fixed(3)) {
                items(randomNumButton.size) {
                    Button(onClick = {
                        if(randomNumButton[it] == numtoClick) {
                            score++
                            randomNumButton = (1..9).toList().shuffled()
                            numtoClick = (1..9).random()
                        } else {
                            randomNumButton = (1..9).toList().shuffled()
                            numtoClick = (1..9).random()
                        }
                    }) {
                        Text(text = "${randomNumButton[it]}")
                    }
                }
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
        if (timeLeft == 0){
            Text(text = "Your Score: $score", fontWeight = FontWeight.Bold, fontSize =35.sp)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FourthScreen(){
    var navController = rememberNavController()

    FourthScreen(navController = navController)
}