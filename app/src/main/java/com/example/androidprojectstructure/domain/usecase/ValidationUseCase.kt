package com.example.androidprojectstructure.domain.usecase

import android.util.Patterns
import com.gameon.mobile.app.utils.obj.DateTimeUtils
import javax.inject.Inject

class ValidationUseCase @Inject constructor() {

    fun firstNameValidation(firstName: String): ValidationResult {
        return ValidationResult(
            isSuccess = firstName.isNotBlank(),
            errorMsg = if (firstName.isBlank()) "Please, provide your first name" else null
        )
    }

    fun lastNameValidation(lastName: String): ValidationResult {
        return ValidationResult(
            isSuccess = lastName.isNotBlank(),
            errorMsg = if (lastName.isBlank()) "Please, provide your last name" else null
        )
    }

    fun emailValidation(emailAddress: String): ValidationResult {
        val isEmailMatched = Patterns.EMAIL_ADDRESS.matcher(emailAddress).matches()
        return ValidationResult(
            isSuccess = isEmailMatched,
            errorMsg = if (emailAddress.isBlank()) "Please, provide your email address"
            else if (!isEmailMatched) "*invalid email address" else null
        )
    }

    fun skillLevelValidation(skillLevel: Pair<Int, String>?): ValidationResult {
        return ValidationResult(
            isSuccess = skillLevel != null,
            errorMsg = if (skillLevel == null) "Please, select skill level" else null
        )
    }

    fun homeCourtValidation(homeCourt: List<Pair<Int, String>>): ValidationResult {
        return ValidationResult(
            isSuccess = homeCourt.isNotEmpty(),
            errorMsg = if (homeCourt.isEmpty()) "Please, select home court" else null
        )
    }

    fun otpValidation(otp: String): ValidationResult {
        return ValidationResult(
            isSuccess = (otp.isNotBlank() && otp.length == 4),
            errorMsg = if (otp.isBlank()) "Please, provide OTP"
            else if (otp.length < 4) "Require 4 digits" else null
        )
    }

    fun isListEqual(list1: List<Pair<Int, String>>, list2: List<Pair<Int, String>>): ValidationResult {
        return ValidationResult(
            isSuccess = list1 == list2,
            errorMsg = if (list1 == list2) "Selection was not changed" else null
        )
    }

    fun blankStringValidator(value: String, message: String = "*required"): ValidationResult {
        val isNotEmpty = value.trim().isNotEmpty()
        return ValidationResult(
            isSuccess = isNotEmpty,
            errorMsg = if (isNotEmpty) null else message
        )
    }

    fun createMatchDateTimeValidation(
        date: String,
        time: String,
    ): ValidationResult {
        val dateTimeMillis = DateTimeUtils.stringDateTimeToMillis(date, time)
        val isTrue = DateTimeUtils.timeGreaterThanCurrent(dateTimeMillis, 3600000)
        return ValidationResult(
            isSuccess = isTrue,
            errorMsg = if (isTrue) null else "Selected time must be 1 hour ahead of current"
        )
    }

    fun leaveMatchValidation(dateTime: Long): ValidationResult {
        val isValid = DateTimeUtils.utcToLocalTimeStamp(dateTime * 1000) > System.currentTimeMillis().plus(7200000)
        return ValidationResult(isSuccess = isValid, errorMsg = if (isValid) null else "You can't leave this match")
    }


    fun pairedListValidator(list: List<Pair<Int, String>>, message: String = "*required"): ValidationResult {
        return ValidationResult(
            isSuccess = list.isNotEmpty(),
            errorMsg = if (list.isNotEmpty()) null else message
        )
    }

    fun courtIdValidator(id: Int?): ValidationResult {
        val isCourtIdNotNull = id != null
        return ValidationResult(
            isSuccess = isCourtIdNotNull,
            errorMsg = if (isCourtIdNotNull) null else "*required"
        )
    }

}

data class ValidationResult(
    val isSuccess: Boolean = false,
    val errorMsg: String? = null
)