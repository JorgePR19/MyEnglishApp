package com.example.myenglishapp.ui.views.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.myenglishapp.ui.theme.gray900Color

@Composable
fun DottedLineComposeView(modifier: Modifier, colorLine: Color = gray900Color) {
    Canvas(
        modifier = modifier
            .height(1.dp)
    ) {
        val lineWidth = 10f
        val gapWidth = 10f
        val totalWidth = size.width
        var startX = 0f

        while (startX < totalWidth) {
            drawLine(
                color = colorLine,
                start = Offset(startX, size.height / 2),
                end = Offset(startX + lineWidth, size.height / 2),
                strokeWidth = 4f
            )
            startX += lineWidth + gapWidth
        }
    }
}