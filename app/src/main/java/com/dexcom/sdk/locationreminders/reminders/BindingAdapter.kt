package com.dexcom.sdk.locationreminders.reminders

import androidx.databinding.BindingAdapter
import androidx.recyclerview.widget.RecyclerView
import com.dexcom.sdk.locationreminders.reminder.Reminder

class BindingAdapter {




    @BindingAdapter("listData")
    fun bindRecyclerView(recyclerView: RecyclerView, data: List<Reminder>?) {
        val adapter = recyclerView.adapter as RemindersAdapter
        adapter.submitList(data)
    }


}

