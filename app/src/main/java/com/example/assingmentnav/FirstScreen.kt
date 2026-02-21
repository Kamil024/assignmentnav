package com.example.assingmentnav

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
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
fun FirstScreen(navController: NavController){
    var gogo by remember {
        mutableStateOf("")
    }
    Column(
        verticalArrangement = Arrangement.Center ,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Assingment/QUIZ", fontSize = 30.sp)

        Spacer(modifier = Modifier.height(100.dp))

        Button(onClick = { navController.navigate("secondscreen")}) {
            //secondScreen
            Text(text = "Clickers Assingment")
        }

        Button(onClick = { navController.navigate("thirdscreen") }) {
            //thirdScreen
            Text(text = "Flame Quiz 2")
        }
        
        Button(onClick = { navController.navigate("fourthscreen")}) {
            Text(text = "CLIKING")
        }
        
        Spacer(modifier = Modifier.height(100.dp))
        Text(text = "Test Subj", fontSize = 30.sp)
        Spacer(modifier = Modifier.height(10.dp))
        Button(onClick = { navController.navigate("shing")}) {
            Text(text = "CoroutineScope TEST")
        }
    }
}


@Preview(showBackground = true)
@Composable
fun FirstScreen(){
    var navController = rememberNavController()

    FirstScreen( navController = navController)
}