package com.example.myenglishapp.di.fb

import com.example.myenglishapp.utils.Constants
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore
import javax.inject.Inject

class FirebaseInstance @Inject constructor() {
    private val legendCollection = FirebaseFirestore.getInstance().collection(Constants.FIRE_STORE_LEGEND_COLLECTION)
    fun getFireStoreLegendCollection() = legendCollection

    private val userCollection = FirebaseFirestore.getInstance().collection(Constants.FIRE_STORE_USER_COLLECTION)
    fun getFireStoreUserCollection() = userCollection

    private val auth: FirebaseAuth = Firebase.auth
    fun getAuth() = auth
}