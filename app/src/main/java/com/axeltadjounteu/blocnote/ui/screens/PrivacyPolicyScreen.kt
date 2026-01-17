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
fun PrivacyPolicyScreen(navigateUp: () -> Unit) {
    Scaffold(
        topBar = {
            SuperNoteTopBar(title = "Politique de confidentialité", canNavigateBack = true, navigateUp = navigateUp)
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
                text = "Politique de Confidentialité",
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
                text = "Votre confidentialité est importante pour nous. Cette politique explique comment nous traitons vos données dans l'application Bloc Note.",
                style = MaterialTheme.typography.bodyMedium
            )
            Spacer(modifier = Modifier.height(16.dp))
            SectionTitle("1. Collecte des données")
            Text(
                text = "Bloc Note est une application locale. Vos notes sont stockées uniquement sur votre appareil. Nous ne collectons, ne stockons ni ne partageons vos notes sur des serveurs externes.",
                style = MaterialTheme.typography.bodyMedium
            )
            Spacer(modifier = Modifier.height(16.dp))
            SectionTitle("2. Permissions")
            Text(
                text = "L'application peut demander l'accès au stockage pour sauvegarder vos notes, mais aucune donnée personnelle n'est extraite de votre appareil.",
                style = MaterialTheme.typography.bodyMedium
            )
            Spacer(modifier = Modifier.height(16.dp))
            SectionTitle("3. Sécurité")
            Text(
                text = "Nous nous efforçons de protéger vos données cellulaires, mais n'oubliez pas qu'aucune méthode de stockage électronique n'est sûre à 100%.",
                style = MaterialTheme.typography.bodyMedium
            )
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = "Pour toute question, contactez-nous à support@blocnote.com",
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
