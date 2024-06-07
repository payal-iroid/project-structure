package com.example.androidprojectstructure.domain.model


import com.google.gson.annotations.SerializedName

data class UserData(
    @SerializedName("data")
    val data: Data
)

data class Auth(
    @SerializedName("access_token")
    val accessToken: String,
    @SerializedName("expires_in")
    val expiresIn: Int,
    @SerializedName("refresh_token")
    val refreshToken: String,
    @SerializedName("token_type")
    val tokenType: String
)

data class Data(
    @SerializedName("auth")
    val auth: Auth? = null,
    @SerializedName("user_id")
    val userId: Int,
    @SerializedName("first_name")
    val firstName: String,
    @SerializedName("profile")
    val profile: String? = null,
    @SerializedName("last_name")
    val lastName: String,
    @SerializedName("email")
    val email: String,
    @SerializedName("home_court")
    val homeCourt: List<HomeCourt>,
    @SerializedName("skill_level")
    val skillLevel: List<SkillLevel>,
)

data class HomeCourt(
    @SerializedName("home_court_id")
    val homeCourtId: Int = 0,
    @SerializedName("id")
    val id: Int = 0,
    @SerializedName("name")
    val name: String = ""
)

data class SkillLevel(
    @SerializedName("id")
    val id: Int = 0,
    @SerializedName("name")
    val name: String = "",
    @SerializedName("skill_level_id")
    val skillLevelId: Int = 0
)
