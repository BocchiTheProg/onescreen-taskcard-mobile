package com.example.taskcard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.taskcard.ui.theme.TaskCardTheme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import androidx.compose.ui.platform.testTag

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TaskCardApp()
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    TaskCardTheme {
        Greeting("Android")
    }
}

@Composable
fun TaskCardApp() {
    var isDone by remember { mutableStateOf(false) }
    var clickCount by remember { mutableIntStateOf(0) }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.fillMaxSize()
        ) {
            TaskCard(
                isDone = isDone,
                clickCount = clickCount,
                onButtonClick = {
                    isDone = !isDone
                    clickCount++
                }
            )
        }
    }
}

@Composable
fun TaskCard(
    isDone: Boolean,
    clickCount: Int,
    onButtonClick: () -> Unit
) {

    Card(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth(),
        elevation = CardDefaults.cardElevation(8.dp)
    ) {

        Column(
            modifier = Modifier
                .padding(20.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {

            // Status indicator
            Text(
                text = if (isDone) "✔️" else "🔴",
                fontSize = 32.sp,

                modifier = Modifier.testTag("statusIndicator")
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Task title
            Text(
                text = "Learn mobile development",
                fontSize = 22.sp,
                textDecoration = if (isDone)
                    TextDecoration.LineThrough
                else
                    TextDecoration.None,
                color = if (isDone) Color.Gray else Color.Black,

                modifier = Modifier.testTag("taskTitle")
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Priority row
            Row(verticalAlignment = Alignment.CenterVertically) {

                Box(
                    modifier = if (!isDone) Modifier
                                            .size(14.dp)
                                            .background(Color.Red, shape = CircleShape)
                    else Modifier
                        .size(14.dp)
                        .background(Color.Gray, shape = CircleShape)
                )

                Spacer(modifier = Modifier.width(6.dp))

                Text("Priority: High")
            }

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = onButtonClick,
                modifier = Modifier.testTag("toggleButton"),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isDone) Color.Red else MaterialTheme.colorScheme.primary
                )) {
                Text(
                    text = if (isDone) "Cancel" else "Mark as done"
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Click counter
            Text(
                "Clicked times: $clickCount",
                modifier = Modifier.testTag("clickCounter")
            )
        }
    }
}
