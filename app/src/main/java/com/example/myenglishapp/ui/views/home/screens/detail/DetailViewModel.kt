package com.example.myenglishapp.ui.views.home.screens.detail

import android.content.Context
import android.speech.tts.TextToSpeech
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import java.util.Locale
import javax.inject.Inject

sealed class UIDispatchEventDetail {
    data class InitializerSpeak(val context: Context) : UIDispatchEventDetail()
    data object ShutdownSpeak : UIDispatchEventDetail()
}

sealed class UIEventsDetails {
    data class ShowAlertError(val message: String) : UIEventsDetails()
}

@HiltViewModel
class DetailViewModel @Inject constructor() : ViewModel() {
    var tts by mutableStateOf<TextToSpeech?>(null)
        private set

    private val _uiEvents = Channel<UIEventsDetails>()
    val uiEvents = _uiEvents.receiveAsFlow()

    fun dispatch(intent: UIDispatchEventDetail) {
        when (intent) {
            is UIDispatchEventDetail.InitializerSpeak -> {
                initializerSpeak(intent.context)
            }

            UIDispatchEventDetail.ShutdownSpeak -> {
                tts?.stop()
                tts?.shutdown()
            }
        }
    }

    private fun initializerSpeak(context: Context) {
        tts = TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) {
                val result = tts?.setLanguage(Locale.US)
                if (result == TextToSpeech.LANG_MISSING_DATA ||
                    result == TextToSpeech.LANG_NOT_SUPPORTED
                ) {
                    viewModelScope.launch {
                        _uiEvents.send(UIEventsDetails.ShowAlertError("No fue posible inicializar el TextToSpeech"))
                    }
                }
            }
        }
    }
}