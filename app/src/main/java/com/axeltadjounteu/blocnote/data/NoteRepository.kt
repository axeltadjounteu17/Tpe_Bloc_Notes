package com.axeltadjounteu.blocnote.data

import android.content.Context
import android.content.SharedPreferences
import com.axeltadjounteu.blocnote.model.Note
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.util.UUID
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class NoteRepository private constructor(private val context: Context) {

    companion object {
        @Volatile private var INSTANCE: NoteRepository? = null
        private const val PREFS_NAME = "notes_prefs"
        private const val NOTES_KEY = "notes"

        fun getInstance(context: Context): NoteRepository {
            return INSTANCE
                    ?: synchronized(this) {
                        INSTANCE
                                ?: NoteRepository(context.applicationContext).also { INSTANCE = it }
                    }
        }
    }

    private val sharedPreferences: SharedPreferences =
            context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    private val gson = Gson()

    private val _notes = MutableStateFlow<List<Note>>(loadNotes())


    val notes: StateFlow<List<Note>> = _notes.asStateFlow()

    private fun loadNotes(): List<Note> {
        val notesJson = sharedPreferences.getString(NOTES_KEY, null)
        return if (notesJson != null) {
            try {
                val type = object : TypeToken<List<Note>>() {}.type
                gson.fromJson(notesJson, type)
            } catch (e: Exception) {
                emptyList()
            }
        } else {
            // Add some dummy data for first launch
            listOf(
                    Note(
                            id = UUID.randomUUID().toString(),
                            title = "Bienvenue dans Bloc Note! 📝",
                            content =
                                    "Ceci est votre première note. Vous pouvez la modifier ou la supprimer. Toutes vos notes sont maintenant sauvegardées automatiquement!",
                            timestamp = System.currentTimeMillis()
                    )
            )
        }
    }

    private fun saveNotes() {
        val notesJson = gson.toJson(_notes.value)
        sharedPreferences.edit().putString(NOTES_KEY, notesJson).apply()
    }

    fun addNote(title: String, content: String, isFavorite: Boolean = false) {
        val newNote =
                Note(
                        id = UUID.randomUUID().toString(),
                        title = title,
                        content = content,
                        timestamp = System.currentTimeMillis(),
                        isFavorite = isFavorite
                )
        _notes.update { currentNotes -> listOf(newNote) + currentNotes }
        saveNotes()
    }

    fun updateNote(id: String, title: String, content: String, isFavorite: Boolean) {
        _notes.update { currentNotes ->
            currentNotes.map { note ->
                if (note.id == id) {
                    note.copy(
                            title = title,
                            content = content,
                            timestamp = System.currentTimeMillis(),
                            isFavorite = isFavorite
                    )
                } else {
                    note
                }
            }
        }
        saveNotes()
    }

    fun toggleFavorite(id: String) {
        _notes.update { currentNotes ->
            currentNotes.map { note ->
                if (note.id == id) {
                    note.copy(isFavorite = !note.isFavorite)
                } else {
                    note
                }
            }
        }
        saveNotes()
    }

    fun deleteNote(id: String) {
        _notes.update { currentNotes -> currentNotes.filter { it.id != id } }
        saveNotes()
    }

    fun getNote(id: String): Note? {
        return _notes.value.find { it.id == id }
    }
}
