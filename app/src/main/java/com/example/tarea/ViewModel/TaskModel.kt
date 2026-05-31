package com.example.tarea.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tarea.Data.Task
import com.example.tarea.Data.TaskDao
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class TaskViewModel(private val dao: TaskDao) : ViewModel() {
    val allTasks: Flow<List<Task>> = dao.getAllTasks()

    fun insertTask(title: String) {
        viewModelScope.launch {
            val task = Task(title = title)
            dao.insertTask(task)
        }
    }
}