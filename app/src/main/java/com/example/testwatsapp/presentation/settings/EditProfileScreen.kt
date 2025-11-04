package com.example.testwatsapp.presentation.settings

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.testwatsapp.R
import com.example.testwatsapp.presentation.settings.components.Item
import com.example.testwatsapp.ui.theme.Purple40
import com.example.testwatsapp.ui.theme.TestWatsAppTheme
import com.example.testwatsapp.ui.theme.TextGray

@Composable
fun EditProfileScreen() {
    val scrollState = rememberScrollState()
    TestWatsAppTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(color = Color(0xffF2F2F2))
        ) {
            Column(modifier = Modifier.verticalScroll(scrollState)) {
                Box(modifier = Modifier.fillMaxWidth()
                    .background(Color.White)){
                    Column(modifier = Modifier.padding(start = 16.dp)) {
                        Spacer(Modifier.height(55.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(modifier = Modifier.clip(shape = CircleShape)
                                .size(60.dp)){
                                Image(
                                    painter = painterResource(R.drawable.bmw),
                                    contentDescription = "",
                                    contentScale = ContentScale.Crop
                                )
                            }
                            Text(text = "Enter your name and an optional " +
                                    "profile picture",
                                fontSize = 12.sp, color = TextGray,
                                modifier = Modifier.padding(start = 20.dp, end = 39.dp)
                            )
                        }
                        Text(text = "Edit",
                            color = Purple40,
                            fontSize = 14.sp,
                            modifier = Modifier.padding(start = 17.5.dp, top = 5.dp)
                        )
                        HorizontalDivider(Modifier.padding(top = 13.5.dp))
                        Text(text = "Sabohiddin",
                            fontSize = 16.sp,
                            modifier = Modifier.padding(vertical = 8.5.dp))
                        HorizontalDivider(Modifier.padding(bottom = 15.5.dp))
                    }
                }
                Text(text = "PHONE NUMBER",
                    modifier = Modifier.padding(start = 16.dp, top = 30.dp),
                    color = TextGray,
                    fontSize = 12.sp)
                Item(
                    text = "+998 90 943 32 00"
                ) { }
                Text(text = "About",
                    modifier = Modifier.padding(start = 16.dp, top = 30.dp),
                    color = TextGray,
                    fontSize = 12.sp)
                Item(
                    text = "Digital goodies designer - Pixsellz"
                ) { }
            }
        }
    }
}