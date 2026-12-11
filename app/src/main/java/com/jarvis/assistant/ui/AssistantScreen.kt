package com.jarvis.assistant.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.border
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.jarvis.assistant.ChatViewModel

@Composable
fun AssistantScreen(vm: ChatViewModel = viewModel()) {
    var input by remember { mutableStateOf("") }
    val listState = rememberLazyListState()

    LaunchedEffect(vm.messages.size) {
        if (vm.messages.isNotEmpty()) listState.animateScrollToItem(vm.messages.lastIndex)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(JarvisColors.Black)
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        JarvisOrb(active = false, modifier = Modifier.height(170.dp))

        Spacer(Modifier.height(6.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                Modifier
                    .size(10.dp)
                    .background(JarvisColors.Dim, CircleShape)
            )
            Spacer(Modifier.size(8.dp))
            Text(
                text = "MIC OFF  \u2022  STANDBY",
                color = JarvisColors.Dim,
                fontSize = 12.sp,
                letterSpacing = 2.sp
            )
        }
        Spacer(Modifier.height(10.dp))

        LazyColumn(
            state = listState,
            modifier = Modifier.weight(1f).fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(vm.messages) { m ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = if (m.fromUser) Arrangement.End else Arrangement.Start
                ) {
                    Box(
                        modifier = Modifier
                            .widthIn(max = 290.dp)
                            .background(
                                if (m.fromUser) JarvisColors.Blue.copy(alpha = 0.25f) else JarvisColors.Panel,
                                RoundedCornerShape(14.dp)
                            )
                            .border(
                                BorderStroke(1.dp, if (m.fromUser) JarvisColors.Blue else JarvisColors.Cyan.copy(alpha = 0.5f)),
                                RoundedCornerShape(14.dp)
                            )
                            .padding(horizontal = 12.dp, vertical = 8.dp)
                    ) {
                        Text(text = m.text, color = JarvisColors.Text, fontSize = 14.sp)
                    }
                }
            }
        }

        Spacer(Modifier.height(8.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(
                value = input,
                onValueChange = { input = it },
                modifier = Modifier.weight(1f),
                placeholder = { Text("Type a command...", color = JarvisColors.Dim) },
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = JarvisColors.Cyan,
                    unfocusedBorderColor = JarvisColors.Dim,
                    focusedTextColor = JarvisColors.Text,
                    unfocusedTextColor = JarvisColors.Text,
                    cursorColor = JarvisColors.Cyan
                )
            )
            Spacer(Modifier.size(8.dp))
            Button(
                onClick = {
                    vm.send(input)
                    input = ""
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = JarvisColors.Cyan,
                    contentColor = JarvisColors.Black
                )
            ) {
                Text("SEND")
            }
        }
    }
}
