package com.androidavanzado.m3catalog

import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview

@Preview
@Composable
fun MyButton(){
    Button(onClick = { /*TODO*/ }) {
        Text(text = "Holiwi")
    }
}

@Preview
@Composable
fun MyButton2(){
    Button(
        onClick = {  },
        enabled = false,
        colors = ButtonDefaults.buttonColors(
            disabledContainerColor = Color.Red,
            disabledContentColor = Color.Blue
        )
    ) {
        Text(text = "Holiwi")
    }
}

@Preview
@Composable
fun MyFilledTonalButton(){
    FilledTonalButton(onClick = { /*TODO*/ }) {
        Text(text = "Holiwi")
    }
}

@Preview
@Composable
fun MyElevatedButton(){
    ElevatedButton(onClick = { /*TODO*/ }) {
        Text(text = "Holiwi")
    }
}