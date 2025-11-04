package com.example.testwatsapp.presentation.main

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.provider.MediaStore
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.navigation.NavController
import com.example.testwatsapp.R
import com.example.testwatsapp.di.main.MainTab
import com.example.testwatsapp.di.main.MainViewModel
import com.example.testwatsapp.presentation.settings.AccountScreen
import com.example.testwatsapp.presentation.settings.DataStorageScreen
import com.example.testwatsapp.presentation.settings.EditProfileScreen
import com.example.testwatsapp.presentation.settings.NotificationsScreen
import com.example.testwatsapp.presentation.settings.SettingChatsScreen
import com.example.testwatsapp.ui.theme.Purple40
import com.example.testwatsapp.ui.theme.Purple80
import com.example.testwatsapp.ui.theme.PurpleGrey80
import com.example.testwatsapp.ui.theme.TestWatsAppTheme
import com.example.testwatsapp.ui.theme.UnsGray
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    navController: NavController,
    viewModel: MainViewModel = koinViewModel()
) {
    val context = LocalContext.current
    val uiState by viewModel.uiState.collectAsState()
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val interactionSourceEd = remember { MutableInteractionSource() }
    val isPressedEd by interactionSourceEd.collectIsPressedAsState()
    var selectedIndex by remember { mutableStateOf(0) }
    val selectedTab = uiState.selectedTab
    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            println("📸 Фото сделано!")
        }
    }
    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
            cameraLauncher.launch(intent)
        } else {
            println("❌ Пользователь не дал разрешение на камеру")
        }
    }

    val items = listOf(
        BottomNavItem("Status", R.drawable.ic_status, MainTab.STATUS),
        BottomNavItem("Calls", R.drawable.ic_phone, MainTab.CALLS),
        BottomNavItem("Camera", R.drawable.ic_camera, MainTab.CAMERA),
        BottomNavItem("Chats", R.drawable.ic_chat, MainTab.CHATS),
        BottomNavItem("Settings", R.drawable.ic_settings, MainTab.SETTINGS)
    )
    var title = when (selectedTab) {
        MainTab.STATUS -> items[0].label
        MainTab.CALLS -> items[1].label
        MainTab.CAMERA -> items[2].label
        MainTab.CHATS -> items[3].label
        MainTab.SETTINGS -> items[4].label
        MainTab.ACCOUNT -> "Account"
        MainTab.CHATS_SETTINGS -> "Chats"
        MainTab.NOTIFICATION -> "Notifications"
        MainTab.DATA_STORAGE -> "Data and Storage Usage"
        MainTab.EDIT_ACCOUNT -> "Edit Profile"
        else -> {
            "Title"
        }
    }
    var editText = when (selectedTab) {
        MainTab.STATUS -> "Privacy"
        MainTab.CALLS -> "Edit"
        MainTab.CAMERA -> "Edit"
        MainTab.CHATS -> "Edit"
        MainTab.SETTINGS -> ""
        else -> {
            "Edit"
        }
    }
    TestWatsAppTheme {
        Scaffold(
            topBar = {
                CenterAlignedTopAppBar(
                    modifier = Modifier.background(color = Purple80),
                    navigationIcon = {
                        when (selectedTab) {
                            MainTab.STATUS,MainTab.CALLS,
                            MainTab.CAMERA, MainTab.CHATS,MainTab.SETTINGS, -> {
                                Text(
                                    modifier = Modifier
                                        .padding(start = 16.dp)
                                        .clickable(
                                            interactionSource = interactionSource,
                                            indication = null
                                        ) {

                                        },
                                    text = editText,
                                    fontSize = 17.sp,
                                    color = if (isPressed) Purple80 else Purple40
                                )
                            }
                            MainTab.ACCOUNT,MainTab.CHATS_SETTINGS,
                            MainTab.NOTIFICATION ,MainTab.DATA_STORAGE,
                            MainTab.EDIT_ACCOUNT-> {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.clickable{
                                        viewModel.selectTab(MainTab.SETTINGS)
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
                        }
                    },
                    title = {
                        when (selectedTab) {
                            MainTab.STATUS -> {
                                Text(
                                    text = title,
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.onBackground,
                                    fontSize = 17.sp
                                )
                            }

                            MainTab.CALLS -> {
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(8.dp))
                                        .border(
                                            width = 1.dp,
                                            color = Purple40,
                                            shape = RoundedCornerShape(8.dp)
                                        )
                                ) {
                                    Row {
                                        Box(modifier = Modifier.background(if (selectedIndex == 0) Purple40 else Color.White)
                                            .clickable {
                                                selectedIndex = 0
                                            }) {
                                            Text(
                                                text = "All",
                                                color = if (selectedIndex == 0) Color.White else Purple40,
                                                fontSize = 13.sp,
                                                modifier = Modifier
                                                    .padding(
                                                        horizontal = 30.dp,
                                                    ))
                                        }
                                        Box(modifier = Modifier.background(if (selectedIndex == 1) Purple40 else Color.White)
                                            .clickable {
                                                selectedIndex = 1
                                            }) {
                                            Text(
                                                text = "Missed",
                                                color = if (selectedIndex == 1) Color.White else Purple40,
                                                fontSize = 13.sp,
                                                modifier = Modifier
                                                    .padding(
                                                        horizontal = 16.dp,
                                                    ))
                                        }
                                    }
                                }
                            }

                            MainTab.CAMERA -> {
                                Text(
                                    text = title,
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.onBackground,
                                    fontSize = 17.sp
                                )
                            }

                            MainTab.CHATS -> {
                                Text(
                                    text = title,
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.onBackground,
                                    fontSize = 17.sp
                                )
                            }

                            MainTab.SETTINGS -> {
                                Text(
                                    text = title,
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.onBackground,
                                    fontSize = 17.sp
                                )
                            }
                            MainTab.ACCOUNT,MainTab.CHATS_SETTINGS,
                            MainTab.NOTIFICATION, MainTab.DATA_STORAGE,
                            MainTab.EDIT_ACCOUNT-> {
                                Text(
                                    text = title,
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.onBackground,
                                    fontSize = 17.sp
                                )
                            }
                        }
                    },
                    actions = {
                        when (selectedTab) {
                            MainTab.STATUS -> {
                            }

                            MainTab.CALLS -> {
                                Icon(
                                    modifier = Modifier
                                        .padding(end = 16.dp)
                                        .size(24.dp)
                                        .clickable(
                                            interactionSource = interactionSourceEd,
                                            indication = null
                                        ) {

                                        },
                                    painter = painterResource(R.drawable.ic_add_call),
                                    contentDescription = "",
                                    tint = if (isPressedEd) Purple80 else Purple40
                                )
                            }

                            MainTab.CAMERA -> {
                                Icon(
                                    modifier = Modifier
                                        .padding(end = 16.dp)
                                        .size(24.dp)
                                        .clickable(
                                            interactionSource = interactionSourceEd,
                                            indication = null
                                        ) {

                                        },
                                    painter = painterResource(R.drawable.ic_edit),
                                    contentDescription = "",
                                    tint = if (isPressedEd) Purple80 else Purple40
                                )
                            }

                            MainTab.CHATS -> {
                                Icon(
                                    modifier = Modifier
                                        .padding(end = 16.dp)
                                        .size(24.dp)
                                        .clickable(
                                            interactionSource = interactionSourceEd,
                                            indication = null
                                        ) {

                                        },
                                    painter = painterResource(R.drawable.ic_edit),
                                    contentDescription = "",
                                    tint = if (isPressedEd) Purple80 else Purple40
                                )
                            }

                            MainTab.SETTINGS,MainTab.ACCOUNT,MainTab.CHATS_SETTINGS,
                            MainTab.NOTIFICATION, MainTab.DATA_STORAGE,
                            MainTab.EDIT_ACCOUNT-> {
                            }
                        }
                    }
                )
            },
            bottomBar = {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 6.dp, bottom = 50.dp),
                    horizontalArrangement = Arrangement.SpaceAround,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    items.forEachIndexed { index, item ->
                        val isSelected = when (selectedTab) {
                            MainTab.SETTINGS,
                            MainTab.ACCOUNT,
                            MainTab.CHATS_SETTINGS,
                            MainTab.NOTIFICATION,
                            MainTab.DATA_STORAGE -> item.tab == MainTab.SETTINGS
                            else -> item.tab == selectedTab
                        }
                            Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier
                                .clickable(
                                    interactionSource = remember { MutableInteractionSource() },
                                    indication = null
                                ) {
                                    if (item.tab == MainTab.CAMERA) {
                                        if (ContextCompat.checkSelfPermission(
                                                context,
                                                Manifest.permission.CAMERA
                                            ) == PackageManager.PERMISSION_GRANTED
                                        ) {
                                            val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
                                            cameraLauncher.launch(intent)
                                        } else {
                                            permissionLauncher.launch(Manifest.permission.CAMERA)
                                        }
                                    } else {
                                        viewModel.selectTab(item.tab)
                                    }
                                }
                                .padding(vertical = 4.dp)
                        ) {
                            Icon(
                                painter = painterResource(id = item.icon),
                                contentDescription = item.label,
                                tint = if (isSelected) Purple40 else UnsGray,
                                modifier = Modifier.size(24.dp)
                            )
                            Text(
                                text = item.label,
                                fontSize = 12.sp,
                                color = if (isSelected) Purple40 else UnsGray
                            )
                        }
                    }
                }
            }
        ) { paddingValues ->
            Box(
                Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .background(Color.White)
            ) {
                when (selectedTab) {
                    MainTab.STATUS -> StatusScreen()
                    MainTab.CALLS -> CallsScreen()
                    MainTab.CAMERA -> CameraScreen()
                    MainTab.CHATS -> ChatsScreen(navController)
                    MainTab.SETTINGS -> SettingsScreen(navController)
                    MainTab.ACCOUNT -> AccountScreen(navController)
                    MainTab.CHATS_SETTINGS -> SettingChatsScreen(navController)
                    MainTab.NOTIFICATION -> NotificationsScreen(navController)
                    MainTab.DATA_STORAGE -> DataStorageScreen()
                    MainTab.EDIT_ACCOUNT -> EditProfileScreen()
                }
            }
        }
    }
}

data class BottomNavItem(
    val label: String,
    val icon: Int,
    val tab: MainTab
)