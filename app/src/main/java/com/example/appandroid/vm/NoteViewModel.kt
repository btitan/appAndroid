package com.example.appandroid.vm



import androidx.lifecycle.ViewModel
import com.example.appandroid.model.Note
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import java.util.concurrent.atomic.AtomicLong

class NoteViewModel : ViewModel() {
    private val _notes = MutableStateFlow<List<Note>>(emptyList())
    val notes: StateFlow<List<Note>> = _notes

    private val seq = AtomicLong(0)

    fun addNote(text: String) {
        val clean = text.trim()
        if (clean.isEmpty()) return
        val newNote = Note(seq.incrementAndGet(), clean)
        _notes.update { it + newNote }
    }

    fun removeNote(id: Long) {
        _notes.update { it.filterNot { n -> n.id == id } }
    }
}
