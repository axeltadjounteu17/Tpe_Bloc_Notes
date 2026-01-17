package com.axeltadjounteu.blocnote.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material3.IconButton
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.axeltadjounteu.blocnote.model.Note
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun NoteItem(
        note: Note,
        showPreview: Boolean = true,
        onNoteClick: (String) -> Unit,
        onToggleFavorite: (String) -> Unit
) {
        Card(
                modifier =
                        Modifier.fillMaxWidth().padding(vertical = 8.dp).clickable {
                                onNoteClick(note.id)
                        },
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
                Row(
                        modifier = Modifier.padding(16.dp).fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                ) {
                        // Icon placeholder based on title content for visual variety (mock logic)
                        val icon =
                                when {
                                        note.title.contains("projet", ignoreCase = true) ->
                                                Icons.Default.Lightbulb
                                        note.title.contains("courses", ignoreCase = true) ->
                                                Icons.Default.ShoppingCart
                                        else -> Icons.Default.Groups
                                }

                        Box(
                                modifier =
                                        Modifier.size(48.dp)
                                                .clip(CircleShape)
                                                .background(
                                                        MaterialTheme.colorScheme.surface.copy(
                                                                alpha = 0.5f
                                                        )
                                                ), // Darker circle background
                                contentAlignment = Alignment.Center
                        ) {
                                Icon(
                                        imageVector = icon,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(24.dp)
                                )
                        }

                        Spacer(modifier = Modifier.size(16.dp))

                        Column(modifier = Modifier.weight(1f)) {
                                Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                        Text(
                                                text = note.title,
                                                style =
                                                        MaterialTheme.typography.titleMedium.copy(
                                                                fontWeight = FontWeight.Bold,
                                                                fontSize = 16.sp
                                                        ),
                                                color = MaterialTheme.colorScheme.onSurface
                                        )

                                        Text(
                                                text = formatDate(note.timestamp),
                                                style = MaterialTheme.typography.bodySmall,
                                                color =
                                                        MaterialTheme.colorScheme.onSurface.copy(
                                                                alpha = 0.6f
                                                        )
                                        )
                                }

                                if (showPreview && note.content.isNotEmpty()) {
                                        Spacer(modifier = Modifier.height(4.dp))

                                        Text(
                                                text = note.content,
                                                style = MaterialTheme.typography.bodyMedium,
                                                color =
                                                        MaterialTheme.colorScheme.onSurface.copy(
                                                                alpha = 0.6f
                                                        ),
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                        )
                                }
                        }

                        IconButton(onClick = { onToggleFavorite(note.id) }) {
                                Icon(
                                        imageVector =
                                                if (note.isFavorite) Icons.Default.Star
                                                else Icons.Default.StarBorder,
                                        contentDescription =
                                                if (note.isFavorite)
                                                        "Retirer des favoris"
                                                else "Ajouter aux favoris",
                                        tint =
                                                if (note.isFavorite)
                                                        MaterialTheme.colorScheme.primary
                                                else
                                                        MaterialTheme.colorScheme
                                                                .onSurface
                                                                .copy(alpha = 0.6f)
                                )
                        }
                }
        }
}

private fun formatDate(timestamp: Long): String {
    val date = Date(timestamp)
    val now = Date()
    val sdfDay = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
    
    val dateStr = sdfDay.format(date)
    val nowStr = sdfDay.format(now)
    
    val cal = java.util.Calendar.getInstance()
    cal.add(java.util.Calendar.DAY_OF_YEAR, -1)
    val yesterdayStr = sdfDay.format(cal.time)

    return when (dateStr) {
        nowStr -> "Aujourd'hui"
        yesterdayStr -> "Hier"
        else -> dateStr
    }
}
