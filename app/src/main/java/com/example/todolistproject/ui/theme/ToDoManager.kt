package com.example.todolistproject.ui.theme

class ToDoManager {
    private val _tasks = mutableListOf<String>()
    val tasks: List<String> get() = _tasks

    fun addTask(rawTask: String): Boolean {
        val task = rawTask.trim()
        return if (task.isNotBlank()) {
            _tasks.add(task)
            true
        } else {
            false
        }
    }

    fun removeTask(task: String): Boolean {
        return _tasks.remove(task)
    }

    fun clearAll() {
        _tasks.clear()
    }
}
