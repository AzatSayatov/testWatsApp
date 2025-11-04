package com.example.testwatsapp.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.testwatsapp.R
import com.example.testwatsapp.ui.theme.Purple40
import com.example.testwatsapp.ui.theme.TextGray

@Composable
fun RecentCallItem(
    painter: Painter = painterResource(R.drawable.ic_person),
    name: String,
    status: String,
    time: String
){
    Box(modifier = Modifier.fillMaxWidth().
    padding(top = 8.dp)){
        Row(modifier = Modifier.padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically) {
            Box(modifier = Modifier.size(40.dp)
                .clip(CircleShape)){
                Image(painter = painter,
                    contentDescription = "",
                    contentScale = ContentScale.Crop)
            }
            Spacer(Modifier.width(12.dp))
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween) {
                    Column {
                        Text(text = name,
                            fontSize = 16.sp)
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(painter = painterResource(R.drawable.ic_call_filled),
                                contentDescription = "",
                                tint = TextGray,
                                modifier = Modifier.size(15.dp)
                            )
                            Spacer(Modifier.width(6.5.dp))
                            Text(text = status,
                                color = TextGray,
                                fontSize = 14.sp)
                        }
                    }
                    Row (verticalAlignment = Alignment.CenterVertically){
                        Text(text = time,
                            color = TextGray,
                            fontSize = 14.sp)
                        Spacer(Modifier.width(10.dp))
                        Icon(
                            modifier = Modifier.size(22.dp),
                            painter = painterResource(R.drawable.ic_info),
                            contentDescription = "",
                            tint = Purple40
                        )
                    }
                }
                Spacer(Modifier.height(8.dp))
                HorizontalDivider()
            }
        }
    }
}