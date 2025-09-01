package com.sadeem.habitmanager.ui.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.sadeem.habitmanager.data.Habit
import com.sadeem.habitmanager.databinding.ItemHabitBinding

class HabitAdapter : ListAdapter<Habit, HabitAdapter.Holder>(Diff) {

    object Diff : DiffUtil.ItemCallback<Habit>() {
        override fun areItemsTheSame(oldItem: Habit, newItem: Habit) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Habit, newItem: Habit) = oldItem == newItem
    }

    inner class Holder(private val b: ItemHabitBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(item: Habit) {
            b.title.text = item.name
            b.subtitle.text = item.frequency ?: "Daily"
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
        val inf = LayoutInflater.from(parent.context)
        val b = ItemHabitBinding.inflate(inf, parent, false)
        return Holder(b)
    }

    override fun onBindViewHolder(holder: Holder, position: Int) = holder.bind(getItem(position))
}
