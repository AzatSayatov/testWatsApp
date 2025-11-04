package com.example.testwatsapp.presentation.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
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
import com.example.testwatsapp.R
import com.example.testwatsapp.presentation.auth.components.CustomTextField
import com.example.testwatsapp.ui.theme.Purple40
import com.example.testwatsapp.ui.theme.Purple80
import com.example.testwatsapp.ui.theme.TestWatsAppTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SignInScreen() {
    var phone by remember { mutableStateOf("") }
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    TestWatsAppTheme {
        Scaffold(
            topBar = {
                CenterAlignedTopAppBar(
                    modifier = Modifier.background(color = Purple80),
                    title = {
                        Text(
                            text = "Phone number",
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onBackground,
                            fontSize = 17.sp
                        )
                    },
                    actions = {
                        Text(
                            modifier = Modifier.padding(end = 16.dp)
                                .clickable(
                                    interactionSource = interactionSource,
                                    indication = null
                                ) {

                                },
                            text = "Done",
                            fontSize = 17.sp,
                            color = if (isPressed) Purple80 else Purple40
                        )
                    }
                )
            }
        ) { paddingValues ->
            Column(
                modifier = Modifier
                    .padding(paddingValues)
                    .background(Color.White)
                    .fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Please confirm your country code and enter your phone number",
                    modifier = Modifier.padding(vertical = 19.dp, horizontal = 38.dp),
                    textAlign = TextAlign.Center
                )
                HorizontalDivider()
                Row(
                    modifier = Modifier.fillMaxWidth()
                        .padding(horizontal = 18.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "United States",
                        fontSize = 17.sp,
                        color = Purple40
                    )
                    Icon(
                        painter = painterResource(R.drawable.ic_arrow_right),
                        contentDescription = ""
                    )
                }
                HorizontalDivider(modifier = Modifier.padding(start = 18.dp))
                Row(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        modifier = Modifier.padding(vertical = 5.5.dp, horizontal = 29.dp),
                        text = "+1",
                        fontSize = 27.sp,
                        color = Color.Black
                    )
                    VerticalDivider(Modifier.height(45.dp))
                    CustomTextField(
                        modifier = Modifier.padding(start = 10.dp, top = 7.dp, bottom = 7.dp),
                        value = phone,
                        onValueChange = {
                            phone = it.filter { it.isDigit() }
                        },
                        hint = "phone number"
                    )
                }
                HorizontalDivider()
            }
        }
    }
}