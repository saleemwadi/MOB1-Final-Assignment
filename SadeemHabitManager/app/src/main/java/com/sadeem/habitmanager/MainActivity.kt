package com.sadeem.habitmanager

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.sadeem.habitmanager.databinding.ActivityMainBinding
import com.sadeem.habitmanager.ui.DashboardFragment
import com.sadeem.habitmanager.ui.HabitListFragment
import com.sadeem.habitmanager.ui.SettingsFragment

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> switch(HabitListFragment())
                R.id.nav_dashboard -> switch(DashboardFragment())
                R.id.nav_settings -> switch(SettingsFragment())
            }
            true
        }
        // default
        binding.bottomNav.selectedItemId = R.id.nav_home
    }

    private fun switch(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
}
