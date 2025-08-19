package com.example.whispr.presentation.edit

import android.Manifest
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.whispr.domain.model.Todo
import com.example.whispr.domain.usecase.AddTodoUseCase
import com.example.whispr.domain.usecase.GetTodoByIdUseCase
import com.example.whispr.domain.usecase.UpdateTodoUseCase
import com.example.whispr.voice.VoiceRecognizerManager
import com.example.whispr.voice.VoiceResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class EditUiState(
    val id: Long? = null,
    val title: String = "",
    val description: String = "",
    val isListening: Boolean = false,
    val voiceHint: String? = null,
    val permissionNeeded: String? = null
)

@HiltViewModel
class AddEditTodoViewModel @Inject constructor(
    private val addTodo: AddTodoUseCase,
    private val updateTodo: UpdateTodoUseCase,
    private val getTodoById: GetTodoByIdUseCase,
    private val voice: VoiceRecognizerManager,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _state = MutableStateFlow(EditUiState())
    val state = _state.asStateFlow()

    init {
        val id = savedStateHandle.get<Long>("todoId") ?: -1L
        if (id > 0) {
            viewModelScope.launch {
                val item = getTodoById(id)
                if (item != null) {
                    _state.update {
                        it.copy(
                            id = item.id,
                            title = item.title,
                            description = item.description
                        )
                    }
                }
            }
        }
    }

    fun onTitleChange(v: String) {
        _state.update { it.copy(title = v) }
    }

    fun onDescriptionChange(v: String) {
        _state.update { it.copy(description = v) }
    }

    fun startVoiceForTitle(hasAudioPermission: Boolean) {
        if (!hasAudioPermission) {
            _state.update { it.copy(permissionNeeded = Manifest.permission.RECORD_AUDIO) }
            return
        }
        _state.update { it.copy(permissionNeeded = null) }

        viewModelScope.launch {
            voice.listenOnce().collect { res ->
                when (res) {
                    is VoiceResult.Listening -> _state.update {
                        it.copy(
                            isListening = true,
                            voiceHint = "Listening…"
                        )
                    }

                    is VoiceResult.Partial -> _state.update { it.copy(voiceHint = res.text) }
                    is VoiceResult.Final -> _state.update {
                        it.copy(
                            isListening = false,
                            voiceHint = null,
                            title = if (it.title.isBlank()) res.text else it.title + " " + res.text
                        )
                    }

                    is VoiceResult.Error -> _state.update {
                        it.copy(
                            isListening = false,
                            voiceHint = res.message
                        )
                    }

                    else -> {}
                }
            }
        }
    }

    fun save() = viewModelScope.launch {
        val s = state.value
        val todo = Todo(
            id = s.id ?: 0L,
            title = s.title.trim(),
            description = s.description.trim()
        )
        if (todo.title.isNotBlank()) {
            if (s.id == null) addTodo(todo) else updateTodo(todo)
        }
    }
}