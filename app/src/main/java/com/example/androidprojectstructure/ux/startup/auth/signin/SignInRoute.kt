package com.example.androidprojectstructure.ux.startup.auth.signin

import androidx.navigation.NamedNavArgument
import com.example.androidprojectstructure.navigation.NavComposeRoute
import com.example.androidprojectstructure.navigation.NavRoute
import com.example.androidprojectstructure.navigation.NavRouteDefinition
import com.example.androidprojectstructure.navigation.asNavRoute
import com.example.androidprojectstructure.navigation.asNavRouteDefinition

object SignInRoute : NavComposeRoute(){
    private const val ROUTE_BASE = "signin"
    override val routeDefinition: NavRouteDefinition = ROUTE_BASE.asNavRouteDefinition()

    fun createRoute() : NavRoute{
       return ROUTE_BASE.asNavRoute()
    }

    override fun getArguments(): List<NamedNavArgument> {
        return emptyList()
    }
}