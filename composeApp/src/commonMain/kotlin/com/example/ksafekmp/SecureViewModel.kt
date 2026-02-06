package com.example.ksafekmp

import androidx.lifecycle.ViewModel
import eu.anifantakis.lib.ksafe.KSafe
import eu.anifantakis.lib.ksafe.compose.mutableStateOf

class SecureViewModel(
    kSafe: KSafe
) : ViewModel() {

    var counter by kSafe.mutableStateOf(0)
        private set

    var userProfile by kSafe.mutableStateOf(
        UserProfile(
            email = "",
            password = ""
        )
    )
        private set

    fun incrementCounter() {
        counter++
    }

    fun updateProfile(email: String, password: String) {
        userProfile = UserProfile(
            email = email,
            password = password
        )
    }
}