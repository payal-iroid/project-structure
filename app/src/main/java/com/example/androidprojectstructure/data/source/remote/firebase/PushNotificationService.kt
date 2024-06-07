package com.example.androidprojectstructure.data.source.remote.firebase

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.media.RingtoneManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.TaskStackBuilder
import androidx.core.net.toUri
import com.example.androidprojectstructure.R
import com.example.androidprojectstructure.activity.MainActivity
import com.example.androidprojectstructure.data.source.remote.ApiService
import com.example.androidprojectstructure.domain.model.PushNotification
import com.example.androidprojectstructure.navigation.MainScreen
import com.example.androidprojectstructure.utils.alias.string
import com.example.androidprojectstructure.utils.obj.AppUtils
import com.example.androidprojectstructure.utils.obj.Constants
import com.example.androidprojectstructure.utils.obj.Constants.APP_URI
import com.gameon.mobile.app.utils.extractNumberFromStringPattern
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

class FireBaseMessageService : FirebaseMessagingService() {

    @Inject
    lateinit var apiService: ApiService

    override fun onMessageReceived(remoteMessage: RemoteMessage) {
        remoteMessage.notification?.let {
            it.body?.let { body ->
                sendNotification(body, remoteMessage.data)
            }
        }
        Timber.d("onMessageReceived Message Type: ${remoteMessage.messageType}")
    }

    override fun onNewToken(token: String) {
        Timber.d("onNewToken: $token")
        //todo: addon code we can remove it if cause problem
        CoroutineScope(Dispatchers.IO).launch {
            val data = PushNotification(
                deviceId = AppUtils.getDeviceId(this@FireBaseMessageService),
                deviceType = Constants.PushNotification.DEVICE_TYPE,
                token = token
            )
            //apiService.pushFcmToken(data)
        }
    }




    /**
     * Notification Builder
     */
    private fun sendNotification(messageBody: String, data: MutableMap<String, String>) {

        Timber.d("Send Notification: $messageBody and ${data["match_id"]}")


        val msgType = data["type"]?.toInt()

        val requestCode = System.currentTimeMillis().toInt()

        val flag = PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT

        val intent = Intent(this, MainActivity::class.java)

        val pendingIntent = PendingIntent.getActivity(
            this,
            requestCode,
            intent,
            flag,
        )

        val clickIntent = Intent(
            Intent.ACTION_VIEW,
            "$APP_URI/${MainScreen.MyGame.route}".toUri(),
            this,
            MainActivity::class.java
        )

        val clickPendingIntent: PendingIntent? = TaskStackBuilder.create(this).run {
            addNextIntentWithParentStack(clickIntent)
            getPendingIntent(requestCode, flag)
        }

        //val intentChooser = if (msgType == 1) pendingIntent else pendingIntent
        //original todo delete it if not required
        val intentChooser = if (msgType == 1) clickPendingIntent else pendingIntent

        val channelId = baseContext.packageName + "App"

        val defaultSoundUri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION)

        val notificationBuilder = NotificationCompat.Builder(this, channelId)
            .setSmallIcon(R.mipmap.ic_launcher_round)
            .setContentTitle(getString(string.app_name))
            .setContentText(messageBody)
            .setAutoCancel(true)
            .setPriority(NotificationCompat.PRIORITY_MAX)
            .setVibrate(longArrayOf(1000, 1000, 1000, 1000, 1000))
            .setSound(defaultSoundUri)
            .setContentIntent(intentChooser)

        val notificationManager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        // Since android Oreo notification channel is needed.
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                "Default",
                NotificationManager.IMPORTANCE_HIGH,
            )
            channel.description = this.getString(string.app_name)
            channel.enableLights(true)
            channel.enableVibration(true)
            channel.setShowBadge(true) //todo addOn
            notificationManager.createNotificationChannel(channel)
        }

        val notificationId = 0
        notificationManager.notify(notificationId, notificationBuilder.build())

    }

}