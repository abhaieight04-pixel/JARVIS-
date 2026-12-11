package com.jarvis.assistant.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SettingsScreen() {
    val stages = listOf(
        "1  Interface, chat, phone status (this version)",
        "2  Voice input and spoken replies",
        "3  Wake word and background service",
        "4  Notification access and daily counts",
        "5  Call history and statistics",
        "6  Full device monitoring",
        "7  Contacts, alarms, reminders, open apps",
        "8  Smarter commands and optional free AI",
        "9  Security, delete-history, final polish"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(JarvisColors.Black)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text("SETTINGS", color = JarvisColors.Cyan, fontSize = 16.sp, letterSpacing = 3.sp)
        Spacer(Modifier.height(12.dp))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(JarvisColors.Panel, RoundedCornerShape(14.dp))
                .padding(16.dp)
        ) {
            Text("Permissions", color = JarvisColors.Text, fontSize = 15.sp)
            Spacer(Modifier.height(6.dp))
            Text(
                "This version requests no permissions. Each later stage will ask only for what it needs, " +
                    "and you can decline any of them.",
                color = JarvisColors.Dim,
                fontSize = 13.sp
            )
        }

        Spacer(Modifier.height(12.dp))
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(JarvisColors.Panel, RoundedCornerShape(14.dp))
                .padding(16.dp)
        ) {
            Text("Privacy", color = JarvisColors.Text, fontSize = 15.sp)
            Spacer(Modifier.height(6.dp))
            Text(
                "JARVIS has no internet permission and stores nothing. Nothing leaves your phone.",
                color = JarvisColors.Dim,
                fontSize = 13.sp
            )
        }

        Spacer(Modifier.height(12.dp))
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(JarvisColors.Panel, RoundedCornerShape(14.dp))
                .padding(16.dp)
        ) {
            Text("Build roadmap", color = JarvisColors.Text, fontSize = 15.sp)
            Spacer(Modifier.height(8.dp))
            stages.forEach {
                Text(it, color = JarvisColors.Dim, fontSize = 13.sp, modifier = Modifier.padding(vertical = 2.dp))
            }
        }
    }
}
