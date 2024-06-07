package com.example.androidprojectstructure.data.source.remote.requestbuilder


import javax.inject.Inject

class RequestBuilder @Inject constructor() {

    /*fun registration(uiState: RegistrationUiState): HashMap<String, RequestBody> {
        val map: HashMap<String, RequestBody> = hashMapOf()
        uiState.apply {
            map["first_name"] = firstName.replaceFirstChar { it.uppercase() }.toRequestBody("multipart/form-data".toMediaTypeOrNull())
            map["last_name"] = lastName.replaceFirstChar { it.uppercase() }.toRequestBody("multipart/form-data".toMediaTypeOrNull())
            map["email"] = emailAddress.toRequestBody("multipart/form-data".toMediaTypeOrNull())
            map["skill_level"] = skillLevel?.first.toString().toRequestBody("multipart/form-data".toMediaTypeOrNull())
            map["home_court"] = homeCourts.joinToString(", ") { it.first.toString() }.toRequestBody("multipart/form-data".toMediaTypeOrNull())
        }
        return map
    }*/

}