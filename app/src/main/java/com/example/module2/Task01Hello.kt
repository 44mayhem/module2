package com.example.module2

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun Hello(name: String?, modifier: Modifier = Modifier) {
    Text(text = name?.let { "Привет, $it!" } ?: "Имя не задано", modifier = modifier)
}

@Preview(name = "Имя Артём", showBackground = true, widthDp = 320, heightDp = 100)
@Composable
fun HelloNamePreview() = PreviewPage { Hello("Артём", Modifier.padding(24.dp)) }

@Preview(name = "Имя null", showBackground = true, widthDp = 320, heightDp = 100)
@Composable
fun HelloNullPreview() = PreviewPage { Hello(null, Modifier.padding(24.dp)) }
