package com.example.testwatsapp.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.testwatsapp.R
import com.example.testwatsapp.ui.theme.Purple40

@Composable
fun StatusViewer(){
    Box(modifier = Modifier.fillMaxWidth()
        .background(Color.White)){
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 10.dp, horizontal = 13.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(modifier = Modifier.clip(shape = CircleShape)) {
                    Image(
                        modifier = Modifier.size(58.dp),
                        painter = painterResource(R.drawable.bmw),
                        contentDescription = "",
                        contentScale = ContentScale.Crop
                    )
                }
                Spacer(Modifier.width(9.dp))
                Column {
                    Text(
                        text = "My Status",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.Black
                    )
                    Text(
                        text = "Add to my status",
                        fontSize = 14.sp,
                        color = Color(0xff8E8E93)
                    )
                }
            }

            Row (verticalAlignment = Alignment.CenterVertically){
                Box(modifier = Modifier
                    .size(36.dp)
                    .background(
                    color = Color(0xffEDEDFF),
                    shape = CircleShape
                )){
                    Icon(painter = painterResource(R.drawable.ic_camera_filled),
                        contentDescription = "",
                        tint = Purple40,
                        modifier = Modifier
                            .padding(10.dp))
                }
                Spacer(Modifier.width(16.dp))

                Box(modifier = Modifier
                    .size(36.dp)
                    .background(
                    color = Color(0xffEDEDFF),
                    shape = CircleShape
                )){
                    Icon(
                        modifier = Modifier.padding(10.dp),
                        painter = painterResource(R.drawable.ic_edit_pen),
                        contentDescription = "",
                        tint = Purple40
                    )
                }
            }
        }
    }
}