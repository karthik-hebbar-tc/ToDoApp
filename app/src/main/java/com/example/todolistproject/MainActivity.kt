package com.example.todolistproject

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.todolistproject.ui.theme.ToDoListProjectTheme
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContent {
            ToDoListProjectTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ToDoApp(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun ToDoApp(modifier: Modifier = Modifier) {

    // Variables to store and manage data
    var newTaskText by remember { mutableStateOf("") }
    val taskList = remember { mutableStateListOf<String>() }
    val context = LocalContext.current

    // Variables for showing ad dialog and tracking which task to delete
    var isAdVisible by remember { mutableStateOf(false) }
    var selectedTaskForDelete by remember { mutableStateOf<String?>(null) }

    Column(modifier = modifier.padding(16.dp)) {
        Text(
            text = "My ToDo List",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row {
            TextField(
                value = newTaskText,
                onValueChange = { newTaskText = it },
                placeholder = { Text("Enter new task") },
                modifier = Modifier.weight(1f)
            )

            Spacer(modifier = Modifier.width(8.dp))

            Button(
                onClick = {
                    // Check if user typed something
                    if (newTaskText.isBlank()) {
                        Toast.makeText(
                            context,
                            "Please enter a task before adding!",
                            Toast.LENGTH_SHORT
                        ).show()
                    } else {
                        // Add task to list and clear input
                        taskList.add(newTaskText.trim())
                        newTaskText = ""
                        Toast.makeText(context, "Task added!", Toast.LENGTH_SHORT).show()
                    }
                }
            ) {
                Text("Add")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {
            items(taskList) { singleTask ->
                TaskItem(
                    task = singleTask,
                    onRemove = {
                        selectedTaskForDelete = singleTask
                        isAdVisible = true
                    }
                )
            }
        }
    }

    if (isAdVisible) {
        DummyAdDialog(
            onAdFinished = {
                if (selectedTaskForDelete != null) {
                    taskList.remove(selectedTaskForDelete!!)
                    Toast.makeText(context, "Task deleted after ad!", Toast.LENGTH_SHORT).show()
                }
                isAdVisible = false
                selectedTaskForDelete = null
            },
            onAdClosed = {
                if (selectedTaskForDelete != null) {
                    taskList.remove(selectedTaskForDelete!!)
                    Toast.makeText(context, "Task deleted after skipping ad!", Toast.LENGTH_SHORT)
                        .show()
                }
                isAdVisible = false
                selectedTaskForDelete = null
            }
        )
    }
}

@Composable
fun TaskItem(task: String, onRemove: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        )
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = task, fontSize = 18.sp)
            IconButton(onClick = onRemove) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Delete task"
                )
            }
        }
    }
}

@Composable
fun DummyAdDialog(
    onAdFinished: () -> Unit,
    onAdClosed: () -> Unit
) {
    var progressValue by remember { mutableStateOf(0f) }

    LaunchedEffect(Unit) {
        repeat(3) {
            delay(1000)
            progressValue += 0.33f
        }
        onAdFinished()
    }

    Dialog(onDismissRequest = { onAdClosed() }) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp)
                .background(Color.White)
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "Showing Ad...",
                    fontSize = 20.sp,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(20.dp))

                LinearProgressIndicator(
                    progress = { progressValue },
                    modifier = Modifier.fillMaxWidth(),
                    color = MaterialTheme.colorScheme.primary
                )

                Spacer(modifier = Modifier.height(20.dp))

                Button(onClick = { onAdClosed() }) {
                    Text("Skip Ad")
                }
            }
        }
    }
}
