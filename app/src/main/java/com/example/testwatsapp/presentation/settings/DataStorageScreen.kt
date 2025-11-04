package com.example.testwatsapp.presentation.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.testwatsapp.R
import com.example.testwatsapp.presentation.settings.components.IOSSwitch
import com.example.testwatsapp.presentation.settings.components.Item
import com.example.testwatsapp.ui.theme.TestWatsAppTheme
import com.example.testwatsapp.ui.theme.TextGray

@Composable
fun DataStorageScreen() {
    var lowDataUsage by remember { mutableStateOf(false) }
    TestWatsAppTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(color = Color(0xffF2F2F2))
        ) {
            Column(Modifier.fillMaxWidth()) {
                Spacer(Modifier.height(29.dp))
                Text(
                    text = "MEDIA AUTO-DOWNLOAD",
                    color = TextGray,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(start = 16.dp, bottom = 6.dp)
                )
                Column(
                    Modifier
                        .fillMaxWidth()
                        .background(Color.White)
                        .padding()
                ) {
                    Item(
                        text = "Photos",
                        content = {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text(
                                    text = "Wi-Fi and Cellular",
                                    fontSize = 16.sp,
                                    color = TextGray
                                )
                                Icon(
                                    painter = painterResource(R.drawable.ic_arrow_right),
                                    contentDescription = "",
                                    tint = TextGray
                                )
                            }
                        }
                    )
                    HorizontalDivider(Modifier.padding(start = 16.dp))
                    Item(
                        text = "Audio",
                        content = {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text(
                                    text = "Wi-Fi",
                                    fontSize = 16.sp,
                                    color = TextGray
                                )
                                Icon(
                                    painter = painterResource(R.drawable.ic_arrow_right),
                                    contentDescription = "",
                                    tint = TextGray
                                )
                            }
                        }
                    )
                    HorizontalDivider(Modifier.padding(start = 16.dp))
                    Item(
                        text = "Videos",
                        content = {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text(
                                    text = "Wi-Fi",
                                    fontSize = 16.sp,
                                    color = TextGray
                                )
                                Icon(
                                    painter = painterResource(R.drawable.ic_arrow_right),
                                    contentDescription = "",
                                    tint = TextGray
                                )
                            }
                        }
                    )
                    HorizontalDivider(Modifier.padding(start = 16.dp))
                    Item(
                        text = "Documents",
                        content = {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text(
                                    text = "Wi-Fi",
                                    fontSize = 16.sp,
                                    color = TextGray
                                )
                                Icon(
                                    painter = painterResource(R.drawable.ic_arrow_right),
                                    contentDescription = "",
                                    tint = TextGray
                                )
                            }
                        }
                    )
                    HorizontalDivider(Modifier.padding(start = 16.dp))
                    Box(modifier = Modifier.fillMaxWidth()) {
                        Text(
                            text = "Reset Auto-Download Settings",
                            color = TextGray,
                            fontSize = 16.sp,
                            modifier = Modifier.padding(start = 16.dp, top = 12.dp, bottom = 13.dp)
                        )
                    }
                }
                Text(
                    text = "Voice Messages are always automatically downloaded for" +
                            " the best communication experience.",
                    color = TextGray,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(start = 16.dp, top = 7.dp, end = 16.dp)
                )
                Spacer(Modifier.height(25.dp))
                Text(
                    text = "CALL SETTINGS",
                    color = TextGray,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(start = 16.dp)
                )
                Item(
                    text = "Low Data Usage",
                    content = {
                        IOSSwitch(
                            checked = lowDataUsage,
                            onCheckedChange = {
                                lowDataUsage = it
                            }
                        )
                    }
                )
                Text(
                    text = "Lower the amount of data used during a WhatsAoo call" +
                            " on cellular",
                    color = TextGray,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(start = 16.dp, top = 7.dp, end = 16.dp)
                )
                Spacer(Modifier.height(25.dp))
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.White)
                ) {
                    Item(
                        text = "Network Usage",
                        content = {
                            Icon(
                                painter = painterResource(R.drawable.ic_arrow_right),
                                contentDescription = "",
                                tint = TextGray
                            )
                        }
                    )
                    HorizontalDivider(Modifier.padding(start = 16.dp))
                    Item(
                        text = "Storage Usage",
                        content = {
                            Icon(
                                painter = painterResource(R.drawable.ic_arrow_right),
                                contentDescription = "",
                                tint = TextGray
                            )
                        }
                    )
                }
            }
        }
    }
}