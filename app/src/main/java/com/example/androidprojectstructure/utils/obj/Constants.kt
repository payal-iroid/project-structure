package com.example.androidprojectstructure.utils.obj

object Constants {

    const val TAG = "GAME_ON_TAG"
    const val APP_TAG = "APP_TAG"
    const val APP_URI = "https://com.gameon.mobile.app"

    object Url {
        const val IROID_SOLUTION: String = "https://iroidsolutions.com"
    }

    object Socket {
        const val SOCKET_URL: String = "http://134.209.145.75:2525"
        const val UPDATE_STATUS_TO_ONLINE: String = "UpdateStatusToOnline"
        const val CREATE_ROOM = "createRoom"
        const val ROOM_CONNECTED = "roomConnected"
        const val SENDER_ID = "senderId"
        const val SENDER_NAME = "senderName"
        const val RECEIVER_ID = "receiverId"
        const val CHAT_TYPE = "chatType"
        const val ROOM_ID = "roomId"
        const val GET_ONLINE_STATUS = "getOnlineStatus"
        const val STATUS_ONLINE = "statusOnline"
        const val IS_ONLINE = "isOnline"
        const val SEND_MESSAGE = "sendMessage"
        const val NEW_MESSAGE = "newMessage"

        //for sending message
        const val MESSAGE = "message"
        const val MESSAGE_ID = "message_id"
        const val GROUP_ID = "groupId"
        const val MESSAGE_TYPE = "type" //1= Normal Message, 2=image, 3= Audio, 4=>Zoom, etc.
        const val CREATED_AT = "created_at"
        const val THUMBNAIL = "thumbnail"
        const val TYPE = "type"
        const val USER_ID = "userId"
        const val GAME_ID = "gameId"
        const val SECONDS = "seconds"
        const val START_URL_ZOOM = "startZoomLink"
    }

    object DataStore {
        const val PREFERENCE_NAME = "my_preference"
        const val ACCESS_TOKEN = "key_token"
        const val FCM_NOTIFICATION = "fcm-notification"
        const val ROOM_ID = "chat_room_id"
    }

    object Bundle {
        const val GAME_ID = "game_id"
        const val IS_ANY_JOINED = "is_any_joined"
    }

    enum class Type(val type: String) {
        HOME("1"), GAME_UPCOMING("2"), GAME_PAST("3")
    }

    object JoinMatch {
        enum class Type(val value: String) {
            JOIN("1"), DISCONNECT("2")
        }

        enum class Status(val value: String) {
            USER("1"), GUEST("2")
        }
    }

    object AppInfo {
        const val DIR_NAME = "GameOn"
        const val FILE_PREFIX_NAME = "GameOn_"
    }

    object Network {
        const val NF = "Network Failure"
        const val PER_PAGE = 20
        const val CACHES_SIZE = 100
    }

    object PushNotification {
        const val TOKEN = "token"
        const val DEVICE_TYPE = "android"
    }

}