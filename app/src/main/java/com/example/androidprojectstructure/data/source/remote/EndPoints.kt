package com.example.androidprojectstructure.data.source.remote



object EndPoints {

    object Auth {
        const val VERIFY_OTP = "verify-otp"
        const val REGISTER = "register"
        const val SEND_OTP = "send-otp"
        const val LOGOUT = "account-logout"
    }


    object Main {
        const val DELETE_ACCOUNT = "account-delete"
        const val MATCH_LIST = "match-list"
        const val MATCH_JOIN = "match-join"
        const val PROFILE = "profile"
        const val EDIT_PROFILE = "edit-profile"
        const val FAVORITE_PLAYER_LIST = "favorite-player-list"
        const val COURTS_SUGGEST = "courts-suggest"
        const val FAVORITE_PLAYER = "my-favorite-player"
        const val CREATE_MATCH = "match-create"
        const val CREATE_FAV_PLAYER = "create-favorite-player"
        const val REGISTER_FOR_PUSH = "register-for-push"
        const val NOTIFICATION_LIST = "notification-list"
        const val GROUP_CHAT = "match/group/chats"
        const val PRIVACY_POLICY = "privacy-policy"
    }

}