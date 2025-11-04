package com.example.testwatsapp.presentation.settings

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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.testwatsapp.R
import com.example.testwatsapp.presentation.components.SettingsItem
import com.example.testwatsapp.ui.theme.Purple40
import com.example.testwatsapp.ui.theme.TestWatsAppTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AccountScreen(navController: NavController) {
    TestWatsAppTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(color = Color(0xffF2F2F2))
        ) {
            Column {
                Spacer(Modifier.height(35.dp))
                SettingsItem(
                    option = "Privacy",
                    showPic = false
                )
                SettingsItem(
                    option = "Security",
                    showPic = false
                )
                SettingsItem(
                    option = "Two-Step Verification",
                    showPic = false
                )
                SettingsItem(
                    option = "Change Number",
                    divider = false,
                    showPic = false
                )
                Spacer(Modifier.height(35.dp))
                SettingsItem(
                    option = "Request Account Info",
                    showPic = false
                )
                SettingsItem(
                    option = "Delete My Account",
                    divider = false,
                    showPic = false
                )
            }
        }

    }
}