package com.example.moodtracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import android.widget.Toast
import androidx.compose.foundation.border
import com.example.todolistproject.ui.theme.ToDoListProjectTheme
//android:name="com.example.moodtracker.MoodTracker"

class MoodTracker : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ToDoListProjectTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MoodTrackerApp()
                }
            }
        }
    }
}

@Composable
fun MoodTrackerApp() {
    val context = LocalContext.current

    // Possible moods with emoji and description
    val moods = listOf(
        "😀" to "Happy",
        "😐" to "Neutral",
        "😞" to "Sad",
        "😡" to "Angry",
        "😴" to "Tired"
    )

    var selectedMood by remember { mutableStateOf<Pair<String, String>?>(null) }
    var note by remember { mutableStateOf("") }
    val moodLog = remember { mutableStateListOf<MoodEntry>() }

    Column(modifier = Modifier.padding(16.dp)) {
        Spacer(modifier = Modifier.height(50.dp))
        Text(
            text = "Select your mood:",
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround) {
            moods.forEach { mood ->
                Text(
                    text = mood.first,
                    fontSize = 40.sp,
                    modifier = Modifier
                        .clickable {
                            selectedMood = mood
                        }
                        .padding(8.dp)
                        .then(
                            if (selectedMood == mood) Modifier.border(
                                width = 2.dp,
                                color = MaterialTheme.colorScheme.primary,
                                shape = MaterialTheme.shapes.medium
                            ) else Modifier
                        )
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = note,
            onValueChange = { note = it },
            label = { Text("Add a note (optional)") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                if (selectedMood != null) {
                    moodLog.add(MoodEntry(selectedMood!!, note))
                    Toast.makeText(context, "Mood added!", Toast.LENGTH_SHORT).show()
                    // reset inputs
                    selectedMood = null
                    note = ""
                } else {
                    Toast.makeText(context, "Please select a mood", Toast.LENGTH_SHORT).show()
                }
            },
            modifier = Modifier.align(Alignment.End)
        ) {
            Text("Add Mood")
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Mood Log:",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )

        if (moodLog.isEmpty()) {
            Text("No moods logged yet.")
        } else {
            LazyColumn {
                items(moodLog) { entry ->
                    MoodLogItem(entry)
                }
            }
        }
    }
}

data class MoodEntry(val mood: Pair<String, String>, val note: String)

@Composable
fun MoodLogItem(entry: MoodEntry) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(12.dp)
        ) {
            Text(text = entry.mood.first, fontSize = 30.sp)
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(text = entry.mood.second, fontWeight = FontWeight.Bold)
                if (entry.note.isNotBlank()) {
                    Text(text = entry.note)
                }
            }
        }
    }
}
