package com.example.myenglishapp.domain

import android.content.Context
import com.example.myenglishapp.R
import com.example.myenglishapp.datasource.ResponseStatus
import com.example.myenglishapp.datasource.StatusClass
import com.example.myenglishapp.datasource.firebase.FirebaseLoginResponse
import com.example.myenglishapp.datasource.makeNetWorkCall
import com.example.myenglishapp.di.fb.FirebaseInstance
import com.example.myenglishapp.domain.models.LegendModel
import com.example.myenglishapp.domain.models.ParagraphResponse
import com.example.myenglishapp.domain.models.UserModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.withContext
import javax.inject.Inject
import kotlin.coroutines.resume
import kotlin.coroutines.suspendCoroutine


interface FirebaseTask {
    suspend fun getLegends(): Flow<List<LegendModel>>

    suspend fun registerWithEmail(
        email: String,
        password: String,
        userName: String,
        userImage: String,
    ): ResponseStatus<FirebaseLoginResponse>

    suspend fun getLoginWithEmail(
        email: String,
        password: String,
    ): ResponseStatus<FirebaseLoginResponse>
}


class FirebaseRepository @Inject constructor(
    private val firebaseInstance: FirebaseInstance,
    @ApplicationContext private val context: Context,
) : FirebaseTask {


    override suspend fun getLegends(): Flow<List<LegendModel>> {
        return withContext(Dispatchers.IO) {
            val getLegendDeferred = async { getDeferredAsync() }
            val getLegendResponse = getLegendDeferred.await()
            getLegendResponse
        }
    }

    private fun getDeferredAsync(): Flow<List<LegendModel>> = callbackFlow {
        val legendCall = firebaseInstance.getFireStoreLegendCollection()
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }

                if (snapshot != null && !snapshot.isEmpty) {
                    val result = snapshot.documents.mapNotNull { doc ->
                        try {
                            LegendModel(
                                title = doc["title"] as? String ?: "",
                                image = doc["image"] as? String ?: "",
                                paragraphs = (doc.get("paragraphs") as? List<Map<String, Any>>)?.map {
                                    ParagraphResponse(
                                        body = it["body"] as? String ?: "",
                                        words = (it["words"] as? List<String>) ?: emptyList()
                                    )
                                } ?: emptyList())
                        } catch (e: Exception) {
                            null
                        }
                    }
                    trySend(result).isSuccess
                } else {
                    trySend(emptyList()).isSuccess
                }
            }
        awaitClose { legendCall.remove() }
    }

    //--------------------
    override suspend fun registerWithEmail(
        email: String,
        password: String,
        userName: String,
        userImage: String,
    ): ResponseStatus<FirebaseLoginResponse> {
        return withContext(Dispatchers.IO) {
            val registerDeferred = async { registerFirebase(email, password) }
            val registerResponse = registerDeferred.await()

            if (registerResponse.status is StatusClass.Success) {
                val saveUserDeferred = async { saveUserFirebase(userName, userImage) }
                val saveResponse = saveUserDeferred.await()
                saveResponse
            } else {
                registerResponse
            }

        }
    }

    private suspend fun registerFirebase(
        email: String,
        password: String,
    ): ResponseStatus<FirebaseLoginResponse> = makeNetWorkCall {
        val response = createRegister(email, password)
        response
    }

    private suspend fun saveUserFirebase(
        userName: String,
        userImage: String,
    ): ResponseStatus<FirebaseLoginResponse> = makeNetWorkCall {
        val response = saveUser(userName, userImage)
        response
    }

    private suspend fun createRegister(
        email: String,
        password: String,
    ): FirebaseLoginResponse =
        suspendCoroutine { continuation ->
            firebaseInstance.getAuth().createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener { task ->
                    val result =
                        if (task.isSuccessful) FirebaseLoginResponse.FirebaseSuccess else FirebaseLoginResponse.FirebaseError(
                            task.exception?.message ?: context.getString(R.string.unknow_error)
                        )
                    continuation.resume(result)
                }
        }

    private suspend fun saveUser(
        userName: String,
        userImage: String,
    ): FirebaseLoginResponse =
        suspendCoroutine { continuation ->
            val id = firebaseInstance.getAuth().currentUser?.uid
            val email = firebaseInstance.getAuth().currentUser?.email

            val user = UserModel(
                useId = id.toString(),
                email = email.toString(),
                userName = userName,
                userImage = userImage
            )
            firebaseInstance.getFireStoreUserCollection().add(user).addOnCompleteListener { task ->
                val result =
                    if (task.isSuccessful) {
                        FirebaseLoginResponse.FirebaseSuccess
                    } else FirebaseLoginResponse.FirebaseError(
                        task.exception?.message ?: context.getString(R.string.unknow_error)
                    )
                continuation.resume(result)
            }
        }

    // ------------------

    override suspend fun getLoginWithEmail(
        email: String,
        password: String,
    ): ResponseStatus<FirebaseLoginResponse> {
        return withContext(Dispatchers.IO) {
            val loginDeferred = async { loginFirebase(email, password) }
            val loginResponse = loginDeferred.await()
            loginResponse
        }
    }

    private suspend fun loginFirebase(
        email: String,
        password: String,
    ): ResponseStatus<FirebaseLoginResponse> = makeNetWorkCall {
        val response = doLogin(email, password)
        response
    }

    private suspend fun doLogin(email: String, password: String): FirebaseLoginResponse =
        suspendCoroutine { continuation ->
            firebaseInstance.getAuth().signInWithEmailAndPassword(email, password)
                .addOnCompleteListener { task ->
                    val config =
                        if (task.isSuccessful) FirebaseLoginResponse.FirebaseSuccess else FirebaseLoginResponse.FirebaseError(
                            task.exception?.message ?: context.getString(R.string.unknow_error)
                        )
                    continuation.resume(config)
                }
        }
}