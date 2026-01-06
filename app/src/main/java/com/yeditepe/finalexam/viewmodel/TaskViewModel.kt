package com.yeditepe.finalexam.viewmodel

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.yeditepe.finalexam.api.TaskApi
import com.yeditepe.finalexam.model.Task


class TaskViewModel : ViewModel() {

    // TODO 1: Create a mutable state list of Task objects
    // Initially add at least 2 tasks
    val task = mutableStateOf(listOf(
        Task(1, "Task 1", false),
        Task(2, "Task 2", true)
    ))

    fun toggleTask(taskId: Int) {

        // TODO 2: Update isCompleted for the given task
        val updatedTasks = task.value.map {
            if (it.id == taskId) {
                it.copy(isCompleted = !it.isCompleted)
            } else {
                it
            }

        }}

    companion object

}
