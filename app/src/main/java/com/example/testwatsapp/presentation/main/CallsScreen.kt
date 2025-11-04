package com.example.testwatsapp.presentation.main

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import com.example.testwatsapp.R
import com.example.testwatsapp.presentation.components.RecentCallItem

@Composable
fun CallsScreen(){
    val itemsCount = 20
    Box(modifier = Modifier.fillMaxSize()
        .background(Color.White)){
        LazyColumn {
            items(itemsCount){
                RecentCallItem(
                    painter = painterResource( R.drawable.bmw),
                    name = "John Smith",
                    status = "incoming",
                    time = "10/01/12"
                )
            }
        }
    }
}