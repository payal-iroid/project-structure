package com.example.androidprojectstructure.domain.model


import com.google.gson.annotations.SerializedName

data class MatchList(
    @SerializedName("date_time")
    val dateTime: Long = 0L,
    @SerializedName("guest_players")
    val guestPlayers: String? = null,
    @SerializedName("home_court")
    val homeCourt: String = "",
    @SerializedName("id")
    val id: Int = 0,
    @SerializedName("invite_by")
    val inviteBy: String = "",
    @SerializedName("is_join")
    val isJoin: Boolean = false,
    @SerializedName("limit_full")
    val limitFull: Boolean = false,
    @SerializedName("name_of_participants")
    val nameOfParticipants: List<NameOfParticipant> = listOf(),
    @SerializedName("singles_doubles")
    val singlesDoubles: String = "",
    @SerializedName("skill_range_max")
    val skillRangeMax: String? = null,
    @SerializedName("skill_range_min")
    val skillRangeMin: String? = null,
    @SerializedName("is_owner")
    val isOwner: Boolean = false,
    @SerializedName("chat_count")
    val chatCount: Int = 0
) {

    data class NameOfParticipant(
        @SerializedName("first_name")
        val firstName: String? = null,
        @SerializedName("id")
        val id: Int = 0,
        @SerializedName("last_name")
        val lastName: String? = null
    ) {
        val nameOfParticipantFormat
            get() = "${firstName ?: ""} ${
                lastName?.get(0)?.uppercase() ?: ""
            }"
    }


}
