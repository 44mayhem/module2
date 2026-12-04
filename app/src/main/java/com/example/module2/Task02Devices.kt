package com.example.module2

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.unit.dp
import com.example.module2.ui.theme.Module2Theme

@Preview(name = "portrait", showSystemUi = true, device = Devices.PHONE)
@Preview(name = "landscape", showSystemUi = true, device = "spec:width=410dp,height=890dp,orientation=landscape")
@Preview(name = "round", showSystemUi = true, showBackground = true, backgroundColor = 0xFFFFFF00, device = "spec:width=200dp,height=200dp,isRound=true")
@Composable
fun HelloPreview() {
    Module2Theme(darkTheme = false, dynamicColor = false) {
        val windowWidth = LocalWindowInfo.current.containerDpSize.width
        val backgroundColor = if (windowWidth == 200.dp) Color.Yellow else Color.White

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(backgroundColor),
            contentAlignment = Alignment.Center,
        ) {
            Hello("Артём")
        }
    }
}
