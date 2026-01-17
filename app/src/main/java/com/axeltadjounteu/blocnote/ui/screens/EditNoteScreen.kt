package com.axeltadjounteu.blocnote.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.axeltadjounteu.blocnote.data.NoteRepository
import com.axeltadjounteu.blocnote.ui.components.SuperNoteTopBar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditNoteScreen(noteId: String?, navigateUp: () -> Unit) {
        val context = LocalContext.current
        val repository = NoteRepository.getInstance(context)

        var title by remember { mutableStateOf("") }
        var content by remember { mutableStateOf("") }
        var isFavorite by remember { mutableStateOf(false) }
        var showDeleteDialog by remember { mutableStateOf(false) }

        LaunchedEffect(noteId) {
                if (noteId != null) {
                        val note = repository.getNote(noteId)
                        if (note != null) {
                                title = note.title
                                content = note.content
                                isFavorite = note.isFavorite
                        }
                }
        }

        if (showDeleteDialog) {
                AlertDialog(
                        onDismissRequest = { showDeleteDialog = false },
                        title = {
                                Text(
                                        text = "Supprimer la note ?",
                                        color = MaterialTheme.colorScheme.onSurface
                                )
                        },
                        text = {
                                Text(
                                        text =
                                                "Cette action est irréversible. Voulez-vous vraiment supprimer cette note ?",
                                        color =
                                                MaterialTheme.colorScheme.onSurface.copy(
                                                        alpha = 0.6f
                                                )
                                )
                        },
                        containerColor = MaterialTheme.colorScheme.surface,
                        confirmButton = {
                                Button(
                                        onClick = {
                                                if (noteId != null) {
                                                        repository.deleteNote(noteId)
                                                }
                                                showDeleteDialog = false
                                                navigateUp()
                                        },
                                        colors =
                                                ButtonDefaults.buttonColors(
                                                        containerColor =
                                                                MaterialTheme.colorScheme.error
                                                )
                                ) { Text("Supprimer", color = MaterialTheme.colorScheme.onPrimary) }
                        },
                        dismissButton = {
                                TextButton(onClick = { showDeleteDialog = false }) {
                                        Text("Annuler", color = MaterialTheme.colorScheme.primary)
                                }
                        }
                )
        }

        Scaffold(
                topBar = {
                        SuperNoteTopBar(
                                title = if (noteId == null) "Nouvelle Note" else "Modifier la note",
                                canNavigateBack = true,
                                navigateUp = navigateUp,
                                actions = {
                                        IconButton(onClick = { isFavorite = !isFavorite }) {
                                                Icon(
                                                        imageVector =
                                                                if (isFavorite) Icons.Default.Star
                                                                else Icons.Default.StarBorder,
                                                        contentDescription =
                                                                if (isFavorite)
                                                                        "Retirer des favoris"
                                                                else "Ajouter aux favoris",
                                                        tint =
                                                                if (isFavorite)
                                                                        MaterialTheme.colorScheme.primary
                                                                else
                                                                        MaterialTheme.colorScheme
                                                                                .onSurface
                                                                                .copy(alpha = 0.6f)
                                                )
                                        }
                                        if (noteId != null) {
                                                IconButton(onClick = { showDeleteDialog = true }) {
                                                        Icon(
                                                                imageVector = Icons.Default.Delete,
                                                                contentDescription = "Supprimer",
                                                                tint =
                                                                        MaterialTheme.colorScheme
                                                                                .onSurface.copy(
                                                                                alpha = 0.6f
                                                                        )
                                                        )
                                                }
                                        }
                                        Button(
                                                onClick = {
                                                        if (noteId == null) {
                                                                repository.addNote(title, content, isFavorite)
                                                        } else {
                                                                repository.updateNote(
                                                                        noteId,
                                                                        title,
                                                                        content,
                                                                        isFavorite
                                                                )
                                                        }
                                                        navigateUp()
                                                },
                                                colors =
                                                        ButtonDefaults.buttonColors(
                                                                containerColor =
                                                                        MaterialTheme.colorScheme
                                                                                .primary
                                                        ),
                                                shape = MaterialTheme.shapes.small,
                                                modifier = Modifier.padding(end = 8.dp)
                                        ) {
                                                Icon(
                                                        imageVector = Icons.Default.Check,
                                                        contentDescription = null,
                                                        modifier = Modifier.padding(end = 4.dp)
                                                )
                                                Text("Sauvegarder")
                                        }
                                }
                        )
                },
                containerColor = MaterialTheme.colorScheme.background
        ) { paddingValues ->
                Column(
                        modifier =
                                Modifier.fillMaxSize()
                                        .padding(paddingValues)
                                        .background(MaterialTheme.colorScheme.background)
                                        .padding(16.dp)
                ) {
                        TextField(
                                value = title,
                                onValueChange = { title = it },
                                placeholder = {
                                        Text(
                                                "Titre",
                                                color =
                                                        MaterialTheme.colorScheme.onSurface.copy(
                                                                alpha = 0.6f
                                                        ),
                                                style =
                                                        MaterialTheme.typography.headlineMedium
                                                                .copy(fontWeight = FontWeight.Bold)
                                        )
                                },
                                textStyle =
                                        MaterialTheme.typography.headlineMedium.copy(
                                                color = MaterialTheme.colorScheme.onSurface,
                                                fontWeight = FontWeight.Bold
                                        ),
                                colors =
                                        TextFieldDefaults.colors(
                                                focusedContainerColor = Color.Transparent,
                                                unfocusedContainerColor = Color.Transparent,
                                                focusedIndicatorColor = Color.Transparent,
                                                unfocusedIndicatorColor = Color.Transparent,
                                                cursorColor = MaterialTheme.colorScheme.primary
                                        ),
                                modifier = Modifier.fillMaxWidth()
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                                text = "Dernière modification : Aujourd'hui", // Mock data
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                                style = MaterialTheme.typography.bodySmall,
                                modifier = Modifier.padding(start = 16.dp)
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        TextField(
                                value = content,
                                onValueChange = { content = it },
                                placeholder = {
                                        Text(
                                                "Commencez à écrire...",
                                                color =
                                                        MaterialTheme.colorScheme.onSurface.copy(
                                                                alpha = 0.6f
                                                        ),
                                                style = MaterialTheme.typography.bodyLarge
                                        )
                                },
                                textStyle =
                                        MaterialTheme.typography.bodyLarge.copy(
                                                color = MaterialTheme.colorScheme.onSurface
                                        ),
                                colors =
                                        TextFieldDefaults.colors(
                                                focusedContainerColor = Color.Transparent,
                                                unfocusedContainerColor = Color.Transparent,
                                                focusedIndicatorColor = Color.Transparent,
                                                unfocusedIndicatorColor = Color.Transparent,
                                                cursorColor = MaterialTheme.colorScheme.primary
                                        ),
                                modifier = Modifier.fillMaxWidth().weight(1f)
                        )
                }
        }
}
