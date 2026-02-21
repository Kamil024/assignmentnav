package com.example.assingmentnav

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.assingmentnav.ui.theme.AssingmentNavTheme
import com.example.myapplication.FourthScreen
import shing

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AssingmentNavTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Mainapp("")
                }
            }
        }
    }
}

@Composable
fun Mainapp(name: String, modifier: Modifier = Modifier) {
    var navController = rememberNavController();
    NavHost(navController = navController, startDestination = "firstscreen") {
        composable("firstscreen"){
            FirstScreen( navController = navController)
        }
        //ASSINGMENT
        composable("secondscreen"){
            SecondScreen(navController=navController)
        }
        //THIRD
        composable("thirdscreen"){
            ThirdScreen(navController = navController)
        }
        composable("shing"){
            shing(navController = navController)
        }
        //THIRD
        composable("flame?fusion={fusion}"){
            var fusion = it.arguments?.getString("fusion")?:""
            flame(fusion.toString(), navController = navController)
        }
        composable("fourthscreen"){
            FourthScreen(navController = navController)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    AssingmentNavTheme {
        Mainapp("")
    }
}