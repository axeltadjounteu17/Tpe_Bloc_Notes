package com.axeltadjounteu.blocnote.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.axeltadjounteu.blocnote.ui.components.SuperNoteTopBar

@Composable
fun TermsOfServiceScreen(navigateUp: () -> Unit) {
    Scaffold(
        topBar = {
            SuperNoteTopBar(title = "Conditions d'utilisation", canNavigateBack = true, navigateUp = navigateUp)
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Text(
                text = "Conditions d'Utilisation",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Dernière mise à jour : 16 Janvier 2026",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "En utilisant l'application Bloc Note, vous acceptez les conditions suivantes :",
                style = MaterialTheme.typography.bodyMedium
            )
            Spacer(modifier = Modifier.height(16.dp))
            SectionTitle("1. Utilisation de l'application")
            Text(
                text = "Bloc Note est fourni gratuitement pour un usage personnel. Vous ne devez pas utiliser cette application pour des activités illégales.",
                style = MaterialTheme.typography.bodyMedium
            )
            Spacer(modifier = Modifier.height(16.dp))
            SectionTitle("2. Responsabilité")
            Text(
                text = "Nous ne sommes pas responsables de la perte de données due à une panne matérielle ou logicielle. Il est recommandé de sauvegarder vos notes importantes par d'autres moyens.",
                style = MaterialTheme.typography.bodyMedium
            )
            Spacer(modifier = Modifier.height(16.dp))
            SectionTitle("3. Modifications")
            Text(
                text = "Nous nous réservons le droit de modifier ces conditions à tout moment. Les modifications seront effectives dès leur publication dans l'application.",
                style = MaterialTheme.typography.bodyMedium
            )
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = "Merci d'utiliser Bloc Note !",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
private fun SectionTitle(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(vertical = 8.dp)
    )
}
