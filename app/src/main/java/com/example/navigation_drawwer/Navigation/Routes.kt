package com.example.navigation_drawwer.Navigation

import kotlinx.serialization.Serializable

sealed class Routes {
    @Serializable
    data object login : Routes()

    @Serializable
    data object home : Routes()

    @Serializable
    data object history : Routes()

    @Serializable
    data object emergency : Routes()

    @Serializable
    data object learn : Routes()
}
