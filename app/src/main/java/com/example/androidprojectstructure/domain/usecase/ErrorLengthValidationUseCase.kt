package com.example.androidprojectstructure.domain.usecase

import javax.inject.Inject

class ErrorLengthValidationUseCase @Inject constructor() {

    operator fun invoke(error: String?): String? {
        return if (error.isNullOrBlank()) null else if (error.length > 20) "Opps!, request failed." else error
    }

}