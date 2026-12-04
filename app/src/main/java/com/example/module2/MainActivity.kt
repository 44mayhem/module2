package com.example.module2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.module2.ui.theme.Module2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Module2Theme(dynamicColor = false) { ModuleApp() }
        }
    }
}

@Composable
fun ModuleApp() {
    var task by rememberSaveable { mutableIntStateOf(1) }
    Scaffold { padding ->
        Column(Modifier.fillMaxSize().padding(padding)) {
            Text("Модуль 2 · Практические задания", style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(16.dp))
            Row(Modifier.horizontalScroll(rememberScrollState()).padding(horizontal = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                (1..10).forEach { number ->
                    FilterChip(selected = task == number, onClick = { task = number },
                        label = { Text("$number") })
                }
            }
            HorizontalDivider()
            Box(Modifier.fillMaxSize()) {
                when (task) {
                    1 -> Column(Modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        Hello("Артём"); Hello(null)
                    }
                    2 -> Hello("Артём", Modifier.padding(24.dp))
                    3 -> TextExamples()
                    4 -> StyledButton(Modifier.padding(16.dp))
                    5 -> InitialsContainer()
                    6 -> CircleExamples()
                    7 -> ContactExamples()
                    8, 9 -> WaterTracker()
                    10 -> ShoppingCartScreen()
                }
            }
        }
    }
}
