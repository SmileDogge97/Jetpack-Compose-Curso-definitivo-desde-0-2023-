package com.androidavanzado.seccion14twitter

import android.content.res.Resources
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.ColorRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.androidavanzado.seccion14twitter.ui.theme.Seccion14TwitterTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Seccion14TwitterTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Composable
fun twit() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = Color(
                    Resources
                        .getSystem()
                        .getColor(R.color.fondoTwitter)
                )
            )
            .padding(10.dp),
        contentAlignment = Alignment.TopStart
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.Start
        ) {
            Column(modifier = Modifier.width(50.dp)) {
                Image(
                    painter = painterResource(id = R.drawable.profile),
                    contentDescription = "Foto de perfil",
                    modifier = Modifier
                        .clip(shape = CircleShape)
                        .size(50.dp)
                )
            }
            Column(modifier = Modifier.padding(10.dp)) {
                Row() {
                    Text(text = "Aris", color = Color.White, fontWeight = FontWeight.ExtraBold)
                    Spacer(modifier = Modifier.width(5.dp))
                    Text(text = "@Aristidevs", color = Color.Gray)
                    Spacer(modifier = Modifier.width(5.dp))
                    Text(text = "4h", color = Color.Gray)
                    Spacer(modifier = Modifier.weight(1f))
                    Icon(
                        painter = painterResource(id = R.drawable.ic_dots),
                        contentDescription = "Opciones", tint = Color.White
                    )
                }
                Text(
                    text = "CHINGOS DE MORRAS Y CHINGOS DE CULOS, CHINGOS DE MORRAS Y CHINGOS DE CULOS, CHINGOS DE MORRAS Y CHINGOS DE CULOS, CHINGOS DE MORRAS Y CHINGOS DE CULOS, UN CULO POR AQUÍ, OTRO CULO POR ACÁ, OTRO CULO POR AQUÍ, OTRO CULO POR ACÁ",
                    color = Color.White
                )
                Image(
                    painter = painterResource(id = R.drawable.profile),
                    contentDescription = "asf",
                    modifier = Modifier.clip(
                        RoundedCornerShape(10.dp)
                    )
                )
                Row() {
                    Column(modifier = Modifier.weight(1f)) {
                        Row {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_chat),
                                contentDescription = "Comentarios",
                                tint = Color.Gray,
                                modifier = Modifier.clickable { }
                            )
                            Text(text = "1", fontSize = 15.sp, color = Color.Gray)
                        }

                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Row {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_rt),
                                contentDescription = "RT",
                                tint = Color.Gray
                            )
                            Text(text = "1", fontSize = 15.sp, color = Color.Gray)
                        }

                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Row {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_like),
                                contentDescription = "Me gusta",
                                tint = Color.Gray
                            )
                            Text(text = "1", fontSize = 15.sp, color = Color.Gray)
                        }

                    }

                }
            }
        }


    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Seccion14TwitterTheme {
        twit()
    }
}