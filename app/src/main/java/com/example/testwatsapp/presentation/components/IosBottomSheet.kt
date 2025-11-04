package com.example.testwatsapp.presentation.components

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.testwatsapp.ui.theme.Purple40

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IOSStyleBottomSheetDemo(
    showSheet: Boolean,
    onDissmissRequest: () -> Unit
) {
    val context = LocalContext.current
    fun shareViaMessage(text: String) {
        val smsIntent = Intent(Intent.ACTION_SENDTO).apply {
            data = Uri.parse("smsto:") // пустой номер — откроется SMS-приложение
            putExtra("sms_body", text)
        }
        context.startActivity(smsIntent)
    }

    fun shareViaMail(text: String) {
        val emailIntent = Intent(Intent.ACTION_SENDTO).apply {
            data = Uri.parse("mailto:") // откроется почтовое приложение
            putExtra(Intent.EXTRA_SUBJECT, "Тема письма")
            putExtra(Intent.EXTRA_TEXT, text)
        }
        context.startActivity(emailIntent)
    }

    fun shareViaChooser(text: String) {
        val sendIntent = Intent().apply {
            action = Intent.ACTION_SEND
            putExtra(Intent.EXTRA_TEXT, text)
            type = "text/plain"
        }
        val shareIntent = Intent.createChooser(sendIntent, null)
        context.startActivity(shareIntent)
    }

    // функция для системного share
    fun shareText(text: String, type: String = "text/plain") {
        val sendIntent = Intent().apply {
            action = Intent.ACTION_SEND
            putExtra(Intent.EXTRA_TEXT, text)
            this.type = type
        }
        val shareIntent = Intent.createChooser(sendIntent, null)
        context.startActivity(shareIntent)
    }
    Box(modifier = Modifier.fillMaxSize()) {
        if (showSheet) {
            ModalBottomSheet(
                onDismissRequest = { onDissmissRequest() },
                containerColor = Color.Transparent,
                scrimColor = Color.Black.copy(alpha = 0.4f),
                dragHandle = {},
                tonalElevation = 10.dp
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(modifier = Modifier.padding(horizontal = 10.dp)
                        .background(color = Color.White.copy(alpha = 0.98f), shape = RoundedCornerShape(14.dp))){
                        Column {
                            Box(modifier = Modifier.fillMaxWidth()
                                .clickable{
                                    shareViaMail("Share from email")
                                    onDissmissRequest()
                                },
                                contentAlignment = Alignment.Center){
                                Text(text = "Mail",
                                    color = Purple40,
                                    fontSize = 20.sp,
                                    modifier = Modifier.padding(vertical = 16.dp))
                            }
                            HorizontalDivider()
                            Box(modifier = Modifier.fillMaxWidth()
                                .clickable{
                                    shareViaMessage("Share from message")
                                    onDissmissRequest()
                                },
                                contentAlignment = Alignment.Center){
                                Text(text = "Message",
                                    color = Purple40,
                                    fontSize = 20.sp,
                                    modifier = Modifier.padding(vertical = 16.dp))
                            }
                            HorizontalDivider()
                            Box(modifier = Modifier.fillMaxWidth()
                                .clickable{
                                    shareViaChooser("Share from ...")
                                    onDissmissRequest()
                                },
                                contentAlignment = Alignment.Center){
                                Text(text = "More",
                                    color = Purple40,
                                    fontSize = 20.sp,
                                    modifier = Modifier.padding(vertical = 16.dp))
                            }
                        }
                    }
                    Spacer(modifier = Modifier.background(color = Color.Transparent)
                        .height(8.dp))
                    Box(modifier = Modifier.padding(horizontal = 10.dp)
                        .clickable{
                            onDissmissRequest()
                        }
                        .background(color = Color.White, shape = RoundedCornerShape(14.dp))){
                        Box(modifier = Modifier.fillMaxWidth(),
                            contentAlignment = Alignment.Center){
                            Text(text = "Cancel",
                                color = Purple40,
                                fontSize = 19.sp,
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.padding(vertical = 16.dp))
                        }
                    }
                }
            }
        }
    }
}
