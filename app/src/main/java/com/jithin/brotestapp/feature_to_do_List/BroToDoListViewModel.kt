package com.jithin.brotestapp.feature_to_do_List

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow


/*
 * --------------------------------------------------------------------------
 * File: BroToDoListViewModel.dart
 * Developer: <Jithin/Jude>
 * Created: 03/12/26
 * Copyright © 2026. All rights reserved.
 * --------------------------------------------------------------------------
 */

class BroToDoListViewModel(
    savedStateHandle: SavedStateHandle,
): ViewModel() {
    private val _toDoList = savedStateHandle.getMutableStateFlow("", listOf<ToDoEntity>())
    val toDoList = _toDoList.asStateFlow()

    fun addToDo(task: String) {
        val id = System.currentTimeMillis().toString()
        val todo = ToDoEntity(
            id = id,
            task = task,
            isCompleted = false
        )
        _toDoList.value = listOf(todo) + _toDoList.value
    }

    fun deleteToDoById(id: String) {
        _toDoList.value = _toDoList.value.filter { it.id != id }
    }

    fun updateToDoCompletionStatus(id: String, isCompleted: Boolean) {
        _toDoList.value = _toDoList.value.map {
            if (it.id == id) it.copy(isCompleted = isCompleted) else it
        }
    }
}