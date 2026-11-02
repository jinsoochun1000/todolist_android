package com.tkinfo.todolist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.tkinfo.todolist.ui.TodoScreen
import com.tkinfo.todolist.ui.TodoViewModel
import com.tkinfo.todolist.ui.TodoViewModelFactory
import com.tkinfo.todolist.ui.theme.TodolistTheme

class MainActivity : ComponentActivity() {

    private val viewModel: TodoViewModel by viewModels {
        TodoViewModelFactory(application)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TodolistTheme {
                TodoScreen(viewModel = viewModel)
            }
        }
    }
}
