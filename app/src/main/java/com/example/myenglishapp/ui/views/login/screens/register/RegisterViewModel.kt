package com.example.myenglishapp.ui.views.login.screens.register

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
import com.example.gamesshare.utils.validations.ValidationsType
import com.example.gamesshare.utils.validations.getValidationByType
import com.example.myenglishapp.R
import com.example.myenglishapp.domain.FirebaseRepository
import com.example.myenglishapp.ui.views.login.screens.register.IdInputsRegister.EMAIL_ID
import com.example.myenglishapp.ui.views.login.screens.register.IdInputsRegister.PASSWORD_ID
import com.example.myenglishapp.ui.views.login.screens.register.IdInputsRegister.URL_IMAGE_ID
import com.example.myenglishapp.ui.views.login.screens.register.IdInputsRegister.USERNAME_ID
import com.example.myenglishapp.ui.views.login.screens.register.IdInputsRegister.defaultImageUri
import com.example.myenglishapp.utils.UIRegisterEvents
import com.example.myenglishapp.utils.UIRegisterEvents.*
import com.example.myenglishapp.utils.handleRequest
import com.example.textinputkitlibrary.core.base.ActionsListeners
import com.example.textinputkitlibrary.core.base.KeyBoardActions
import com.example.textinputkitlibrary.core.base.ListenerTextInput
import com.example.textinputkitlibrary.core.base.TextFieldStatus
import com.example.textinputkitlibrary.core.model.InputModel
import com.example.textinputkitlibrary.core.model.InputProperties
import com.example.textinputkitlibrary.core.model.TypesIcons
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class LoadStateImage {
    data object Loading : LoadStateImage()
    data object Success : LoadStateImage()
    data object Error : LoadStateImage()
    data object Empty : LoadStateImage()
}

sealed class UIDispatchRegisterEvent {
    data object ClearFocus : UIDispatchRegisterEvent()
    data class LoadImage(val loadStateImage: LoadStateImage) : UIDispatchRegisterEvent()
}

object IdInputsRegister {
    const val URL_IMAGE_ID = "URL-IMAGE-REGISTER"
    const val EMAIL_ID = "EMAIL-REGISTER"
    const val PASSWORD_ID = "PASSWORD-REGISTER"
    const val USERNAME_ID = "USERNAME-REGISTER"
    val defaultImageUri = "https://i.pinimg.com/736x/f7/79/4e/f7794e84bf827e67ae0117ce8fa0fe33.jpg"
}


@HiltViewModel
class RegisterViewModel @Inject constructor() : ViewModel(), ListenerTextInput {
    var imageUri by mutableStateOf(defaultImageUri)

    private val _uiEvents = Channel<UIRegisterEvents>()
    val uiEvents = _uiEvents.receiveAsFlow()

    val userNameTextFocus: MutableState<FocusRequester> = mutableStateOf(FocusRequester())
    val emailTextFocus: MutableState<FocusRequester> = mutableStateOf(FocusRequester())
    val passwordTextFocus: MutableState<FocusRequester> = mutableStateOf(FocusRequester())

    var urlImageInput by mutableStateOf(
        InputModel(
            id = URL_IMAGE_ID,
            textValue = TextFieldValue(text = ""),
            label = "Image URL",
            properties = InputProperties(
                imeAction = ImeAction.Next,
                keyboardType = KeyboardType.Uri
            ),
            typesIcons = TypesIcons(
                startIcon = R.drawable.ic_url_image,
                endIcon = R.drawable.baseline_cancel_24,
                successIcon = R.drawable.ic_cancel_success,
                errorIcon = R.drawable.ic_error,
            )
        )
    )
        private set

    var userNameInput by mutableStateOf(
        InputModel(
            id = USERNAME_ID,
            textValue = TextFieldValue(text = ""),
            label = "User name",
            properties = InputProperties(
                imeAction = ImeAction.Next,
                keyboardType = KeyboardType.Text
            )
        )
    )
        private set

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


