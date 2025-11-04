package com.example.testwatsapp.presentation.main

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavController
import com.example.testwatsapp.R
import com.example.testwatsapp.presentation.components.ChatItem

@Composable
fun ChatsScreen(
    navController: NavController
){
    Box(modifier = Modifier.fillMaxSize()
        .background(Color.White)){
        LazyColumn {
            items(20){
                ChatItem(
                    painter = painterResource(R.drawable.bmw),
                    name = "John Smith",
                    lastMessage = "Aman oylerine baryaka gordum ol oran arassady we sen mana komek edip bilmezmin",
                    time = "10/01/12",
                    status = "send",
                    onClick = {
                        navController.navigate("chat")
                    }
                )
            }
        }
    }
}