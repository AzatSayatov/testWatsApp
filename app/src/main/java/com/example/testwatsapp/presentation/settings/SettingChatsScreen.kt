package com.example.testwatsapp.presentation.settings

import android.widget.Space
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.testwatsapp.R
import com.example.testwatsapp.presentation.components.SettingsItem
import com.example.testwatsapp.presentation.settings.components.IOSSwitch
import com.example.testwatsapp.presentation.settings.components.Item
import com.example.testwatsapp.ui.theme.Purple40
import com.example.testwatsapp.ui.theme.TestWatsAppTheme
import com.example.testwatsapp.ui.theme.TextGray

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingChatsScreen(navController: NavController) {
    var checked by remember { mutableStateOf(false) }
    TestWatsAppTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(color = Color(0xffF2F2F2))
        ) {
            Column {
                Spacer(Modifier.height(35.dp))
                Item(
                    text = "Change Wallpaper",
                    content = {
                        Icon(
                            painter = painterResource(R.drawable.ic_arrow_right),
                            contentDescription = "",
                            tint = TextGray,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                )
                Spacer(Modifier.height(35.dp))
                Item(
                    text = "Save to Camera Roll",
                    content = {
                        IOSSwitch(
                            checked = checked,
                            onCheckedChange = {
                                checked = it
                            }
                        )
                    }
                )
                Spacer(Modifier.height(6.dp))
                Text(
                    text = "Automatically save photos and videos " +
                            "you receive to your iPhone's Camera Roll",
                    modifier = Modifier.padding(horizontal = 16.dp),
                    fontSize = 12.sp,
                    color = TextGray
                )
                Spacer(Modifier.height(23.dp))
                Item(
                    text = "Chat Backup",
                    content = {
                        Icon(
                            painter = painterResource(R.drawable.ic_arrow_right),
                            contentDescription = "",
                            tint = TextGray,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                )
                Spacer(Modifier.height(35.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.White)
                ) {
                    Column(Modifier.padding(start = 16.dp)) {
                        Text(
                            text = "Archive All Chats",
                            color = Purple40,
                            fontSize = 16.sp,
                            modifier = Modifier.padding(bottom = 13.dp, top = 12.dp)
                        )
                        HorizontalDivider()
                        Text(
                            text = "Clear All Chats",
                            color = Color.Red,
                            fontSize = 16.sp,
                            modifier = Modifier.padding(bottom = 13.dp, top = 12.dp)
                        )
                        HorizontalDivider()
                        Text(
                            text = "Delete All Chats",
                            color = Color.Red,
                            fontSize = 16.sp,
                            modifier = Modifier.padding(bottom = 13.dp, top = 12.dp)
                        )
                    }
                }
            }
        }
    }
}