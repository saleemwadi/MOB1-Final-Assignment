package com.sadeem.habitmanager.data

import android.content.Context
import androidx.lifecycle.LiveData
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class HabitRepository(context: Context) {
    private val dao = AppDatabase.get(context).habitDao()
    val habits: LiveData<List<Habit>> = dao.getAll()

    fun insert(habit: Habit) {
        CoroutineScope(Dispatchers.IO).launch {
            dao.insert(habit)
        }
    }
}
