package com.example.androidprojectstructure.ux.container.profile

import com.example.androidprojectstructure.model.domain.type.ProfileType
import com.example.androidprojectstructure.navigation.NavigationAction
import com.example.androidprojectstructure.ux.container.edit.EditProfileRoute
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import javax.inject.Inject

class GetProfileUiStateUseCase
@Inject constructor() {

    operator fun invoke(
        @Suppress("UnusedPrivateProperty")
        coroutineScope: CoroutineScope,
        navigate: (NavigationAction) -> Unit,
    ): ProfileUiState {

        val profileTypeFlow = MutableStateFlow<ProfileType?>(null)

        return ProfileUiState(
            profileTypeFlow = profileTypeFlow,
            dropDownProfileType = listOf(
                EditProfileTypeData(dropDownProfileType = ProfileType.FULL_PROFILE),
                EditProfileTypeData(dropDownProfileType = ProfileType.SOME_PART_OF_PROFILE)
            ),
            onTypeSelected = { profileTypeFlow.value = it },
            onBackClick = {
                navigate(NavigationAction.PopIntent) //here popIntent used for finish current activity.
            },
            onEditProfileClick = {
                navigateToEditProfileScreen(navigate = navigate, profileType = profileTypeFlow.value ?: ProfileType.FULL_PROFILE, profileId = 120)
            }
        )
    }
}

private fun navigateToEditProfileScreen(navigate: (NavigationAction) -> Unit, profileType: ProfileType, profileId: Int) {
    navigate(NavigationAction.Navigate(EditProfileRoute.createRoute(profileType = profileType, profileID = profileId)))
}

data class EditProfileTypeData(
    val dropDownProfileType: ProfileType
)