package org.amper.ridercom.theme.font

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import org.amper.ridercom.theme.Primary
import org.jetbrains.compose.resources.Font
import ridercom.composeapp.generated.resources.Alice_Regular
import ridercom.composeapp.generated.resources.Ramaraja_Regular
import ridercom.composeapp.generated.resources.Res

val Ramaraja @Composable get() = FontFamily(
    Font(
        resource = Res.font.Ramaraja_Regular,
        weight = FontWeight.Normal
    )
)

val Alice @Composable get() = FontFamily(
    Font(
        resource = Res.font.Alice_Regular,
        weight = FontWeight.Normal
    )
)

val Typography: Typography @Composable get() = Typography(
    titleLarge = TextStyle(
        fontFamily = Ramaraja,
        fontWeight = FontWeight.Normal,
        fontSize = 24.sp,
        lineHeight = 26.sp,
    ),
    titleMedium = TextStyle(
        fontFamily = Ramaraja,
        fontWeight = FontWeight.Normal,
        fontSize = 18.sp,
        lineHeight = 20.sp,
    ),
    bodyLarge = TextStyle(
        fontFamily = Alice,
        fontWeight = FontWeight.Bold,
        fontSize = 16.sp,
        lineHeight = 18.sp,
    ),
    bodyMedium = TextStyle(
        fontFamily = Alice,
        fontWeight = FontWeight.Normal,
        fontSize = 15.sp,
        lineHeight = 18.sp,
    ),
    bodySmall = TextStyle(
        fontFamily = Alice,
        fontWeight = FontWeight.Normal,
        fontSize = 15.sp,
        lineHeight = 18.sp,
    ),
    headlineLarge = TextStyle(
        fontFamily = Ramaraja,
        fontWeight = FontWeight.W400,
        fontSize = 36.sp,
        lineHeight = 40.sp,
    ),
    headlineMedium = TextStyle(
        fontFamily = Ramaraja,
        fontWeight = FontWeight.W400,
        fontSize = 32.sp,
        lineHeight = 36.sp,
    ),
)