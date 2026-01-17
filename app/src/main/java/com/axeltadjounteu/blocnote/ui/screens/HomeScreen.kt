package com.axeltadjounteu.blocnote.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.axeltadjounteu.blocnote.data.NoteRepository
import com.axeltadjounteu.blocnote.ui.components.NoteItem
import com.axeltadjounteu.blocnote.ui.components.SuperNoteTopBar

@Composable
fun HomeScreen(
        onNoteClick: (String) -> Unit,
        onAddNoteClick: () -> Unit,
        onSettingsClick: () -> Unit,
        onAboutClick: () -> Unit
) {
        val context = LocalContext.current
        val repository = NoteRepository.getInstance(context)
        val notes by repository.notes.collectAsState()

        val preferencesManager = remember {
                com.axeltadjounteu.blocnote.data.PreferencesManager(context)
        }
        val sortBy by preferencesManager.sortByFlow.collectAsState(initial = "Date de modification")
        val showPreview by preferencesManager.showPreviewFlow.collectAsState(initial = true)

        var searchQuery by remember { mutableStateOf("") }
        var isSearchActive by remember { mutableStateOf(false) }

        val sortedNotes =
                remember(notes, sortBy, searchQuery) {
                        val filteredNotes =
                                if (searchQuery.isEmpty()) notes
                                else
                                        notes.filter {
                                                it.title.contains(searchQuery, ignoreCase = true) ||
                                                        it.content.contains(
                                                                searchQuery,
                                                                ignoreCase = true
                                                        )
                                        }

                        when (sortBy) {
                                "Date de modification" ->
                                        filteredNotes.sortedByDescending { it.timestamp }
                                "Date de création" ->
                                        filteredNotes.sortedBy {
                                                it.timestamp
                                        } // Assuming creation ~ timestamp for now, or add
                                // creationTime
                                "Titre (A-Z)" -> filteredNotes.sortedBy { it.title.lowercase() }
                                "Titre (Z-A)" ->
                                        filteredNotes.sortedByDescending { it.title.lowercase() }
                                else -> filteredNotes.sortedByDescending { it.timestamp }
                        }
                }

        Scaffold(
                topBar = {
                        SuperNoteTopBar(
                                title = "Mes Notes",
                                canNavigateBack = false,
                                navigateUp = {},
                                customTitle =
                                        if (isSearchActive) {
                                                @Composable
                                                {
                                                        TextField(
                                                                value = searchQuery,
                                                                onValueChange = {
                                                                        searchQuery = it
                                                                },
                                                                placeholder = {
                                                                        Text(
                                                                                "Rechercher...",
                                                                                color =
                                                                                        MaterialTheme.colorScheme.onSurface.copy(
                                                                                                alpha = 0.6f
                                                                                        )
                                                                    )
                                                                },
                                                                singleLine = true,
                                                                textStyle = MaterialTheme.typography.bodyLarge.copy(
                                                                    color = MaterialTheme.colorScheme.onSurface
                                                                ),
                                                                colors =
                                                                        TextFieldDefaults.colors(
                                                                                focusedContainerColor =
                                                                                        Color.Transparent,
                                                                                unfocusedContainerColor =
                                                                                        Color.Transparent,
                                                                                focusedIndicatorColor =
                                                                                        Color.Transparent,
                                                                                unfocusedIndicatorColor =
                                                                                        Color.Transparent,
                                                                                cursorColor =
                                                                                        MaterialTheme
                                                                                                .colorScheme
                                                                                                .primary
                                                                        ),
                                                                modifier = Modifier.fillMaxSize()
                                                        )
                                                }
                                        } else null,
                                actions = {
                                        if (isSearchActive) {
                                                IconButton(
                                                        onClick = {
                                                                if (searchQuery.isNotEmpty()) {
                                                                        searchQuery = ""
                                                                } else {
                                                                        isSearchActive = false
                                                                }
                                                        }
                                                ) {
                                                        Icon(
                                                                imageVector = Icons.Default.Close,
                                                                contentDescription =
                                                                        "Fermer la recherche",
                                                                tint =
                                                                        MaterialTheme.colorScheme
                                                                                .onSurface
                                                        )
                                                }
                                        } else {
                                                IconButton(onClick = { isSearchActive = true }) {
                                                        Icon(
                                                                imageVector = Icons.Default.Search,
                                                                contentDescription = "Rechercher",
                                                                tint =
                                                                        MaterialTheme.colorScheme
                                                                                .onSurface
                                                        )
                                                }
                                                IconButton(onClick = onSettingsClick) {
                                                        Icon(
                                                                imageVector =
                                                                        Icons.Default.Settings,
                                                                contentDescription = "Paramètres",
                                                                tint =
                                                                        MaterialTheme.colorScheme
                                                                                .onSurface
                                                        )
                                                }
                                                IconButton(onClick = onAboutClick) {
                                                        Icon(
                                                                imageVector = Icons.Default.Info,
                                                                contentDescription = "À propos",
                                                                tint =
                                                                        MaterialTheme.colorScheme
                                                                                .onSurface
                                                        )
                                                }
                                        }
                                }
                        )
                },
                floatingActionButton = {
                        FloatingActionButton(
                                onClick = onAddNoteClick,
                                containerColor = MaterialTheme.colorScheme.primary,
                                contentColor = MaterialTheme.colorScheme.onPrimary
                        ) {
                                Icon(
                                        imageVector = Icons.Default.Add,
                                        contentDescription = "Ajouter une note"
                                )
                        }
                },
                containerColor = MaterialTheme.colorScheme.background
        ) { paddingValues ->
                Box(
                        modifier =
                                Modifier.fillMaxSize()
                                        .padding(paddingValues)
                                        .background(MaterialTheme.colorScheme.background)
                ) {
                        LazyColumn(
                                contentPadding = PaddingValues(16.dp),
                                modifier = Modifier.fillMaxSize()
                        ) {
                                items(sortedNotes) { note ->
                                        NoteItem(
                                                note = note,
                                                showPreview = showPreview,
                                                onNoteClick = onNoteClick,
                                                onToggleFavorite = { id -> repository.toggleFavorite(id) }
                                        )
                                }
                        }
                }
        }
}
