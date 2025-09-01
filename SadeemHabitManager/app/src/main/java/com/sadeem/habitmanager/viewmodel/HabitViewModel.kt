package com.sadeem.habitmanager.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import com.sadeem.habitmanager.data.Habit
import com.sadeem.habitmanager.data.HabitRepository

class HabitViewModel(app: Application) : AndroidViewModel(app) {
    private val repo = HabitRepository(app)
    val habits: LiveData<List<Habit>> = repo.habits
}
