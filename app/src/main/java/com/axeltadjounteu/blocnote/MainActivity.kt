package com.axeltadjounteu.blocnote

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.axeltadjounteu.blocnote.ui.SuperNoteNavigation
import com.axeltadjounteu.blocnote.ui.theme.SuperNoteTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { SuperNoteTheme { SuperNoteNavigation() } }
    }
}
