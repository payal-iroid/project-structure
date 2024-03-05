package com.example.androidprojectstructure.ux.container.edit

import androidx.navigation.NamedNavArgument
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.example.androidprojectstructure.model.domain.type.ProfileType
import com.example.androidprojectstructure.navigation.NavComposeRoute
import com.example.androidprojectstructure.navigation.NavRoute
import com.example.androidprojectstructure.navigation.NavRouteDefinition
import com.example.androidprojectstructure.navigation.asNavRoute
import com.example.androidprojectstructure.navigation.asNavRouteDefinition
import com.example.androidprojectstructure.utils.RouteUtil

object EditProfileRoute : NavComposeRoute() {
    private const val ROUTE_BASE = "edit"
    override val routeDefinition: NavRouteDefinition = "$ROUTE_BASE/${RouteUtil.defineArg(Arg.PROFILE_TYPE)}/${RouteUtil.defineArg(Arg.PROFILE_ID)}".asNavRouteDefinition()

    fun createRoute(profileType: ProfileType, profileID: Int): NavRoute {
        return "$ROUTE_BASE/$profileType/$profileID".asNavRoute()
    }

    override fun getArguments(): List<NamedNavArgument> {
        return listOf(
            navArgument(Arg.PROFILE_TYPE) {
                type = NavType.EnumType(ProfileType::class.java)
                defaultValue = ProfileType.FULL_PROFILE
            },
            navArgument(Arg.PROFILE_ID){
                type = NavType.IntType
                defaultValue = 0
            }
        )
    }

    object Arg {
        const val PROFILE_TYPE = "profileType"
        const val PROFILE_ID = "profileId"
    }
}