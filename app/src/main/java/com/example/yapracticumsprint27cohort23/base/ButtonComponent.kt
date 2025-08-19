package com.example.yapracticumsprint27cohort23.base

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Canvas
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.yapracticumsprint27cohort23.ui.theme.ButtonColors
import com.example.yapracticumsprint27cohort23.ui.theme.LocalCustomColors
import com.example.yapracticumsprint27cohort23.ui.theme.LocalCustomTypography

@Composable
fun ButtonComponent(
    modifier: Modifier = Modifier,
    buttonType: ButtonType = ButtonType.Default,
    enabled: Boolean = true,
    text: String,
    onClick: () -> Unit
) {
    val buttonColor = LocalCustomColors.current.buttonColors
    val buttonConfigColors = buttonType.getColors(buttonColor)

    DefaultButton(
        modifier = modifier,
        enabled = enabled,
        backgroundColor = buttonConfigColors.backgroundColor,
        textColor = buttonConfigColors.textColor,
        text = text,
        onClick = onClick
    )
}

@Composable
fun DefaultButton(
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    backgroundColor: Color,
    textColor: Color,
    text: String,
    onClick: () -> Unit
) {
    Button(
        modifier = modifier,
        enabled = enabled,
        colors = ButtonDefaults.buttonColors(
            containerColor = backgroundColor
        ),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, backgroundColor),
        onClick = onClick
    ) {
        Text(
            text = text,
            style = LocalCustomTypography.current.body18Medium,
            color = textColor
        )
    }
}

sealed class ButtonType {
    abstract fun getColors(color: ButtonColors): ButtonColorsConfig

    data object Default : ButtonType() {
        override fun getColors(color: ButtonColors): ButtonColorsConfig {
            return ButtonColorsConfig(
                backgroundColor = color.defaultColors.backgroundColor,
                textColor = color.defaultColors.textColor
            )
        }
    }

    data object Warning : ButtonType() {
        override fun getColors(color: ButtonColors): ButtonColorsConfig {
            return ButtonColorsConfig(
                backgroundColor = color.warningColors.backgroundColor,
                textColor = color.warningColors.textColor
            )
        }
    }
}

data class ButtonColorsConfig(
    val backgroundColor: Color,
    val textColor: Color
)