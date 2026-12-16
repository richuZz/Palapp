package com.rinson.palapp

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

// Re-arms the daily reminder after the phone restarts.
class BootReceiver : BroadcastReceiver() {
    override fun onReceive(ctx: Context, intent: Intent) {
        ReminderScheduler.schedule(ctx)
    }
}
