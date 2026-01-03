package com.example.recipefinderapp_hobunleng.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.recipefinderapp_hobunleng.data.model.Area
import com.example.recipefinderapp_hobunleng.ui.theme.PrimaryOrange

@Composable
fun AreaCard(
    area: Area,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(
            containerColor = PrimaryOrange.copy(alpha = 0.1f)
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    color = getAreaColor(area.strArea).copy(alpha = 0.2f)
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "${getAreaEmoji(area.strArea)} ${area.strArea}",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold,
                color = Color.Black,
                modifier = Modifier.padding(8.dp)
            )
        }
    }
}

fun getAreaEmoji(area: String): String {
    return when (area) {
        "American" -> "🇺🇸"
        "British" -> "🇬🇧"
        "Canadian" -> "🇨🇦"
        "Chinese" -> "🇨🇳"
        "Croatian" -> "🇭🇷"
        "Dutch" -> "🇳🇱"
        "Egyptian" -> "🇪🇬"
        "Filipino" -> "🇵🇭"
        "French" -> "🇫🇷"
        "Greek" -> "🇬🇷"
        "Indian" -> "🇮🇳"
        "Irish" -> "🇮🇪"
        "Italian" -> "🇮🇹"
        "Jamaican" -> "🇯🇲"
        "Japanese" -> "🇯🇵"
        "Kenyan" -> "🇰🇪"
        "Malaysian" -> "🇲🇾"
        "Mexican" -> "🇲🇽"
        "Moroccan" -> "🇲🇦"
        "Polish" -> "🇵🇱"
        "Portuguese" -> "🇵🇹"
        "Russian" -> "🇷🇺"
        "Spanish" -> "🇪🇸"
        "Thai" -> "🇹🇭"
        "Tunisian" -> "🇹🇳"
        "Turkish" -> "🇹🇷"
        "Ukrainian" -> "🇺🇦"
        "Vietnamese" -> "🇻🇳"
        else -> "🍽️"
    }
}

fun getAreaColor(area: String): Color {
    val colors = listOf(
        Color(0xFFE57373),
        Color(0xFF81C784),
        Color(0xFF64B5F6),
        Color(0xFFFFD54F),
        Color(0xFFBA68C8),
        Color(0xFF4DB6AC),
        Color(0xFFFF8A65),
        Color(0xFFA1887F)
    )
    return colors[area.hashCode().mod(colors.size)]
}
