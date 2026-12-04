package com.example.module2

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun InitialsContainer() {
    Box(Modifier.fillMaxWidth().height(100.dp).background(Color.Gray).padding(vertical = 16.dp),
        contentAlignment = Alignment.Center) {
        Box(Modifier.fillMaxHeight().aspectRatio(1f).background(Color(0xFF415F91), CircleShape),
            contentAlignment = Alignment.Center) {
            Text("АС", fontSize = 24.sp, color = Color.White)
        }
    }
}

@Preview(name = "Инициалы · круг 68 dp", showBackground = true, widthDp = 360, heightDp = 100, apiLevel = 36)
@Composable
fun InitialsPreview() = PreviewPage { InitialsContainer() }
