package com.example.module2

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

fun nextStreak(waterMl: Int, streak: Int): Int = if (waterMl >= 1500) streak + 1 else 0

@Composable
fun WaterTracker(initialWaterMl: Int = 0, initialStreak: Int = 0) {
    var waterCount by rememberSaveable { mutableIntStateOf(initialWaterMl) }
    var days by rememberSaveable { mutableIntStateOf(initialStreak) }
    Column(Modifier.fillMaxSize().padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center) {
        Text("Трекер воды", fontSize = 32.sp, fontWeight = FontWeight.Bold, color = Color(0xFF415F91))
        Spacer(Modifier.height(438.dp))
        Text("$waterCount мл", fontSize = 44.sp, fontWeight = FontWeight.Bold,
            color = Color(0xFF565F71), modifier = Modifier.testTag("waterAmount"))
        Spacer(Modifier.height(24.dp))
        Button(onClick = { waterCount += 250 }, modifier = Modifier.testTag("addWater"),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF415F91))) {
            Text("+250 мл", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        }
        OutlinedButton(onClick = { days = nextStreak(waterCount, days); waterCount = 0 },
            modifier = Modifier.testTag("finishDay")) { Text("Завершить день") }
        Spacer(Modifier.height(24.dp))
        Text("Дней подряд с нормой от 1500 мл: $days", modifier = Modifier.testTag("streak"))
    }
}

@Preview(name = "Начало дня", showBackground = true, widthDp = 380, heightDp = 600, apiLevel = 36)
@Composable
fun WaterStartPreview() = PreviewPage { WaterTracker() }

@Preview(name = "Норма достигнута", showBackground = true, widthDp = 380, heightDp = 600, apiLevel = 36)
@Composable
fun WaterGoalPreview() = PreviewPage { WaterTracker(initialWaterMl = 1500, initialStreak = 2) }

@Preview(name = "Следующий день", showBackground = true, widthDp = 380, heightDp = 600, apiLevel = 36)
@Composable
fun WaterNextDayPreview() = PreviewPage { WaterTracker(initialStreak = 3) }
