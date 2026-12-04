package com.example.module2

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.*
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun TextExamples() {
    val text = stringResource(R.string.compose_description)
    Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(24.dp)) {
        Text(text, color = Color.Green, fontSize = 16.sp, fontStyle = FontStyle.Italic,
            textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth())
        Text(text, maxLines = 1, overflow = TextOverflow.Ellipsis)
        Text(text, color = Color.Black, fontSize = 24.sp, textDecoration = TextDecoration.Underline,
            style = androidx.compose.ui.text.TextStyle(textIndent = TextIndent(firstLine = 48.sp)), modifier = Modifier.background(Color.Green))
    }
}

@Preview(name = "Три варианта текста", showBackground = true, widthDp = 400, heightDp = 500, apiLevel = 36)
@Composable
fun TextExamplesPreview() = PreviewPage { TextExamples() }
