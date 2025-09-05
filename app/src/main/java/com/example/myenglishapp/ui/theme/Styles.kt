package com.example.myenglishapp.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.sp

object Styles {
    val textStyleRobotoMediumSp12 = TextStyle(
        fontSize = 12.sp,
        lineHeight = 16.sp,
        fontFamily = robotoFontFamily,
        fontWeight = FontWeight.Medium
    )
    val textStyleRobotoBoldSp26 = TextStyle(
        fontSize = 26.sp,
        lineHeight = 16.sp,
        fontFamily = robotoFontFamily,
        fontWeight = FontWeight.Bold
    )
    val textStyleRobotoRegularSp14 = TextStyle(
        fontSize = 14.sp,
        lineHeight = 16.sp,
        fontFamily = robotoFontFamily,
        fontWeight = FontWeight.Normal
    )
    val textStyleRobotoLightSp14 = TextStyle(
        fontSize = 14.sp,
        lineHeight = 16.sp,
        fontFamily = robotoFontFamily,
        fontWeight = FontWeight.Light
    )
    val textStyleRobotoLightSp10 = TextStyle(
        fontSize = 10.sp,
        lineHeight = 16.sp,
        fontFamily = robotoFontFamily,
        fontWeight = FontWeight.Light
    )
    val textStyleRobotoThinSp18 = TextStyle(
        fontSize = 18.sp,
        lineHeight = 16.sp,
        fontFamily = robotoFontFamily,
        fontWeight = FontWeight.Thin
    )

    val bodyLegendsStyle = SpanStyle(
        color = Color.DarkGray,
        fontSize = 16.sp,
        fontFamily = robotoFontFamily,
        fontWeight = FontWeight.Thin
    )
    @Composable
    fun wordsLegendsStyle() = SpanStyle(
        color = MaterialTheme.colorScheme.primary,
        fontSize = 16.sp,
        fontFamily = robotoFontFamily,
        fontWeight = FontWeight.Bold,
        textDecoration = TextDecoration.Underline
    )
}