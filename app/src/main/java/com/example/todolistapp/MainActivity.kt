package com.example.todolistapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.example.todolistapp.ui.theme.TodoListAppTheme
import com.example.todolistapp.ui.theme.TodoScreen
import com.example.todolistapp.viewmodel.TodoViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
	override fun onCreate(savedInstanceState: Bundle?) {
		super.onCreate(savedInstanceState)
		enableEdgeToEdge()
		setContent {
			TodoListAppTheme {
				val viewModel: TodoViewModel by viewModels()
				TodoScreen(viewModel)
			}
		}
	}
}
