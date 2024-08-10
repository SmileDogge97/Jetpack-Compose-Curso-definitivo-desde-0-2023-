package com.example.jetpackcomposecatalogo

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import org.w3c.dom.Text

@Composable
fun MyDialog(show: Boolean,
             onDismiss:() -> Unit,
             onConfirm:() -> Unit) {
    if (show) {
        AlertDialog(onDismissRequest = {onDismiss()},
            title = { Text(text = "Titulo") },
            text = { Text(text = "Hola soy una descrición super guay :(") },
            confirmButton = {
                TextButton(onClick = {onConfirm()}) {
                    Text(text = "ConfirmButton")
                }
            },
            dismissButton = {
                TextButton(onClick = { /*TODO*/ }) {
                    Text(text = "DismissButton")
                }
            }
        )
    }
}