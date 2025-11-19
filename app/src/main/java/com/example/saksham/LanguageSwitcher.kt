package com.example.saksham

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.TextButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import java.util.Locale

@Composable
fun LanguageToggleButton(text: String, selected: Boolean, onClick: () -> Unit) {
    Surface(
        color = if (selected) Color(0xFFFF9933) else Color.White,
        shape = CircleShape,
        shadowElevation = if (selected) 4.dp else 0.dp,
        modifier = Modifier
            .height(36.dp)
            .wrapContentWidth()
    ) {
        TextButton(onClick = onClick, modifier = Modifier.padding(horizontal = 12.dp, vertical = 0.dp)) {
            Text(
                text = text,
                color = if (selected) Color.White else Color(0xFF001F3F),
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
fun LanguageSwitch(languageViewModel: LanguageViewModel, modifier: Modifier = Modifier) {
    val locale by languageViewModel.locale.collectAsState()
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        LanguageToggleButton(
            text = "EN",
            selected = locale == Locale.ENGLISH,
            onClick = { languageViewModel.onLanguageChange(Locale.ENGLISH) }
        )
        Spacer(modifier = Modifier.width(8.dp))
        LanguageToggleButton(
            text = "हिं",
            selected = locale.language == "hi",
            onClick = { languageViewModel.onLanguageChange(Locale.forLanguageTag("hi")) }
        )
    }
}
