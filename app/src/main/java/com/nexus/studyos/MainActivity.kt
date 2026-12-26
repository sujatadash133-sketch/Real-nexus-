package com.nexus.studyos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { NexusApp() }
    }
}

private val bg = Color(0xFF090D18)
private val panel = Color(0xFF151D2E)
private val cyan = Color(0xFF54E5E8)

@Composable
fun NexusApp() {
    var tab by remember { mutableStateOf("Home") }

    MaterialTheme(colorScheme = darkColorScheme(
        background = bg,
        surface = panel,
        primary = cyan
    )) {
        Scaffold(
            containerColor = bg,
            bottomBar = {
                NavigationBar(containerColor = panel) {
                    listOf("Home", "LERA", "Vault", "Focus").forEach {
                        NavigationBarItem(
                            selected = tab == it,
                            onClick = { tab = it },
                            icon = { Text(it.take(1)) },
                            label = { Text(it) }
                        )
                    }
                }
            }
        ) { padding ->
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(18.dp)
            ) {
                item {
                    Text(
                        "NEXUS / STUDY OS",
                        color = cyan,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.height(24.dp))
                    Text(
                        when (tab) {
                            "Home" -> "Your next level starts here."
                            "LERA" -> "Meet your learning guide."
                            "Vault" -> "Your Knowledge Vault."
                            else -> "Focus mode."
                        },
                        color = Color.White,
                        fontSize = 30.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.height(20.dp))
                }
                item {
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = panel
                        ),
                        shape = RoundedCornerShape(20.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(Modifier.padding(20.dp)) {
                            Text(
                                "CBSE CLASS 10",
                                color = cyan,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(Modifier.height(12.dp))
                            Text(
                                when (tab) {
                                    "Home" -> "Your study command centre"
                                    "LERA" -> "Ask questions. Learn step by step."
                                    "Vault" -> "Maths • Science • Social Science"
                                    else -> "One task. Full concentration."
                                },
                                color = Color.White,
                                fontSize = 19.sp
                            )
                            Spacer(Modifier.height(8.dp))
                            Text(
                                "Your learning journey starts here.",
                                color = Color.LightGray
                            )
                        }
                    }
                }
            }
        }
    }
}
