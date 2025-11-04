package com.example.testwatsapp.presentation.settings

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.testwatsapp.R
import com.example.testwatsapp.ui.theme.Purple40
import com.example.testwatsapp.ui.theme.TestWatsAppTheme
import com.example.testwatsapp.ui.theme.TextGray

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StarredMessagesScreen(
    navController: NavController
){
    TestWatsAppTheme {
        Scaffold(
            topBar = {
                CenterAlignedTopAppBar(
                    title = { Text(text = "Starred Messages",
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onBackground,
                        fontSize = 17.sp) },
                    navigationIcon = {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.clickable{
                                navController.popBackStack()
                            }
                        ) {
                            Icon(painter = painterResource(R.drawable.ic_arrow_back_ios),
                                contentDescription = "",
                                tint = Purple40
                            )
                            Text(text = "Settings",
                                color = Purple40)
                        }
                    }
                )
            }
        ) { paddingValues ->
            Box(Modifier.fillMaxSize()
                .padding(paddingValues)
                .background(Color(0xffF2F2F2)),
                contentAlignment = Alignment.Center){
                Column(modifier = Modifier.padding(horizontal = 24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Image(
                        painter = painterResource(R.drawable.star_pic),
                        contentDescription = ""
                    )
                    Spacer(Modifier.height(25.dp))
                    Text(text = "No Starred Messages",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = TextGray)
                    Spacer(Modifier.height(10.dp))
                    Text(text = "Tap and hold on any message to star it, so you can easily find it later",
                        fontSize = 14.sp,
                        color = TextGray,
                        textAlign = TextAlign.Center)
                }
            }
        }
    }
}