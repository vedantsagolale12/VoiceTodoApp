package com.example.whispr.presentation.navigation


import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.whispr.presentation.edit.AddEditTodoScreen
import com.example.whispr.presentation.edit.AddEditTodoViewModel
import com.example.whispr.presentation.list.TodoListScreen
import com.example.whispr.presentation.list.TodoListViewModel


object Routes {
    const val LIST = "list"
    const val EDIT = "edit?todoId={todoId}"
}

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()
    NavHost(navController, startDestination = Routes.LIST) {
        composable(Routes.LIST) {
            val vm: TodoListViewModel = hiltViewModel()
            val state by vm.state.collectAsState()
            TodoListScreen(
                state = state,
                onToggleDone = vm::toggleDone,
                onDelete = vm::delete,
                onAddClicked = { navController.navigate("edit?todoId=-1") },
                onEdit = { id -> navController.navigate("edit?todoId=$id") },
                onVoiceAdd = vm::voiceQuickAdd
            )
        }
        composable(
            route = "edit?todoId={todoId}",
            arguments = listOf(navArgument("todoId") {
                type = NavType.LongType; defaultValue = -1L
            })
        ) { backStackEntry ->
            val vm: AddEditTodoViewModel = hiltViewModel()
            val state by vm.state.collectAsState()

            AddEditTodoScreen(
                state = state,
                onTitleChange = vm::onTitleChange,
                onDescriptionChange = vm::onDescriptionChange,
                onSave = {
                    vm.save()
                    navController.popBackStack()
                },
                onMicClick = vm::startVoiceForTitle
            )
        }
    }
}
