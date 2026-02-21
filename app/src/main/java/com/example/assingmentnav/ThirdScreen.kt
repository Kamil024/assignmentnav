package com.example.assingmentnav

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment

import androidx.compose.ui.Modifier
import androidx.compose.ui.text.toLowerCase
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import java.util.Locale

@Composable
fun ThirdScreen(navController: NavController){
    var nameBoy by remember {
        mutableStateOf("")
    }
    var nameGirl by remember {
        mutableStateOf("")
    }



    //FLAMES
    var F by remember {
        mutableStateOf("Friendship")
    }
    var L by remember {
        mutableStateOf("Love")
    }
    var A by remember {
        mutableStateOf("Affection")
    }
    var M by remember {
        mutableStateOf("Marraige")
    }
    var E by remember {
        mutableStateOf("Enemy")
    }
    var s by remember {
        mutableStateOf("Siblings")
    }
    //FLAMES


    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxSize()
    ) {

        Text(text = "♥FLAMES♥", fontSize = 60.sp)
        Spacer(modifier = Modifier.height(30.dp))

        Row {
            Text(text = "Name 1: ", fontSize = 20.sp)
            OutlinedTextField(value = nameBoy, onValueChange = {nameBoy = it})
        }

        Spacer(modifier = Modifier.height(10.dp))

        Text(text = "TEST")

        Spacer(modifier = Modifier.height(10.dp))

        Row {
            Text(text = "Name 2: ", fontSize = 20.sp)
            OutlinedTextField(value = nameGirl, onValueChange = {nameGirl = it})
        }


        Spacer(modifier = Modifier.height(30.dp))

        var nameBoyN = nameBoy.lowercase().toSet()
        var nameGirlN = nameGirl.lowercase().toSet()
        Row {
            Button(onClick = {
                if (nameBoy.isNotEmpty() && nameGirl.isNotEmpty()) {
                    val diff = (nameBoyN - nameGirlN) + (nameGirlN - nameBoyN)
                    var fusion = diff.size
                    navController.navigate("flame?fusion=$fusion")
                }
            }) {
                Text(text = "Calculate")
            }

            Spacer(modifier = Modifier.width(30.dp))
            Button(onClick = {
                nameBoy = ""
                nameGirl = ""
                }) {
                Text(text = "Reset")
            }
        }

    }
}

@Preview(showBackground = true)
@Composable
fun ThirdScreen(){
    var navController = rememberNavController()
    
    ThirdScreen(navController = navController)
}