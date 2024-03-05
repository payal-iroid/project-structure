package com.example.androidprojectstructure.ux.container.edit

import co.touchlab.kermit.Logger
import com.example.androidprojectstructure.model.domain.type.ProfileType
import com.example.androidprojectstructure.model.repository.ProfileRepository
import com.example.androidprojectstructure.navigation.NavigationAction
import com.example.androidprojectstructure.utils.ext.stateInDefault
import kotlinx.coroutines.CoroutineScope
import javax.inject.Inject

class GetEditProfileUiStateUseCase
@Inject constructor(
    private val profileRepository: ProfileRepository
) {
    operator fun invoke(
        profileType: ProfileType,
        profileId: Int,
        coroutineScope: CoroutineScope,
        navigate: (NavigationAction) -> Unit,
    ): EditProfileUiState {

        return EditProfileUiState(
            profileIdFlow = profileRepository.getProfileId(profileId = profileId).stateInDefault(coroutineScope = coroutineScope, 0),
            editProfileTypeFlow = profileRepository.getSelectedProfileTypeFlow(profileType = profileType).stateInDefault(coroutineScope = coroutineScope, ""),
            onBackClick = { navigate(NavigationAction.Pop()) }
        )
    }
}