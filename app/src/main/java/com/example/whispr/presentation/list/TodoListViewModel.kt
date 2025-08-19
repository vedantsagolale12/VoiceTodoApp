package com.example.whispr.presentation.list

import android.Manifest
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.whispr.domain.model.Todo
import com.example.whispr.domain.usecase.AddTodoUseCase
import com.example.whispr.domain.usecase.DeleteTodoUseCase
import com.example.whispr.domain.usecase.GetTodosUseCase
import com.example.whispr.domain.usecase.UpdateTodoUseCase
import com.example.whispr.voice.VoiceRecognizerManager
import com.example.whispr.voice.VoiceResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject


data class ListUiState(
    val todos: List<Todo> = emptyList(),
    val isListening: Boolean = false,
    val voiceHint: String? = null,
    val permissionNeeded: String? = null
)


@HiltViewModel
class TodoListViewModel @Inject constructor(
    private val getTodos: GetTodosUseCase,
    private val addTodo: AddTodoUseCase,
    private val updateTodo: UpdateTodoUseCase,
    private val deleteTodo: DeleteTodoUseCase,
    private val voice: VoiceRecognizerManager
) : ViewModel() {

    private val _state = MutableStateFlow(ListUiState())
    val state: StateFlow<ListUiState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            getTodos().collect { list ->
                _state.update { it.copy(todos = list) }
            }
        }
    }

    fun toggleDone(todo: Todo) = viewModelScope.launch {
        updateTodo(todo.copy(isDone = !todo.isDone))
    }

    fun delete(id: Long) = viewModelScope.launch { deleteTodo(id) }

    fun voiceQuickAdd(hasAudioPermission: Boolean) {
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
                    is VoiceResult.Final -> {
                        _state.update {
                            it.copy(
                                isListening = false,
                                voiceHint = "Adding: ${res.text}"
                            )
                        }
                        if (res.text.isNotBlank()) addTodo(Todo(title = res.text.trim()))
                        _state.update { it.copy(voiceHint = null) }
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
}