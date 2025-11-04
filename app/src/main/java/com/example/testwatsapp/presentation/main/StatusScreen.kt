package com.example.testwatsapp.presentation.main

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.testwatsapp.presentation.components.StatusViewer
import com.example.testwatsapp.ui.theme.TextGray

@Composable
fun StatusScreen(){
    Box(Modifier.fillMaxSize().
    background(Color(0xffF2F2F2))){
        Column(modifier = Modifier.fillMaxSize()) {
            Spacer(Modifier.height(35.dp))
            StatusViewer()
            Spacer(Modifier.height(35.dp))
            Box(modifier = Modifier.fillMaxWidth()
                .background(Color.White),
                contentAlignment = Alignment.Center){
                Text(text = "No recent updates to show right now",
                    modifier = Modifier.padding(vertical = 14.dp),
                    color = TextGray
                )
            }
        }
    }
}