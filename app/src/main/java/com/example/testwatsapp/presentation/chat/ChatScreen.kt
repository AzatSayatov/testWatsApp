package com.example.testwatsapp.presentation.chat

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.testwatsapp.ui.theme.Purple40
import com.example.testwatsapp.ui.theme.Purple80

data class Message(
    val id: Int,
    val text: String,
    val isFromMe: Boolean
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatScreen(
    navController: NavController,
    chatName: String = "John Doe"
) {
    var messages by remember {
        mutableStateOf(
            listOf(
                Message(1, "Привет 👋", false),
                Message(2, "Как дела?", false),
                Message(3, "Все отлично, а у тебя?", true)
            )
        )
    }
    var inputText by remember { mutableStateOf(TextFieldValue("")) }

    Scaffold(
        // ⚙️ Важно: ограничиваем только верхние инсетсы
        contentWindowInsets = WindowInsets.systemBars.only(
            WindowInsetsSides.Top + WindowInsetsSides.Horizontal
        ),
        topBar = {
            TopAppBar(
                title = { Text(chatName) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        },
        bottomBar = {
            // ✅ Эта часть поднимается клавиатурой
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White)
                    .padding(horizontal = 8.dp, vertical = 6.dp)
                    .navigationBarsPadding()
                    .imePadding(), // именно здесь правильно применять
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextField(
                    value = inputText,
                    onValueChange = { inputText = it },
                    modifier = Modifier
                        .weight(1f)
                        .padding(end = 8.dp),
                    placeholder = { Text("Сообщение") },
                    shape = RoundedCornerShape(20.dp)
                )
                IconButton(onClick = {
                    if (inputText.text.isNotBlank()) {
                        messages = messages + Message(messages.size + 1, inputText.text, true)
                        inputText = TextFieldValue("")
                    }
                }) {
                    Icon(Icons.Default.Send, contentDescription = "Send", tint = Purple40)
                }
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFEFEFEF))
                .padding(innerPadding),
            reverseLayout = true
        ) {
            items(messages.reversed()) { msg ->
                ChatBubble(message = msg)
            }
        }
    }
}



@Composable
fun ChatBubble(message: Message) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 4.dp),
        horizontalArrangement = if (message.isFromMe) Arrangement.End else Arrangement.Start
    ) {
        Box(
            modifier = Modifier
                .background(
                    color = if (message.isFromMe) Purple40 else Color.White,
                    shape = RoundedCornerShape(16.dp)
                )
                .padding(10.dp)
        ) {
            Text(
                text = message.text,
                color = if (message.isFromMe) Color.White else Color.Black
            )
        }
    }
}
