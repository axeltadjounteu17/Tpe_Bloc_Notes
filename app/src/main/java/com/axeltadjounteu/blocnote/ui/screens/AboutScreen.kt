package com.axeltadjounteu.blocnote.ui.screens

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForwardIos
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.axeltadjounteu.blocnote.ui.components.SuperNoteTopBar

@Composable
fun AboutScreen(
    navigateUp: () -> Unit,
    onPrivacyPolicyClick: () -> Unit = {},
    onTermsOfServiceClick: () -> Unit = {}
) {
    val context = LocalContext.current

    Scaffold(
            topBar = {
                SuperNoteTopBar(title = "À propos", canNavigateBack = true, navigateUp = navigateUp)
            },
            containerColor = MaterialTheme.colorScheme.background
    ) { paddingValues ->
        Column(
                modifier =
                        Modifier.fillMaxSize()
                                .padding(paddingValues)
                                .background(MaterialTheme.colorScheme.background)
                                .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(32.dp))

            // App Logo Placeholder
            Box(
                    modifier =
                            Modifier.size(100.dp)
                                    .background(
                                            MaterialTheme.colorScheme.primary,
                                            RoundedCornerShape(24.dp)
                                    ),
                    contentAlignment = Alignment.Center
            ) {
                Icon(
                        imageVector = Icons.Default.Edit,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onPrimary,
                        modifier = Modifier.size(48.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                    text = "Bloc Note",
                    color = MaterialTheme.colorScheme.onSurface,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
            )

            Text(
                    text = "Version 1.0.0",
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                    fontSize = 16.sp
            )

            Spacer(modifier = Modifier.height(48.dp))

            AboutItem(
                    text = "Politique de confidentialité",
                    onClick = onPrivacyPolicyClick
            )
            AboutItem(
                text = "Conditions d'utilisation", 
                onClick = onTermsOfServiceClick
            )
            AboutItem(text = "Crédits & Licences", onClick = { showCredits(context) })
            AboutItem(text = "Noter l'application", onClick = { rateApp(context) })

            Spacer(modifier = Modifier.weight(1f))

            Text(
                    text = "© 2025 Bloc Note. Tous droits réservés.",
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                    fontSize = 12.sp,
                    modifier = Modifier.padding(bottom = 16.dp)
            )
        }
    }
}

@Composable
fun AboutItem(text: String, onClick: () -> Unit = {}) {
    Card(
            modifier =
                    Modifier.fillMaxWidth().padding(vertical = 4.dp).clickable(onClick = onClick),
            colors = CardDefaults.cardColors(containerColor = Color.Transparent)
    ) {
        Row(
                modifier = Modifier.padding(16.dp).fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = text, color = MaterialTheme.colorScheme.onSurface, fontSize = 16.sp)
            Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForwardIos,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                    modifier = Modifier.size(16.dp)
            )
        }
        // Divider
        Box(
                modifier =
                        Modifier.fillMaxWidth()
                                .height(1.dp)
                                .background(MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f))
        )
    }
}

private fun openPrivacyPolicy(context: Context) {
    Toast.makeText(context, "Ouverture de la politique de confidentialité...", Toast.LENGTH_SHORT)
            .show()
    // Vous pouvez remplacer cette URL par votre propre politique de confidentialité
    val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.example.com/privacy"))
    context.startActivity(intent)
}

private fun openTermsOfService(context: Context) {
    Toast.makeText(context, "Ouverture des conditions d'utilisation...", Toast.LENGTH_SHORT).show()
    // Vous pouvez remplacer cette URL par vos propres conditions d'utilisation
    val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.example.com/terms"))
    context.startActivity(intent)
}

private fun showCredits(context: Context) {
    Toast.makeText(
                    context,
                    "Crédits & Licences\n\nDéveloppé avec Jetpack Compose\nIcônes: Material Icons",
                    Toast.LENGTH_LONG
            )
            .show()
}

private fun rateApp(context: Context) {
    try {
        val intent =
                Intent(Intent.ACTION_VIEW, Uri.parse("market://details?id=${context.packageName}"))
        context.startActivity(intent)
    } catch (e: Exception) {
        Toast.makeText(context, "Impossible d'ouvrir le Play Store", Toast.LENGTH_SHORT).show()
    }
}
