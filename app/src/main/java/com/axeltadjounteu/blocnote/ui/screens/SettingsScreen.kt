package com.axeltadjounteu.blocnote.ui.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.axeltadjounteu.blocnote.ui.components.SuperNoteTopBar
import com.axeltadjounteu.blocnote.ui.viewmodel.SettingsViewModel

@Composable
fun SettingsScreen(navigateUp: () -> Unit) {
        val context = LocalContext.current
        val viewModel: SettingsViewModel = viewModel()

        val selectedTheme by viewModel.theme.collectAsState()
        val selectedTextSize by viewModel.textSize.collectAsState()
        val selectedSortBy by viewModel.sortBy.collectAsState()
        val showPreview by viewModel.showPreview.collectAsState()
        val autoBackup by viewModel.autoBackup.collectAsState()

        var showThemeDialog by remember { mutableStateOf(false) }
        var showTextSizeDialog by remember { mutableStateOf(false) }
        var showSortDialog by remember { mutableStateOf(false) }

        Scaffold(
                topBar = {
                        SuperNoteTopBar(
                                title = "Préférences",
                                canNavigateBack = true,
                                navigateUp = navigateUp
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
                        SectionHeader("APPARENCE")
                        SettingsItem(
                                title = "Thème",
                                subtitle = selectedTheme,
                                icon = null,
                                onClick = { showThemeDialog = true }
                        )
                        SettingsItem(
                                title = "Taille du texte",
                                subtitle = selectedTextSize,
                                icon = null,
                                onClick = { showTextSizeDialog = true }
                        )

                        Spacer(modifier = Modifier.height(24.dp))

                        SectionHeader("GESTION DES NOTES")
                        SettingsItem(
                                title = "Trier par",
                                subtitle = selectedSortBy,
                                icon = null,
                                onClick = { showSortDialog = true }
                        )
                        SettingsToggleItem(
                                title = "Aperçu du contenu",
                                subtitle =
                                        if (showPreview) "Afficher les premières lignes"
                                        else "Masquer les premières lignes",
                                checked = showPreview,
                                onCheckedChange = { viewModel.setShowPreview(it) }
                        )

                        Spacer(modifier = Modifier.height(24.dp))

                        SectionHeader("DONNÉES")
                        SettingsToggleItem(
                                title = "Sauvegarde automatique",
                                subtitle = if (autoBackup) "Activée" else "Désactivée",
                                checked = autoBackup,
                                onCheckedChange = { viewModel.setAutoBackup(it) }
                        )
                        SettingsItem(
                                title = "Exporter les notes",
                                subtitle = "Sauvegarder vos notes dans un fichier",
                                icon = null,
                                onClick = {
                                        Toast.makeText(
                                                        context,
                                                        "Fonctionnalité d'export à venir...",
                                                        Toast.LENGTH_SHORT
                                                )
                                                .show()
                                }
                        )
                }
        }

        // Dialogs
        if (showThemeDialog) {
                SelectionDialog(
                        title = "Choisir le thème",
                        options = listOf("Système par défaut", "Clair", "Sombre"),
                        selectedOption = selectedTheme,
                        onOptionSelected = { viewModel.setTheme(it) },
                        onDismiss = { showThemeDialog = false }
                )
        }

        if (showTextSizeDialog) {
                SelectionDialog(
                        title = "Taille du texte",
                        options = listOf("Petite", "Normale", "Grande", "Très grande"),
                        selectedOption = selectedTextSize,
                        onOptionSelected = { viewModel.setTextSize(it) },
                        onDismiss = { showTextSizeDialog = false }
                )
        }

        if (showSortDialog) {
                SelectionDialog(
                        title = "Trier par",
                        options =
                                listOf(
                                        "Date de modification",
                                        "Date de création",
                                        "Titre (A-Z)",
                                        "Titre (Z-A)"
                                ),
                        selectedOption = selectedSortBy,
                        onOptionSelected = { viewModel.setSortBy(it) },
                        onDismiss = { showSortDialog = false }
                )
        }
}

@Composable
fun SectionHeader(text: String) {
        Text(
                text = text,
                color = MaterialTheme.colorScheme.primary,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 8.dp)
        )
}

