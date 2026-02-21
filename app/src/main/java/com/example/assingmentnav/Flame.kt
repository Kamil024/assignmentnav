package com.example.assingmentnav

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

@Composable
fun flame(fusion: String, navController: NavController) {

    var fuse = fusion.toInt()

    val flames = listOf(
        "Friends",
        "Lovers",
        "Affection",
        "Marriage",
        "Enemy",
        "Siblings")

    while (fuse > 6) {
        fuse -= 6
    }

    val result = flames[fuse - 1]

    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "FLAMES", fontSize = 30.sp)

        Spacer(modifier = Modifier.height(10.dp))

        Text(text = "Result: $result", fontSize = 20.sp)

        Text(text = "$fusion", fontSize = 20.sp)
    }
}

@Preview(showBackground = true)
@Composable
fun flame(){
    var navController = rememberNavController()

    ThirdScreen(navController = navController)
}