package com.axeltadjounteu.blocnote.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontWeight

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SuperNoteTopBar(
        title: String,
        canNavigateBack: Boolean,
        navigateUp: () -> Unit,
        actions: @Composable () -> Unit = {},
        customTitle: @Composable (() -> Unit)? = null
) {
        CenterAlignedTopAppBar(
                title = {
                        if (customTitle != null) {
                                customTitle()
                        } else {
                                Text(
                                        text = title,
                                        style =
                                                MaterialTheme.typography.titleLarge.copy(
                                                        fontWeight = FontWeight.Bold
                                                ),
                                        color = MaterialTheme.colorScheme.onBackground
                                )
                        }
                },
                colors =
                        TopAppBarDefaults.centerAlignedTopAppBarColors(
                                containerColor = MaterialTheme.colorScheme.background,
                                navigationIconContentColor = MaterialTheme.colorScheme.onSurface,
                                actionIconContentColor = MaterialTheme.colorScheme.primary
                        ),
                navigationIcon = {
                        if (canNavigateBack) {
                                IconButton(onClick = navigateUp) {
                                        Icon(
                                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                                contentDescription = "Retour"
                                        )
                                }
                        }
                },
                actions = { actions() }
        )
}
