import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import kotlinx.coroutines.*

@Composable
fun shing(navController: NavController) {
    var time by remember { mutableStateOf(10) }
    var isActive by remember { mutableStateOf(false) }
    val coroutineScope = rememberCoroutineScope()
    var job: Job? by remember { mutableStateOf(null) }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Countdown: $time")

        Button(
            onClick = {
                isActive = !isActive
                if (isActive) {
                    job = coroutineScope.launch {
                        repeat(time) {
                            delay(1000)
                            time--
                        }
                    }
                } else {
                    job?.cancel()
                }
            }
        ) {
            Text(text = if (isActive) "Stop Timer" else "Start Timer")
        }
    }
}



