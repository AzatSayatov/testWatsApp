package com.example.testwatsapp.presentation.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.testwatsapp.R
import com.example.testwatsapp.presentation.settings.components.IOSSwitch
import com.example.testwatsapp.presentation.settings.components.Item
import com.example.testwatsapp.ui.theme.Purple40
import com.example.testwatsapp.ui.theme.TestWatsAppTheme
import com.example.testwatsapp.ui.theme.TextGray

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotificationsScreen(
    navController: NavController
) {
    var mesNotification by remember { mutableStateOf(true) }
    var groupNotification by remember { mutableStateOf(true) }
    var preview by remember { mutableStateOf(true) }
    val scrollState = rememberScrollState()
    TestWatsAppTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(color = Color(0xffF2F2F2))
        ) {
            Column(modifier = Modifier.verticalScroll(scrollState)) {
                Spacer(Modifier.height(15.dp))
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "WARNING: Push Notifications are disabled. To enable visit:",
                        color = TextGray,
                        fontSize = 14.sp,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(horizontal = 39.dp)
                    )
                    Text(
                        text = "iPhone Settings > Notifications > WhatsApp",
                        color = TextGray,
                        fontSize = 14.sp,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(horizontal = 39.dp)
                    )
                    Spacer(Modifier.height(14.dp))
                    HorizontalDivider(Modifier.padding(horizontal = 16.dp))
                }
                Spacer(Modifier.height(29.dp))
                Column(Modifier.fillMaxWidth()) {
                    Text(
                        text = "MESSAGE NOTIFICATIONS",
                        color = TextGray,
                        fontSize = 12.sp,
                        modifier = Modifier.padding(start = 16.dp, bottom = 6.dp)
                    )
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color.White)
                    ) {
                        Item(
                            text = "Show Notifications",
                            content = {
                                IOSSwitch(
                                    checked = mesNotification,
                                    onCheckedChange = {
                                        mesNotification = it
                                    }
                                )
                            })
                        HorizontalDivider(Modifier.padding(start = 16.dp))
                        Item(
                            text = "Sound",
                            content = {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        text = "Note",
                                        fontSize = 16.sp,
                                        color = TextGray
                                    )
                                    Icon(
                                        painter = painterResource(R.drawable.ic_arrow_right),
                                        contentDescription = "",
                                        tint = TextGray
                                    )
                                }
                            })
                    }
                }
                Spacer(Modifier.height(29.dp))
                Column(Modifier.fillMaxWidth()) {
                    Text(
                        text = "GROUP NOTIFICATIONS",
                        color = TextGray,
                        fontSize = 12.sp,
                        modifier = Modifier.padding(start = 16.dp, bottom = 6.dp)
                    )
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color.White)
                    ) {
                        Item(
                            text = "Show Notifications",
                            content = {
                                IOSSwitch(
                                    checked = groupNotification,
                                    onCheckedChange = {
                                        groupNotification = it
                                    }
                                )
                            })
                        HorizontalDivider(Modifier.padding(start = 16.dp))
                        Item(
                            text = "Sound",
                            content = {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        text = "Note",
                                        fontSize = 16.sp,
                                        color = TextGray
                                    )
                                    Icon(
                                        painter = painterResource(R.drawable.ic_arrow_right),
                                        contentDescription = "",
                                        tint = TextGray
                                    )
                                }
                            })
                    }
                }
                Spacer(Modifier.height(35.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.White)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 16.dp, top = 10.dp, bottom = 10.dp, end = 16.dp)
                    ) {
                        Column {
                            Text(
                                text = "In-App Notifications",
                                fontSize = 22.sp
                            )
                            Text(
                                text = "Banners, Sound, Vibrate",
                                fontSize = 11.sp
                            )
                        }
                        Icon(
                            painter = painterResource(R.drawable.ic_arrow_right),
                            contentDescription = "",
                            tint = TextGray
                        )
                    }
                }
                Spacer(Modifier.height(29.dp))
                Item(
                    text = "Show Preview",
                    content = {
                        IOSSwitch(
                            checked = preview,
                            onCheckedChange = {
                                preview = it
                            }
                        )
                    })
                Text(
                    text = "Preview message text inside new message notifications",
                    color = TextGray,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(start = 16.dp, top = 7.dp)
                )
                Spacer(Modifier.height(22.dp))

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.White)
                ) {
                    Text(
                        text = "Reset Notification Settings",
                        color = Color.Red,
                        fontSize = 22.sp,
                        modifier = Modifier.padding(start = 16.dp, top = 12.dp, bottom = 12.dp)
                    )
                }
            }
        }

    }
}