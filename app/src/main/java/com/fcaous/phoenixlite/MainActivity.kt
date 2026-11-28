package com.fcaous.phoenixlite

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Bg = Color(0xFF313338)
private val Panel = Color(0xFF2B2D31)
private val Dark = Color(0xFF1E1F22)
private val Accent = Color(0xFF5865F2)
private val Muted = Color(0xFF949BA4)

data class ChatMessage(val name: String, val message: String)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { PhoenixApp() }
    }
}

@Composable
fun PhoenixApp() {
    var draft by remember { mutableStateOf("") }
    var selected by remember { mutableIntStateOf(0) }

    val messages = remember {
        mutableStateListOf(
            ChatMessage("Phoenix", "Welcome to Phoenix Lite!"),
            ChatMessage("Alex", "Hey everyone 👋"),
            ChatMessage("Sam", "The new client looks clean."),
            ChatMessage("Phoenix", "Fast, simple and familiar.")
        )
    }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Accent,
            background = Bg,
            surface = Panel
        )
    ) {
        Scaffold(
            containerColor = Bg,
            topBar = {
                Column {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Panel)
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("☰", color = Color.White, fontSize = 23.sp)
                        Spacer(Modifier.width(14.dp))
                        Column(Modifier.weight(1f)) {
                            Text(
                                "Phoenix Community",
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 17.sp
                            )
                            Text("general", color = Muted, fontSize = 12.sp)
                        }
                        Icon(Icons.Default.Search, null, tint = Color.White)
                    }

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Dark)
                            .padding(10.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        listOf("🏠", "🎮", "💻", "🎨", "+").forEachIndexed { index, icon ->
                            Surface(
                                color = if (index == 0) Accent else Panel,
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier.size(43.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(icon, fontSize = 21.sp)
                                }
                            }
                        }
                    }
                }
            },
            bottomBar = {
                NavigationBar(containerColor = Dark) {
                    val tabs = listOf(
                        Icons.Default.Chat to "Chats",
                        Icons.Default.People to "Friends",
                        Icons.Default.Notifications to "Activity",
                        Icons.Default.Settings to "Settings"
                    )

                    tabs.forEachIndexed { index, tab ->
                        NavigationBarItem(
                            selected = selected == index,
                            onClick = { selected = index },
                            icon = { Icon(tab.first, contentDescription = tab.second) },
                            label = { Text(tab.second) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = Color.White,
                                selectedTextColor = Color.White,
                                indicatorColor = Accent,
                                unselectedIconColor = Muted,
                                unselectedTextColor = Muted
                            )
                        )
                    }
                }
            }
        ) { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
            ) {
                Row(
                    Modifier
                        .fillMaxWidth()
                        .background(Bg)
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("#", color = Muted, fontSize = 25.sp)
                    Spacer(Modifier.width(10.dp))
                    Text(
                        "general",
                        color = Color.White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                HorizontalDivider(color = Dark)

                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp),
                    verticalArrangement = Arrangement.spacedBy(17.dp),
                    contentPadding = PaddingValues(vertical = 18.dp)
                ) {
                    items(messages.size) { index ->
                        val item = messages[index]
                        Row(verticalAlignment = Alignment.Top) {
                            Surface(
                                modifier = Modifier.size(39.dp),
                                shape = CircleShape,
                                color = Accent
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        item.name.take(1),
                                        color = Color.White,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }

                            Spacer(Modifier.width(11.dp))

                            Column {
                                Text(
                                    item.name,
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(Modifier.height(3.dp))
                                Text(
                                    item.message,
                                    color = Color(0xFFDBDEE1),
                                    fontSize = 14.sp
                                )
                            }
                        }
                    }
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Bg)
                        .padding(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        color = Panel,
                        shape = RoundedCornerShape(25.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        TextField(
                            value = draft,
                            onValueChange = { draft = it },
                            placeholder = {
                                Text("Message #general", color = Muted)
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = TextFieldDefaults.colors(
                                focusedContainerColor = Panel,
                                unfocusedContainerColor = Panel,
                                focusedTextColor = Color.White,
                                unfocusedTextColor = Color.White,
                                focusedIndicatorColor = Color.Transparent,
                                unfocusedIndicatorColor = Color.Transparent
                            ),
                            maxLines = 4
                        )
                    }

                    Spacer(Modifier.width(8.dp))

                    IconButton(onClick = {
                        if (draft.isNotBlank()) {
                            messages.add(ChatMessage("You", draft.trim()))
                            draft = ""
                        }
                    }) {
                        Icon(
                            Icons.Default.Send,
                            contentDescription = "Send",
                            tint = Accent
                        )
                    }
                }
            }
        }
    }
}