    fun dispatch(intent: UIDispatchRegisterEvent) {
        when (intent) {
            UIDispatchRegisterEvent.ClearFocus -> {
                viewModelScope.launch {
                    _uiEvents.send(ClearData)
                }
            }

            is UIDispatchRegisterEvent.LoadImage -> {
                when (intent.loadStateImage) {
                    LoadStateImage.Error -> {
                        urlImageInput = urlImageInput.copy(textFieldStatus = TextFieldStatus.ERROR)
                    }

                    LoadStateImage.Loading, LoadStateImage.Empty -> Unit
                    LoadStateImage.Success -> {
                        urlImageInput =
                            urlImageInput.copy(textFieldStatus = TextFieldStatus.SUCCESS)
                    }
                }
                viewModelScope.launch {
                    _uiEvents.send(LoadImage(intent.loadStateImage))
                }
            }
        }
    }




    override fun onAction(
        id: String,
        action: ActionsListeners,
    ) {
        when (id) {
            URL_IMAGE_ID -> {
                when (action) {
                    ActionsListeners.OnEndIconAction -> {
                        urlImageInput = urlImageInput.copy(textValue = TextFieldValue(text = ""))
                        imageUri = defaultImageUri
                    }

                    is ActionsListeners.OnFocusChange -> {
                        if (urlImageInput.textValue.text.trim().isEmpty())
                            imageUri = defaultImageUri
                    }

                    is ActionsListeners.OnKeyBoardAction -> {
                        if (action.keyboardActions == KeyBoardActions.ON_NEXT) {
                            userNameTextFocus.value.requestFocus()
                        }
                    }

                    is ActionsListeners.OnValueChange -> {
                        urlImageInput = urlImageInput.copy(textValue = action.text)
                        imageUri = urlImageInput.textValue.text
                    }
                }
            }

            USERNAME_ID -> {
                when (action) {
                    ActionsListeners.OnEndIconAction, is ActionsListeners.OnFocusChange -> Unit
                    is ActionsListeners.OnKeyBoardAction -> {
                        if (action.keyboardActions == KeyBoardActions.ON_NEXT) {
                            emailTextFocus.value.requestFocus()
                        }
                    }

                    is ActionsListeners.OnValueChange -> {
                        userNameInput = userNameInput.copy(textValue = action.text)
                    }
                }
            }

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
                        changeStatusEmail(
                            getValidationByType(
                                ValidationsType.ValidEmail,
                                null,
                                emailInput.textValue.text
                            )
                        )
                    }
                }
            }

            PASSWORD_ID -> {
                when (action) {
                    ActionsListeners.OnEndIconAction, is ActionsListeners.OnFocusChange -> Unit
                    is ActionsListeners.OnKeyBoardAction -> {
                        if (action.keyboardActions == KeyBoardActions.ON_DONE) {
                            dispatch(UIDispatchRegisterEvent.ClearFocus)
                        }
                    }

                    is ActionsListeners.OnValueChange -> {
                        passwordInput = passwordInput.copy(textValue = action.text)
                    }
                }
            }
        }
    }

    // TODO: VALIDATIONS

    var numbers by mutableStateOf(false)
    var upper by mutableStateOf(false)
    var specialCharacter by mutableStateOf(false)
    var threeConsecutive by mutableStateOf(false)
    var isEmailValid by mutableStateOf(false)

    fun requestValidations() {
        numbers = validateInput(ValidationsType.ValidateNumbers)
        upper = validateInput(ValidationsType.ValidateUppercase)
        specialCharacter = validateInput(ValidationsType.ValidateSpecialCharacter)
        threeConsecutive = validateInput(ValidationsType.ValidateThreeNumbersInSequence)
    }

    private fun validateInput(
        validationsType: ValidationsType,
    ): Boolean {
        return getValidationByType(
            validationsType,
            passwordInput.properties,
            passwordInput.textValue.text
        )
    }

    fun activeButton() =
        numbers && upper && specialCharacter && threeConsecutive && isEmailValid && userNameInput.textValue.text.isNotEmpty() && urlImageInput.textFieldStatus == TextFieldStatus.SUCCESS

    private fun changeStatusEmail(validation: Boolean) {
        isEmailValid = validation
        if (validation) {
            emailInput = emailInput.copy(
                textFieldStatus = TextFieldStatus.SUCCESS
            )
        } else {
            emailInput = emailInput.copy(
                textFieldStatus = TextFieldStatus.ERROR
            )
        }
    }
}