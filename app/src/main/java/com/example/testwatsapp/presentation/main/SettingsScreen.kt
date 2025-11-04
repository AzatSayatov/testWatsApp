package com.example.testwatsapp.presentation.main

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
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
import androidx.navigation.NavController
import com.example.testwatsapp.R
import com.example.testwatsapp.di.main.MainTab
import com.example.testwatsapp.di.main.MainViewModel
import com.example.testwatsapp.presentation.components.IOSStyleBottomSheetDemo
import com.example.testwatsapp.presentation.components.ProfileItem
import com.example.testwatsapp.presentation.components.SettingsItem
import com.example.testwatsapp.ui.theme.TextGray
import org.koin.androidx.compose.koinViewModel

@Composable
fun SettingsScreen(navController: NavController,
                   mainViewModel: MainViewModel = koinViewModel ()
){
    val scrollState  = rememberScrollState()
    var showSheet by remember { mutableStateOf(false) }
    Box(modifier = Modifier.fillMaxSize()
        .background(Color(0xffF2F2F2))){
        Column(horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.verticalScroll(scrollState)) {
            ProfileItem(
                onClick = {
                    mainViewModel.selectTab(MainTab.EDIT_ACCOUNT)
                }
            )
            Spacer(Modifier.height(35.dp))
            SettingsItem(
                option = "Starred messages",
                painter = painterResource(R.drawable.ic_star_mes),
                onClick = {
                    navController.navigate("starredMes")
                }
            )
            SettingsItem(
                option = "WhatsApp Web/Desktop",
                divider = false,
                painter = painterResource(R.drawable.ic_web_desktop)
            )
            Spacer(Modifier.height(35.dp))
            SettingsItem(
                option = "Account",
                painter = painterResource(R.drawable.ic_account),
                onClick = {
                   mainViewModel.selectTab(MainTab.ACCOUNT)
                }
            )
            SettingsItem(
                option = "Chats",
                painter = painterResource(R.drawable.ic_chats),
                onClick = {
                    mainViewModel.selectTab(MainTab.CHATS_SETTINGS)
                }
            )
            SettingsItem(
                option = "Notification",
                painter = painterResource(R.drawable.ic_notification),
                onClick = {
                    mainViewModel.selectTab(MainTab.NOTIFICATION)
                }
            )
            SettingsItem(
                option = "Data and Storage Usage",
                divider = false,
                painter = painterResource(R.drawable.ic_data_usage),
                onClick = {
                    mainViewModel.selectTab(MainTab.DATA_STORAGE)
                }
            )
            Spacer(Modifier.height(35.dp))
            SettingsItem(
                option = "Help",
                painter = painterResource(R.drawable.ic_help)
            )
            SettingsItem(
                option = "Tell a Friend",
                divider = false,
                painter = painterResource(R.drawable.ic_tel_friend),
                onClick = {
                    showSheet = true
                }
            )
            Spacer(Modifier.height(35.dp))
            Text(text = "WhatsApp from Facebook",
                fontSize = 12.sp,
                color = TextGray
            )

        }
    }
    if (showSheet){
        IOSStyleBottomSheetDemo(
            showSheet = showSheet
        ) {
            showSheet = false
        }
    }
}