@Composable
fun SettingsItem(title: String, subtitle: String, icon: Int?, onClick: () -> Unit = {}) {
        Card(
                modifier =
                        Modifier.fillMaxWidth()
                                .padding(vertical = 4.dp)
                                .clickable(onClick = onClick),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
                Row(
                        modifier = Modifier.padding(16.dp).fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                ) {
                        // Icon placeholder if needed
                        if (icon != null) {
                                // Icon(...)
                                Spacer(modifier = Modifier.size(16.dp))
                        }

                        Column {
                                Text(
                                        text = title,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        fontSize = 16.sp
                                )
                                Text(
                                        text = subtitle,
                                        color =
                                                MaterialTheme.colorScheme.onSurface.copy(
                                                        alpha = 0.6f
                                                ),
                                        fontSize = 14.sp
                                )
                        }
                }
        }
}

@Composable
fun SettingsToggleItem(
        title: String,
        subtitle: String,
        checked: Boolean,
        onCheckedChange: (Boolean) -> Unit
) {
        Card(
                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
                Row(
                        modifier = Modifier.padding(16.dp).fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                ) {
                        Column(modifier = Modifier.weight(1f)) {
                                Text(
                                        text = title,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        fontSize = 16.sp
                                )
                                Text(
                                        text = subtitle,
                                        color =
                                                MaterialTheme.colorScheme.onSurface.copy(
                                                        alpha = 0.6f
                                                ),
                                        fontSize = 14.sp
                                )
                        }
                        Switch(
                                checked = checked,
                                onCheckedChange = onCheckedChange,
                                colors =
                                        SwitchDefaults.colors(
                                                checkedThumbColor =
                                                        MaterialTheme.colorScheme.onPrimary,
                                                checkedTrackColor =
                                                        MaterialTheme.colorScheme.primary,
                                                uncheckedThumbColor =
                                                        MaterialTheme.colorScheme.onSurface.copy(
                                                                alpha = 0.6f
                                                        ),
                                                uncheckedTrackColor =
                                                        MaterialTheme.colorScheme.background
                                        )
                        )
                }
        }
}

@Composable
fun SelectionDialog(
        title: String,
        options: List<String>,
        selectedOption: String,
        onOptionSelected: (String) -> Unit,
        onDismiss: () -> Unit
) {
        AlertDialog(
                onDismissRequest = onDismiss,
                title = {
                        Text(
                                text = title,
                                color = MaterialTheme.colorScheme.onSurface,
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold
                        )
                },
                text = {
                        Column {
                                options.forEach { option ->
                                    val fontSize = when(option) {
                                        "Petite" -> 12.sp
                                        "Normale" -> 16.sp
                                        "Grande" -> 20.sp
                                        "Très grande" -> 24.sp
                                        else -> 16.sp
                                    }
                                    
                                    Row(
                                            modifier =
                                                    Modifier.fillMaxWidth()
                                                            .clickable {
                                                                    onOptionSelected(option)
                                                                    onDismiss()
                                                            }
                                                            .padding(vertical = 12.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                    ) {
                                            RadioButton(
                                                    selected = option == selectedOption,
                                                    onClick = {
                                                            onOptionSelected(option)
                                                            onDismiss()
                                                    },
                                                    colors =
                                                            RadioButtonDefaults.colors(
                                                                    selectedColor =
                                                                            MaterialTheme
                                                                                    .colorScheme
                                                                                    .primary,
                                                                    unselectedColor =
                                                                            MaterialTheme
                                                                                    .colorScheme
                                                                                    .onSurface
                                                                                    .copy(
                                                                                            alpha =
                                                                                                    0.6f
                                                                                    )
                                                            )
                                            )
                                            Column(modifier = Modifier.padding(start = 8.dp)) {
                                                Text(
                                                        text = option,
                                                        color = MaterialTheme.colorScheme.onSurface,
                                                        fontSize = 16.sp
                                                )
                                                if (title == "Taille du texte") {
                                                    Text(
                                                        text = "Aperçu du texte",
                                                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                                                        fontSize = fontSize
                                                    )
                                                }
                                            }
                                    }
                                }
                        }
                },
                confirmButton = {
                        TextButton(onClick = onDismiss) {
                                Text("Annuler", color = MaterialTheme.colorScheme.primary)
                        }
                },
                containerColor = MaterialTheme.colorScheme.surface
        )
}
