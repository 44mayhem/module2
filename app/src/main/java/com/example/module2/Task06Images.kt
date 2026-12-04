package com.example.module2

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun OriginalCircle() {
    Box(Modifier.size(240.dp, 120.dp).background(Color.Black)) {
        Image(painterResource(R.drawable.circle), "Оранжевый круг",
            Modifier.size(48.dp).align(Alignment.TopEnd))
    }
}

@Composable
fun StretchedCircle() {
    Box(Modifier.size(240.dp, 120.dp).background(Color.Blue), contentAlignment = Alignment.Center) {
        Image(painterResource(R.drawable.circle), "Фиолетовый круг, растянутый по контейнеру",
            Modifier.fillMaxSize(), contentScale = ContentScale.FillBounds,
            colorFilter = ColorFilter.tint(Color(0xFF800080)))
    }
}

@Composable
fun CircleExamples() {
    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(24.dp)) {
        OriginalCircle(); StretchedCircle()
    }
}

@Preview(name = "Исходный и растянутый круг", showBackground = true, widthDp = 280, heightDp = 300, apiLevel = 36)
@Composable
fun CirclesPreview() = PreviewPage { CircleExamples() }
