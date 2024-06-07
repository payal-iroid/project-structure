package com.example.androidprojectstructure.domain.model

import com.gameon.mobile.app.utils.obj.DateTimeUtils
import com.gameon.mobile.app.utils.obj.DateTimeUtils.timestampToDateTime
import com.gameon.mobile.app.utils.obj.DateTimeUtils.utcToLocalTimeStamp
import com.google.gson.annotations.SerializedName

data class Chat(
    @SerializedName("message")
    val message: String = "",
    @SerializedName("type")
    val type: Int = 0,
    @SerializedName("userId")
    val userId: Int = 0,
    @SerializedName("gameId")
    val gameId: Int = 0,
    @SerializedName("roomId")
    val roomId: String = "",
    @SerializedName("chatId")
    val chatId: Int = 0,
    @SerializedName("created_at")
    val createdAt: Long = 0,
    @SerializedName("username")
    val username: String = "",
    @SerializedName("is_message")
    val isFromMe: Boolean = false,
    @SerializedName("match_id")
    val matchId: Int = 0
) {

    val localTimeStamp get() = utcToLocalTimeStamp(createdAt * 1000)

    val time
        get() = timestampToDateTime(
            timestamp = localTimeStamp,
            pattern = DateTimeUtils.DateFormats.hhmma.label
        )

    val author get() = if (isFromMe) "You" else username

}