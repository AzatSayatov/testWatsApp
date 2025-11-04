package com.example.testwatsapp.presentation.auth.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.sp
import com.example.testwatsapp.R
import com.example.testwatsapp.ui.theme.Purple40

@Composable
fun CustomTextField(
    modifier: Modifier = Modifier,
    value: String,
    onValueChange: (String) -> Unit,
    hint: String,
    isPassword: Boolean = false
){
    var isVisiblePass by remember { mutableStateOf(false) }
    var icon = if (isVisiblePass) painterResource(R.drawable.ic_visible)
    else painterResource(R.drawable.ic_invisible)
    Column(modifier = modifier) {
        Row (
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ){
            BasicTextField(
                modifier = Modifier.fillMaxWidth()
                    .weight(1f),
                value = value,
                onValueChange = {
                    onValueChange(it)
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                textStyle = LocalTextStyle.current.copy(color = Color.Black,
                    fontSize = 26.sp),
                visualTransformation = if (isVisiblePass) PasswordVisualTransformation()
                else VisualTransformation.None,
                decorationBox = { innerTextField ->
                    if (value.isEmpty()) {
                        Text(
                            fontSize = 26.sp,
                            text = hint,
                            color = Color.Gray
                        )
                    }
                    innerTextField()
                },
                cursorBrush = SolidColor(Purple40)
            )
            if (isPassword) {
                IconButton(
                    onClick = {
                        isVisiblePass = !isVisiblePass
                    }
                ) {
                    Icon(
                        painter = icon,
                        contentDescription = ""
                    )
                }
            }
        }
    }
}