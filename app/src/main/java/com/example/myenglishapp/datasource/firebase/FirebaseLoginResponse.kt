package com.example.myenglishapp.datasource.firebase

sealed class FirebaseLoginResponse {
    data object FirebaseSuccess : FirebaseLoginResponse()
    data class FirebaseError(val messageId: String) : FirebaseLoginResponse()
}