
package com.kenan.switchspace

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            SwitchSpaceScreen()
        }
    }
}

@Composable
fun SwitchSpaceScreen() {
    val background = Color(0xFF101116)
    val surface = Color(0xFF20232B)
    val accent = Color(0xFF8B9CFF)

    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = background
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(35.dp))

                Text(
                    text = "SwitchSpace",
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )

                Text(
                    text = "Your spaces, one touch away",
                    color = Color.LightGray,
                    fontSize = 14.sp
                )

                Spacer(modifier = Modifier.height(45.dp))

                Text(
                    text = "CHOOSE YOUR USER",
                    color = accent,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(20.dp))

                UserCard(
                    name = "Kenan Aljayyusi",
                    description = "Main user • ID 0",
                    color = surface
                )

                Spacer(modifier = Modifier.height(14.dp))

                UserCard(
                    name = "Ken",
                    description = "Second user • ID 10",
                    color = surface
                )

                Spacer(modifier = Modifier.weight(1f))

                Text(
                    text = "Shizuku integration will be added next",
                    color = Color.Gray,
                    fontSize = 12.sp
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "SWITCHSPACE • VERSION 1.0",
                    color = Color.DarkGray,
                    fontSize = 11.sp
                )
            }
        }
    }
}

@Composable
fun UserCard(
    name: String,
    description: String,
    color: Color
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(105.dp),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = color
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "👤",
                fontSize = 30.sp
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column {
                Text(
                    text = name,
                    color = Color.White,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = description,
                    color = Color.LightGray,
                    fontSize = 13.sp
                )
            }
        }
    }
}
