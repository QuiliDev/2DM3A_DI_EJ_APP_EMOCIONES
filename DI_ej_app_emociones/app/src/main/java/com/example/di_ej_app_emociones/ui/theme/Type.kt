package com.example.di_ej_app_emociones.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.di_ej_app_emociones.R

// Set of Material typography styles to start with


val AlegriaFont = FontFamily(
    Font(R.font.playwritecz_regular,weight = FontWeight.Normal)
)

val TristezaFont = FontFamily(
    Font(R.font.playwritenzguides_regular,weight = FontWeight.Normal)
)

val IraFont = FontFamily(
    Font(R.font.sciencegothic_expanded_regular,weight = FontWeight.Normal)
)

val Typography = Typography(
    headlineLarge = TextStyle(fontFamily = AlegriaFont, fontWeight = FontWeight.Bold, fontSize = 32.sp),
    bodyLarge = TextStyle(fontFamily = TristezaFont, fontSize = 18.sp),
    labelLarge = TextStyle(fontFamily = IraFont, fontSize = 14.sp)
)

    /* Other default text styles to override
    titleLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 22.sp,
        lineHeight = 28.sp,
        letterSpacing = 0.sp
    ),
    labelSmall = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.5.sp
    )
    */
