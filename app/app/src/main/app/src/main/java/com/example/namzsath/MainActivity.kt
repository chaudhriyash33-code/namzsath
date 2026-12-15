package com.example.namzsath

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { NamazSathApp() }
    }
}

@Composable
fun NamazSathApp() {
    var selectedUser by remember { mutableStateOf("User 1") }
    val namazList = listOf("Fajr","Zuhr","Asr","Maghrib","Isha")
    val completed = remember { mutableStateMapOf<String, Boolean>() }

    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(modifier = Modifier.fillMaxSize().padding(20.dp)) {
            Text(text = "NamazSath", style = MaterialTheme.typography.headlineLarge)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "Namaz ka daily record")
            Spacer(modifier = Modifier.height(20.dp))
            Text(text = "Select User", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Button(onClick = { selectedUser = "User 1" }) { Text("User 1") }
                Button(onClick = { selectedUser = "User 2" }) { Text("User 2") }
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(text = "Selected: $selectedUser", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(20.dp))
            Text(text = "Today's Namaz", style = MaterialTheme.typography.titleLarge)
            Spacer(modifier = Modifier.height(10.dp))
            LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items(namazList) { namaz ->
                    val isCompleted = completed["$selectedUser-$namaz"] == true
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(text = namaz, style = MaterialTheme.typography.titleMedium)
                            Button(onClick = { completed["$selectedUser-$namaz"] = !isCompleted }) {
                                Text(if (isCompleted) "Completed ✓" else "Complete")
                            }
                        }
                    }
                }
            }
        }
    }
}
