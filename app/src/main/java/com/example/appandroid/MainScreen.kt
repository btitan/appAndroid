package com.example.appandroid

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.appandroid.model.Note
import com.example.appandroid.vm.NoteViewModel

@Composable
fun MainScreen(vm: NoteViewModel) {
    val notes by vm.notes.collectAsStateWithLifecycle()
    var input by remember { mutableStateOf("") }

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        OutlinedTextField(
            value = input,
            onValueChange = { input = it },
            label = { Text("Nueva nota") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(8.dp))
        Button(onClick = { vm.addNote(input); input = "" }) {
            Text("Agregar")
        }
        Spacer(Modifier.height(16.dp))
        LazyColumn {
            items(notes, key = { it.id }) { note ->
                NoteItem(note = note, onDelete = { vm.removeNote(note.id) })
            }
        }
    }
}

@Composable
fun NoteItem(note: Note, onDelete: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(note.text, modifier = Modifier.weight(1f))
        TextButton(onClick = onDelete) { Text("Eliminar") }
    }
}
