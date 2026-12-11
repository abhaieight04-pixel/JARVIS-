package com.jarvis.assistant

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jarvis.assistant.ui.AssistantScreen
import com.jarvis.assistant.ui.JarvisColors
import com.jarvis.assistant.ui.JarvisTheme
import com.jarvis.assistant.ui.SettingsScreen
import com.jarvis.assistant.ui.StatusScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            JarvisTheme {
                JarvisApp()
            }
        }
    }
}

@Composable
fun JarvisApp() {
    var tab by rememberSaveable { mutableIntStateOf(0) }
    Scaffold(
        containerColor = JarvisColors.Black,
        bottomBar = { BottomBar(selected = tab, onSelect = { tab = it }) }
    ) { padding ->
        Box(Modifier.padding(padding)) {
            when (tab) {
                0 -> AssistantScreen()
                1 -> StatusScreen()
                else -> SettingsScreen()
            }
        }
    }
}

@Composable
fun BottomBar(selected: Int, onSelect: (Int) -> Unit) {
    val labels = listOf("ASSISTANT", "STATUS", "SETTINGS")
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(JarvisColors.Panel)
            .padding(vertical = 14.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        labels.forEachIndexed { i, label ->
            Text(
                text = label,
                color = if (i == selected) JarvisColors.Cyan else JarvisColors.Dim,
                fontWeight = if (i == selected) FontWeight.Bold else FontWeight.Normal,
                fontSize = 13.sp,
                letterSpacing = 2.sp,
                modifier = Modifier
                    .clickable { onSelect(i) }
                    .padding(horizontal = 12.dp, vertical = 4.dp)
            )
        }
    }
}
