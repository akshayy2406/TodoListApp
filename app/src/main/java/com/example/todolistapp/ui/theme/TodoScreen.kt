package com.example.todolistapp.ui.theme

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.todolistapp.R
import com.example.todolistapp.models.TaskDataModel
import com.example.todolistapp.models.TaskStatus
import com.example.todolistapp.viewmodel.TodoViewModel

@Composable
fun TodoScreen(viewModel: TodoViewModel) {
	TodoScreenUi(
		list = viewModel.task,
		onAdd = { viewModel.addTask(it) },
		onDelete = { viewModel.removeTask(it) },
		onUpdateStatus = { task, status -> viewModel.updateStatus(task, status) }
	)
}

@Composable
private fun TodoScreenUi(
	list: List<TaskDataModel>,
	onAdd: (String) -> Unit,
	onDelete: (TaskDataModel) -> Unit,
	onUpdateStatus: (TaskDataModel, TaskStatus) -> Unit
) {
	var inputText by rememberSaveable { mutableStateOf("") }
	Column(
		modifier = Modifier
			.fillMaxSize()
			.windowInsetsPadding(WindowInsets.statusBars)
			.padding(16.dp),
		verticalArrangement = Arrangement.spacedBy(12.dp)
	) {
		Text(
			text = "Todo List",
			style = MaterialTheme.typography.headlineSmall
		)

		OutlinedTextField(
			value = inputText,
			onValueChange = { inputText = it },
			modifier = Modifier.fillMaxWidth(),
			label = { Text("Add a task") },
			singleLine = true
		)

		Button(
			enabled = inputText.isNotBlank(),
			onClick = {
				onAdd(inputText.trim())
				inputText = ""
			},
			modifier = Modifier.fillMaxWidth()
		) {
			Text(text = "Add")
		}

		if (list.isEmpty()) {
			Text(
				text = "No tasks yet",
				style = MaterialTheme.typography.bodyMedium,
				color = MaterialTheme.colorScheme.onSurfaceVariant
			)
		}

		LazyColumn(
			verticalArrangement = Arrangement.spacedBy(10.dp),
			modifier = Modifier.fillMaxSize()
		) {
			items(list, key = { it.id }) { task ->
				TodoCard(
					task,
					onDelete = {
						onDelete(task)
					},
					onUpdateStatus = { status ->
						onUpdateStatus(task, status)
					}
				)
			}
		}
	}
}

@Composable
fun TodoCard(task: TaskDataModel?, onDelete: () -> Unit, onUpdateStatus: (TaskStatus) -> Unit) {
	if (task == null) {
		return
	}

	var statusMenuExpanded by remember { mutableStateOf(false) }

	Card(
		modifier = Modifier.fillMaxWidth(),
		colors = CardDefaults.cardColors(
			containerColor = MaterialTheme.colorScheme.surface
		),
		elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
	) {
		Column(
			modifier = Modifier.padding(12.dp),
			verticalArrangement = Arrangement.spacedBy(8.dp)
		) {
			Text(
				text = task.title,
				style = MaterialTheme.typography.titleLarge,
				textDecoration = if (task.status == TaskStatus.COMPLETED) {
					TextDecoration.LineThrough
				} else {
					null
				},
				maxLines = 2,
				color = when (task.status) {
					TaskStatus.NOT_STARTED -> Color.Red
					TaskStatus.STARTED -> Color.Blue
					TaskStatus.COMPLETED -> Color.Green
				},
				overflow = TextOverflow.Ellipsis
			)

			Text(
				text = when (task.status) {
					TaskStatus.NOT_STARTED -> "Not started"
					TaskStatus.STARTED -> "In progress"
					TaskStatus.COMPLETED -> "Completed"
				},
				style = MaterialTheme.typography.bodyMedium,
				color = MaterialTheme.colorScheme.onSurfaceVariant
			)

			Spacer(modifier = Modifier.height(4.dp))

			Row(
				modifier = Modifier.fillMaxWidth(),
				horizontalArrangement = Arrangement.spacedBy(10.dp),
				verticalAlignment = Alignment.CenterVertically
			) {
				Box(
					modifier = Modifier.weight(1f)
				) {
					Button(
						onClick = { statusMenuExpanded = true },
						modifier = Modifier.fillMaxWidth()
					) {
						Text(text = "Update status")
					}

					DropdownMenu(
						expanded = statusMenuExpanded,
						onDismissRequest = { statusMenuExpanded = false }
					) {
						DropdownMenuItem(
							text = { Text("Not started") },
							onClick = {
								statusMenuExpanded = false
								onUpdateStatus(TaskStatus.NOT_STARTED)
							}
						)
						DropdownMenuItem(
							text = { Text("In progress") },
							onClick = {
								statusMenuExpanded = false
								onUpdateStatus(TaskStatus.STARTED)
							}
						)
						DropdownMenuItem(
							text = { Text("Completed") },
							onClick = {
								statusMenuExpanded = false
								onUpdateStatus(TaskStatus.COMPLETED)
							}
						)
					}
				}

				IconButton(
					onClick = { onDelete.invoke() }
				) {
					Icon(
						painter = painterResource(id = R.drawable.outline_delete_24),
						contentDescription = "Delete task"
					)
				}
			}
		}
	}
}

@Preview(showBackground = true)
@Composable
private fun TodoScreenPreview() {
	TodoScreenUi(
		list = listOf(
			TaskDataModel(title = "Buy milk"),
			TaskDataModel(title = "Buy milk"),
			TaskDataModel(title = "Buy milk"),
		),
		onAdd = {},
		onDelete = {},
		onUpdateStatus = { _, _ -> }
	)
}

@Preview
@Composable
private fun TodoCardPreview() {
	TodoCard(
		task = TaskDataModel(id = 1, title = "Buy milk"),
		onDelete = {},
		onUpdateStatus = {}
	)
}