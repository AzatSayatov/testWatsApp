package com.example.testwatsapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.testwatsapp.presentation.chat.ChatScreen
import com.example.testwatsapp.presentation.main.ChatsScreen
import com.example.testwatsapp.presentation.main.MainScreen
import com.example.testwatsapp.presentation.main.SettingsScreen
import com.example.testwatsapp.presentation.settings.AccountScreen
import com.example.testwatsapp.presentation.settings.NotificationsScreen
import com.example.testwatsapp.presentation.settings.SettingChatsScreen
import com.example.testwatsapp.presentation.settings.StarredMessagesScreen
import com.example.testwatsapp.ui.theme.TestWatsAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()
            NavHost(navController, startDestination = "main") {
                composable("starredMes") { StarredMessagesScreen(navController) }
                composable("main") { MainScreen(navController) }
                composable("account") { AccountScreen(navController) }
                composable("setChat") { SettingChatsScreen(navController) }
                composable("notification") { NotificationsScreen(navController) }
                composable("chat") { ChatScreen(navController) }
            }
        }
    }
}