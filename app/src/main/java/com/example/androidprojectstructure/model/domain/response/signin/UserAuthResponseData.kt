package com.example.androidprojectstructure.model.domain.response.signin

import com.google.gson.annotations.SerializedName

data class UserAuthResponseData(
    @SerializedName("about_me") val about_me: String,
    @SerializedName("auth") val auth: Auth,
    @SerializedName("birthday") val birthday: String,
    @SerializedName("country") val country: String,
    @SerializedName("country_code") val country_code: String,
    @SerializedName("country_id") val country_id: Int,
    @SerializedName("country_name_code") val country_name_code: String,
    @SerializedName("drink_of_choice") val drink_of_choice: Any,
    @SerializedName("email") val email: String,
    @SerializedName("favorite_artists") val favorite_artists: Any,
    @SerializedName("favorite_djs") val favorite_djs: Any,
    @SerializedName("favorite_fetes") val favorite_fetes: Any,
    @SerializedName("favorite_soca_tunez") val favorite_soca_tunez: Any,
    @SerializedName("first_name") val first_name: String,
    @SerializedName("id") val id: Int,
    @SerializedName("identification_card") val identification_card: String,
    @SerializedName("instagram_link") val instagram_link: String,
    @SerializedName("is_private") val is_private: Int,
    @SerializedName("is_verified") val is_verified: Int,
    @SerializedName("last_name") val last_name: String,
    @SerializedName("latitude") val latitude: String,
    @SerializedName("location") val location: String,
    @SerializedName("longitude") val longitude: String,
    @SerializedName("phone") val phone: String,
    @SerializedName("pictures") val pictures: List<Any>,
    @SerializedName("profession") val profession: String,
    @SerializedName("profile") val profile: Any,
    @SerializedName("roles") val roles: Int,
    @SerializedName("tiktok_link") val tiktok_link: String,
    @SerializedName("titles") val titles: Any,
    @SerializedName("twitter_link") val twitter_link: String
)

data class Auth(
    @SerializedName("access_token") val access_token: String,
    @SerializedName("expires_in") val expires_in: Int,
    @SerializedName("refresh_token") val refresh_token: String,
    @SerializedName("token_type") val token_type: String
)