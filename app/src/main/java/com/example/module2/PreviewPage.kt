package com.example.module2

import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.module2.ui.theme.Module2Theme

@Composable
fun PreviewPage(content: @Composable () -> Unit) {
    Module2Theme(darkTheme = false, dynamicColor = false) {
        Surface(modifier = Modifier.fillMaxSize()) {
            Box(Modifier.fillMaxSize()) { content() }
        }
    }
}
