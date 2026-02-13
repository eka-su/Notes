package com.example.notes.features.settings.presentation.screen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.notes.R
import com.example.notes.core.navigation.Router


//Перейти к крану созадния тегов
//выбрать тему: системаная/свтелая/темная
//уведомления

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(router: Router) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Настройки (заглушка)") },
                navigationIcon = {
                    IconButton(onClick = { router.back() }) {
                        Icon(
                            painter = painterResource(R.drawable.ic_back),
                            contentDescription = "Назад",
                            modifier = Modifier.size(30.dp)
                        )
                    }
                }
            )
        },
        content = { padding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Здесь будет логика экрана настроек",
                    fontSize = 16.sp,
                    color = Color.Gray
                )
            }
        }
    )
}

