package com.example.androidprojectstructure

import android.app.Application
import android.content.Intent
import com.example.androidprojectstructure.ux.startup.StartupActivity
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class App : Application() {

    fun restartApp() {
        val intent = Intent(this, StartupActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK
        intent.putExtra("reset", true)
        startActivity(intent)
    }

    companion object {
        var instance: App? = null
            private set
    }
}
