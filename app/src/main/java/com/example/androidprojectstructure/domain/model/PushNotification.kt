package com.example.androidprojectstructure.domain.model


import com.google.gson.annotations.SerializedName

data class PushNotification(
    @SerializedName("device_id")
    val deviceId: String = "",
    @SerializedName("device_type")
    val deviceType: String = "",
    @SerializedName("token")
    val token: String = ""
)