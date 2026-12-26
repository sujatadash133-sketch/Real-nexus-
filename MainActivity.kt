package com.nexus.studyos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF090D18)
private val Panel = Color(0xFF151D2E)
private val Cyan = Color(0xFF54E5E8)
private val Muted = Color(0xFF9AA8BD)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { NexusApp() }
    }
}

@Composable
fun NexusApp() {
    var tab by remember { mutableStateOf("Home") }
    var question by remember { mutableStateOf("") }
    var answer by remember { mutableStateOf("I'm LERA, your learning guide. Ask me a question and I'll help you break it down.") }
    MaterialTheme(colorScheme = darkColorScheme(
        background = Ink, surface = Panel, primary = Cyan,
        onBackground = Color.White, onSurface = Color.White
    )) {
        Scaffold(containerColor = Ink, bottomBar = {
            NavigationBar(containerColor = Panel) {
                listOf("Home", "LERA", "Vault", "Focus").forEach {
                    NavigationBarItem(selected = tab == it, onClick = { tab = it },
                        icon = { Text(when(it) { "Home" -> "⌂"; "LERA" -> "✦"; "Vault" -> "▤"; else -> "◷" }, fontSize = 19.sp) },
                        label = { Text(it) })
                }
            }
        }) { pad ->
            LazyColumn(Modifier.fillMaxSize().padding(pad).padding(horizontal = 18.dp)) {
                item { Spacer(Modifier.height(24.dp)); Text("NEXUS  /  STUDY OS", color = Cyan, fontSize = 12.sp, fontWeight = FontWeight.Bold) }
                when(tab) {
                    "Home" -> {
                        item { Spacer(Modifier.height(10.dp)); Text("Your next level\nstarts here.", fontSize = 32.sp, fontWeight = FontWeight.ExtraBold, lineHeight = 36.sp) }
                        item { Spacer(Modifier.height(18.dp)); CardBlock("CLASS 10 • CBSE", "Your study command centre", "Track learning, practise smart and build consistency.") }
                        item { Spacer(Modifier.height(14.dp)); Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            StatCard("0", "XP")
                            StatCard("0", "STREAK")
                            StatCard("—", "READINESS")
                        } }
                        item { Spacer(Modifier.height(22.dp)); Text("YOUR LEARNING ZONES", color = Muted, fontSize = 12.sp, fontWeight = FontWeight.Bold) }
                        item { Spacer(Modifier.height(10.dp)); CardBlock("Mathematics", "Formula lab + practice", "Algebra • Geometry • Trigonometry") }
                        item { Spacer(Modifier.height(10.dp)); CardBlock("Science", "Understand the concepts", "Physics • Chemistry • Biology") }
                        item { Spacer(Modifier.height(10.dp)); CardBlock("Social Science", "Dates, maps and ideas", "History • Geography • Civics • Economics") }
                    }
                    "LERA" -> {
                        item { Spacer(Modifier.height(18.dp)); Text("Meet LERA", fontSize = 30.sp, fontWeight = FontWeight.Bold) }
                        item { Text("Your AI learning companion", color = Muted) }
                        item { Spacer(Modifier.height(18.dp)); CardBlock("LERA • STUDY GUIDE", answer, "This starter build uses a local demo response. Online AI will be connected securely in a later step.") }
                        item { Spacer(Modifier.height(12.dp)); OutlinedTextField(value = question, onValueChange = { question = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Ask a study question") })
                            Button(onClick = { answer = if (question.isBlank()) "Type a question first." else "Let's break this down: ${question.trim()}. First, identify what the question is asking. Then connect it to the chapter concept and practise one example. (Demo response — online AI is not connected yet.)"; question = "" },
                                modifier = Modifier.padding(top = 10.dp).fillMaxWidth()) { Text("Ask LERA  →") } }
                    }
                    "Vault" -> {
                        item { Spacer(Modifier.height(18.dp)); Text("Knowledge Vault", fontSize = 30.sp, fontWeight = FontWeight.Bold) }
                        item { Text("Offline-ready study sections", color = Muted) }
                        listOf("Maths formulas & identities", "Science laws, reactions & definitions", "Biology diagrams & processes", "SST timelines, terms & map work", "Bookmarks and revision lists").forEach { item { Spacer(Modifier.height(10.dp)); CardBlock(it, "Vault section", "Content library foundation — verified chapter-wise notes will be added next.") } }
                    }
                    else -> {
                        item { Spacer(Modifier.height(18.dp)); Text("Focus mode", fontSize = 30.sp, fontWeight = FontWeight.Bold) }
                        item { Text("A calm space for one task at a time.", color = Muted) }
                        item { Spacer(Modifier.height(18.dp)); var seconds by remember { mutableIntStateOf(25 * 60) }; var running by remember { mutableStateOf(false) }
                            CardBlock("FOCUS SPRINT", "%02d:%02d".format(seconds / 60, seconds % 60), "Starter timer display. Full background timer and notifications will be added next.") 
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Button(onClick = { running = !running }) { Text(if (running) "Pause" else "Start") }
                                OutlinedButton(onClick = { seconds = 25 * 60; running = false }) { Text("Reset") }
                            }
                        }
                    }
                }
                item { Spacer(Modifier.height(24.dp)); Text("NEXUS • BUILD 01", color = Muted, fontSize = 11.sp); Spacer(Modifier.height(16.dp)) }
            }
        }
    }
}

@Composable
fun CardBlock(title: String, subtitle: String, detail: String) {
    Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(20.dp), modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(18.dp)) {
            Text(title, color = Cyan, fontSize = 11.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(7.dp))
            Text(subtitle, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.height(5.dp))
            Text(detail, color = Muted, fontSize = 13.sp, lineHeight = 18.sp)
        }
    }
}
@Composable
fun RowScope.StatCard(value: String, label: String) {
    Card(Modifier.weight(1f), colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(16.dp)) {
        Column(Modifier.padding(14.dp)) {
            Text(value, color = Cyan, fontSize = 23.sp, fontWeight = FontWeight.Bold)
            Text(label, color = Muted, fontSize = 10.sp)
        }
    }
}
