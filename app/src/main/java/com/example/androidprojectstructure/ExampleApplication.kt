package com.example.androidprojectstructure

import android.app.Application
import android.content.Intent
import com.example.androidprojectstructure.activity.MainActivity
import com.example.androidprojectstructure.domain.manager.LocalManager
import com.example.androidprojectstructure.domain.model.UserData
import com.example.androidprojectstructure.utils.obj.AppUtils
import dagger.hilt.android.HiltAndroidApp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import timber.log.Timber
import java.io.IOException
import javax.inject.Inject
import kotlin.system.exitProcess


/**Change class name according to the project name*/
@HiltAndroidApp
class ExampleApplication : Application() {

    @Inject
    lateinit var localManager: LocalManager

    var deviceId: String? = null
        private set

    var userData: UserData? = null
        private set

    override fun onCreate() {
        super.onCreate()
        instance = this
        Timber.plant(Timber.DebugTree())
        refreshUserData()
        deviceId = AppUtils.getDeviceId(this)
    }

    companion object {
        var instance: ExampleApplication? = null
            private set
    }


    fun refreshUserData() {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val userDb = localManager.retrieveUserData()
                userData = userDb
            } catch (e: IOException) {
                Timber.e(e)
            }
        }
    }

    fun restartApp() {
        Intent(this, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or
                    Intent.FLAG_ACTIVITY_CLEAR_TASK or
                    Intent.FLAG_ACTIVITY_NEW_TASK
            putExtra("reset", true)
            startActivity(this)
            exitProcess(0)
        }
    }

    fun unAuthorizedAction() {
        CoroutineScope(Dispatchers.IO).launch {
            localManager.clearStorage()
            withContext(Dispatchers.Main) {
                restartApp()
            }
        }
    }

}
