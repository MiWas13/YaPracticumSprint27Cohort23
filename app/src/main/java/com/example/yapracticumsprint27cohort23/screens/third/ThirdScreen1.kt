package com.example.yapracticumsprint27cohort23.screens.third

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.yapracticumsprint27cohort23.ui.theme.SuperRed
import kotlinx.coroutines.delay

@Composable
fun ThirdScreen1(
    viewModel: ThirdScreenViewModel = hiltViewModel(),
    onNextScreen: () -> Unit
) {
    viewModel.setParam("THIRDDDDD")
    viewModel.logParam()

    LaunchedEffect(Unit) {
        delay(5000L)
        onNextScreen()
    }
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center,
            text = "Third screen + ",
            color = SuperRed
        )
    }
}