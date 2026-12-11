package com.jarvis.assistant.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jarvis.assistant.DeviceInfo

@Composable
fun StatusScreen() {
    val context = LocalContext.current
    var rows by remember { mutableStateOf(DeviceInfo.rows(context)) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(JarvisColors.Black)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text("PHONE STATUS", color = JarvisColors.Cyan, fontSize = 16.sp, letterSpacing = 3.sp)
        Spacer(Modifier.height(12.dp))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(JarvisColors.Panel, RoundedCornerShape(14.dp))
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            rows.forEach { (label, value) ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(label, color = JarvisColors.Dim, fontSize = 14.sp)
                    Text(value, color = JarvisColors.Text, fontSize = 14.sp)
                }
            }
        }

        Spacer(Modifier.height(16.dp))
        Button(
            onClick = { rows = DeviceInfo.rows(context) },
            colors = ButtonDefaults.buttonColors(
                containerColor = JarvisColors.Cyan,
                contentColor = JarvisColors.Black
            )
        ) {
            Text("REFRESH")
        }
    }
}
