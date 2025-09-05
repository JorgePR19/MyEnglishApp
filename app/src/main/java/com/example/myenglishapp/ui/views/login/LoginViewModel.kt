package com.example.myenglishapp.ui.views.login

import android.util.Log
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gamesshare.utils.validations.Patterns.Companion.validLowercase
import com.example.gamesshare.utils.validations.Patterns.Companion.validateNumbers
import com.example.gamesshare.utils.validations.Patterns.Companion.validateSpecialCharacter
import com.example.gamesshare.utils.validations.Patterns.Companion.validateUppercase
import com.example.myenglishapp.R
import com.example.myenglishapp.domain.FirebaseRepository
import com.example.myenglishapp.ui.views.login.IdInputsLogin.EMAIL_ID
import com.example.myenglishapp.ui.views.login.IdInputsLogin.PASSWORD_ID
import com.example.myenglishapp.ui.views.login.navigation.RegisterDestination
import com.example.myenglishapp.ui.views.login.screens.register.UIDispatchRegisterEvent
import com.example.myenglishapp.utils.UIEvents
import com.example.myenglishapp.utils.UIEventsLogin
import com.example.myenglishapp.utils.UIEventsLogin.ClearData
import com.example.myenglishapp.utils.UIEventsLogin.GoHome
import com.example.myenglishapp.utils.handleRequest
import com.example.textinputkitlibrary.core.base.ActionsListeners
import com.example.textinputkitlibrary.core.base.KeyBoardActions
import com.example.textinputkitlibrary.core.base.ListenerTextInput
import com.example.textinputkitlibrary.core.model.InputModel
import com.example.textinputkitlibrary.core.model.InputProperties
import com.example.textinputkitlibrary.core.model.TypesIcons
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class UIDispatchLoginEvent {
    data object GoToRegister : UIDispatchLoginEvent()
    data object ClearFocus : UIDispatchLoginEvent()
    data object DoLogin : UIDispatchLoginEvent()
    data class SaveUser(
        val username: String,
        val password: String,
        val email: String,
        val urlImage: String,
    ) : UIDispatchLoginEvent()
}

object IdInputsLogin {
    const val EMAIL_ID = "EMAIL-LOGIN"
    const val PASSWORD_ID = "PASSWORD-LOGIN"
}

@HiltViewModel
class LoginViewModel @Inject constructor(private val repository: FirebaseRepository) : ViewModel(),
    ListenerTextInput {

    val passwordTextFocus: MutableState<FocusRequester> = mutableStateOf(FocusRequester())
    private val _uiEvents = Channel<UIEventsLogin>()
    val uiEvents = _uiEvents.receiveAsFlow()


    var emailInput by mutableStateOf(
        InputModel(
            id = EMAIL_ID,
            textValue = TextFieldValue(text = ""),
            helperText = "(e.g., name@example.com)",
            label = "Email",
            properties = InputProperties(
                imeAction = ImeAction.Next,
                keyboardType = KeyboardType.Email
            ),
            typesIcons = TypesIcons(
                startIcon = R.drawable.ic_email
            )
        )
    )
        private set

    var passwordInput by mutableStateOf(
        InputModel(
            id = PASSWORD_ID,
            textValue = TextFieldValue(text = ""),
            label = "Password",
            properties = InputProperties(
                imeAction = ImeAction.Done,
                keyBoardPasswordPermit = validateNumbers + validLowercase + validateUppercase + validateSpecialCharacter,
            ),
            typesIcons = TypesIcons(
                startIcon = R.drawable.ic_password,
                successIcon = R.drawable.ic_success,
                errorIcon = R.drawable.ic_error,
                warning = R.drawable.baseline_warning_24,
            )

        )
    )
        private set


    fun dispatch(intent: UIDispatchLoginEvent) {
        when (intent) {
            is UIDispatchLoginEvent.GoToRegister -> {
                navigateTo(RegisterDestination)
            }

            is UIDispatchLoginEvent.SaveUser -> {
                saveUser(
                    email = intent.email,
                    password = intent.password,
                    image = intent.urlImage,
                    username = intent.username
                )
            }

            UIDispatchLoginEvent.DoLogin -> {
                doLogin(
                    password = passwordInput.textValue.text,
                    email = emailInput.textValue.text
                )
            }

            UIDispatchLoginEvent.ClearFocus -> {
                viewModelScope.launch {
                    _uiEvents.send(ClearData)
                }
            }
        }
    }

    private fun saveUser(username: String, password: String, email: String, image: String) {
        viewModelScope.launch {
            handleRequest(
                block = {
                    repository.registerWithEmail(
                        email = email,
                        password = password,
                        userName = username,
                        userImage = image
                    )
                },
                onSuccess = {
                    viewModelScope.launch {
                        _uiEvents.send(GoHome)
                    }
                },
                onError = {}
            )
        }
    }

    private fun doLogin(password: String, email: String) {
        viewModelScope.launch {
            handleRequest(
                block = {
                    repository.getLoginWithEmail(
                        email = email,
                        password = password
                    )
                },
                onSuccess = {
                    viewModelScope.launch {
                        _uiEvents.send(GoHome)
                    }
                },
                onError = {}
            )
        }
    }


    private fun navigateTo(destination: Any) {
        viewModelScope.launch {
            _uiEvents.send(UIEventsLogin.NavigateTo(destination))
        }
    }

    override fun onAction(
        id: String,
        action: ActionsListeners,
    ) {

        when (id) {
            EMAIL_ID -> {
                when (action) {
                    ActionsListeners.OnEndIconAction, is ActionsListeners.OnFocusChange -> Unit
                    is ActionsListeners.OnKeyBoardAction -> {
                        if (action.keyboardActions == KeyBoardActions.ON_NEXT) {
                            passwordTextFocus.value.requestFocus()
                        }
                    }

                    is ActionsListeners.OnValueChange -> {
                        emailInput = emailInput.copy(textValue = action.text)
                    }
                }
            }

            PASSWORD_ID -> {
                when (action) {
                    ActionsListeners.OnEndIconAction, is ActionsListeners.OnFocusChange -> Unit
                    is ActionsListeners.OnKeyBoardAction -> {
                        if (action.keyboardActions == KeyBoardActions.ON_DONE) {
                            dispatch(UIDispatchLoginEvent.ClearFocus)
                        }
                    }

                    is ActionsListeners.OnValueChange -> {
                        passwordInput = passwordInput.copy(textValue = action.text)
                    }
                }
            }
        }
    }
}