package com.eventmanagement

import android.app.Application
import com.eventmanagement.utils.SharedPreferencesManager

class EventManagementApp : Application() {
    
    companion object {
        lateinit var instance: EventManagementApp
            private set
    }
    
    override fun onCreate() {
        super.onCreate()
        instance = this
        // Initialize any global application setup here
    }
}
