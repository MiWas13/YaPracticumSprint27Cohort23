package com.example.yapracticumsprint27cohort23.screens.second

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.yapracticumsprint27cohort23.base.ButtonComponent
import com.example.yapracticumsprint27cohort23.base.ButtonType

@Composable
fun SecondScreen(
    onNextScreen: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        ButtonComponent(
            modifier = Modifier.fillMaxWidth().padding(top = 40.dp),
            buttonType = ButtonType.Warning,
            text = "Первый экран! Ура!",
            onClick = onNextScreen
        )
    }
}