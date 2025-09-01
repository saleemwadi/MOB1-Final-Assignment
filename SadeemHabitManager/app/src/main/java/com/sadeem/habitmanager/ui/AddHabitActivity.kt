package com.sadeem.habitmanager.ui

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.sadeem.habitmanager.data.Habit
import com.sadeem.habitmanager.data.HabitRepository
import com.sadeem.habitmanager.databinding.ActivityAddHabitBinding

class AddHabitActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddHabitBinding
    private val repo by lazy { HabitRepository(this) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddHabitBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSave.setOnClickListener {
            val name = binding.inputName.text.toString().trim()
            val freq = binding.inputFrequency.text.toString().trim()
            if (name.isEmpty()) {
                Toast.makeText(this, "Please enter habit name", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            repo.insert(Habit(name = name, frequency = freq))
            Toast.makeText(this, "Saved", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
