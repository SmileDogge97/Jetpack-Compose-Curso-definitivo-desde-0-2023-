package com.androidavanzado.seccion14twitter

import android.annotation.SuppressLint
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
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Divider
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.androidavanzado.seccion14twitter.ui.theme.Seccion14TwitterTheme

class MainActivity : ComponentActivity() {
    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Seccion14TwitterTheme {
                Column(
                    modifier = Modifier.fillMaxSize().background(Color(0xFF161D26))
                ) {
                    ExampleTwit()
                    TuitDivider()
                    ExampleTwit()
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
fun MyTwit() {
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

@Composable
fun ExampleTwit() {
    var chat by remember { mutableStateOf(false) }
    var rt by remember { mutableStateOf(false) }
    var like by remember { mutableStateOf(false) }
    Row(
        Modifier
            .fillMaxWidth()
            .background(Color(0xFF161D26))
            .padding(16.dp)
    ) {
        Image(
            painter = painterResource(id = R.drawable.profile), contentDescription = "",
            modifier = Modifier
                .clip(CircleShape)
                .size(55.dp)
        )
        Column(
            Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(Modifier.fillMaxWidth()) {
                TextTitle(title = "AristiDevs", Modifier.padding(end = 8.dp))
                DefaultText(title = "@AristiDevs")
                DefaultText(title = "4h", Modifier.padding(end = 8.dp))
                Spacer(modifier = Modifier.weight(1f))
                Icon(
                    painterResource(id = R.drawable.ic_dots),
                    contentDescription = "",
                    tint = Color.White
                )
            }
            TextBody(
                "Esto es una frase larga jaj jiji" + "Esto es una frase larga jaj jiji" +
                        "Esto es una frase larga jaj jiji" +
                        "Esto es una frase larga jaj jiji" +
                        "Esto es una frase larga jaj jiji" +
                        "Esto es una frase larga jaj jiji" +
                        "Esto es una frase larga jaj jiji" +
                        "Esto es una frase larga jaj jiji" +
                        "Esto es una frase larga jaj jiji" +
                        "Esto es una frase larga jaj jiji",
                Modifier.padding(bottom = 8.dp)
            )
            Image(
                painter = painterResource(id = R.drawable.profile),
                contentDescription = "",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .clip(RoundedCornerShape(10.dp)),
                contentScale = ContentScale.Crop
            )
            Row(Modifier.padding(top = 16.dp)) {
                SocialIcon(
                    modifier = Modifier.weight(1f),
                    unselectedIcon = {
                        Icon(
                            painterResource(id = R.drawable.ic_chat),
                            "",
                            tint = Color(0xFF7E8898)
                        )
                    },
                    selectedIcon = {
                        Icon(
                            painterResource(id = R.drawable.ic_chat_filled),
                            "",
                            tint = Color(0xFF7E8898)
                        )
                    },
                    isSelected = chat
                ) {
                    chat = !chat
                }
                SocialIcon(
                    modifier = Modifier.weight(1f),
                    unselectedIcon = {
                        Icon(
                            painterResource(id = R.drawable.ic_rt),
                            "",
                            tint = Color(0xFF7E8898)
                        )
                    },
                    selectedIcon = {
                        Icon(
                            painterResource(id = R.drawable.ic_rt),
                            "",
                            tint = Color(0xFF00FF27)
                        )
                    },
                    isSelected = rt
                ) {
                    rt = !rt
                }
                SocialIcon(
                    modifier = Modifier.weight(1f),
                    unselectedIcon = {
                        Icon(
                            painterResource(id = R.drawable.ic_like),
                            "",
                            tint = Color(0xFF7E8898)
                        )
                    },
                    selectedIcon = {
                        Icon(
                            painterResource(id = R.drawable.ic_like_filled),
                            "",
                            tint = Color(0xFFFF0000)
                        )
                    },
                    isSelected = like
                ) {
                    like = !like
                }
            }
        }
    }
}

@Composable
fun SocialIcon(
    modifier: Modifier,
    unselectedIcon: @Composable () -> Unit,
    selectedIcon: @Composable () -> Unit,
    isSelected: Boolean,
    onItemSelected: () -> Unit
) {
    val defaultValue = 1
    Row(
        modifier = modifier.clickable { onItemSelected() },
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (isSelected) {
            selectedIcon()
        } else {
            unselectedIcon()
        }

        Text(
            text = if (isSelected) (defaultValue + 1).toString() else defaultValue.toString(),
            color = Color(0xFF7E8898),
            fontSize = 12.sp,
            modifier = Modifier.padding(start = 4.dp)
        )
    }
}

@Composable
fun TextBody(text: String, modifier: Modifier = Modifier) {
    Text(text = text, color = Color.White, modifier = modifier)
}

@Composable
fun TextTitle(title: String, modifier: Modifier = Modifier) {
    Text(text = title, color = Color.White, fontWeight = FontWeight.ExtraBold, modifier = modifier)
}

@Composable
fun DefaultText(title: String, modifier: Modifier = Modifier) {
    Text(text = title, color = Color.Gray, fontWeight = FontWeight.ExtraBold, modifier = modifier)
}

@Composable
fun TuitDivider(){
    Divider(
        Modifier
            .padding(top = 4.dp)
            .height(1.dp)
            .fillMaxWidth(),
        color = Color(0xFF7E8898)
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Seccion14TwitterTheme {
        ExampleTwit()
        TuitDivider()
    }
}