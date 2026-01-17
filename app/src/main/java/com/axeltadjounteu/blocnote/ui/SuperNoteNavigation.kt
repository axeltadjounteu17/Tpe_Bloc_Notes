package com.axeltadjounteu.blocnote.ui

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.axeltadjounteu.blocnote.ui.screens.AboutScreen
import com.axeltadjounteu.blocnote.ui.screens.EditNoteScreen
import com.axeltadjounteu.blocnote.ui.screens.HomeScreen
import com.axeltadjounteu.blocnote.ui.screens.SettingsScreen
import com.axeltadjounteu.blocnote.ui.screens.PrivacyPolicyScreen
import com.axeltadjounteu.blocnote.ui.screens.TermsOfServiceScreen

@Composable
fun SuperNoteNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            HomeScreen(
                    onNoteClick = { noteId -> navController.navigate("edit_note/$noteId") },
                    onAddNoteClick = { navController.navigate("edit_note/new") },
                    onSettingsClick = { navController.navigate("settings") },
                    onAboutClick = { navController.navigate("about") }
            )
        }

        composable(
                route = "edit_note/{noteId}",
                arguments = listOf(navArgument("noteId") { type = NavType.StringType })
        ) { backStackEntry ->
            val noteId = backStackEntry.arguments?.getString("noteId")
            // Treat "new" as null for creating a new note
            val actualNoteId = if (noteId == "new") null else noteId

            EditNoteScreen(noteId = actualNoteId, navigateUp = { navController.navigateUp() })
        }

        composable("settings") { SettingsScreen(navigateUp = { navController.navigateUp() }) }

        composable("about") { 
            AboutScreen(
                navigateUp = { navController.navigateUp() },
                onPrivacyPolicyClick = { navController.navigate("privacy_policy") },
                onTermsOfServiceClick = { navController.navigate("terms_of_service") }
            ) 
        }

        composable("privacy_policy") { PrivacyPolicyScreen(navigateUp = { navController.navigateUp() }) }

        composable("terms_of_service") { TermsOfServiceScreen(navigateUp = { navController.navigateUp() }) }
    }
}
