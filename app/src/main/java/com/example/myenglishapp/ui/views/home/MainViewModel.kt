package com.example.myenglishapp.ui.views.home

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myenglishapp.utils.UIEvents
import com.example.myenglishapp.domain.FirebaseRepository
import com.example.myenglishapp.domain.models.LegendModel
import com.example.myenglishapp.ui.views.home.navigation.DetailDestination
import com.example.myenglishapp.utils.updateFrom
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class UIDispatchEvent {
    data class GoToDetail(val titleLegend: String) : UIDispatchEvent()
}

@HiltViewModel
class MainViewModel @Inject constructor(private val firebaseRepository: FirebaseRepository) :
    ViewModel() {

    // TODO:  Data
    var legendList by mutableStateOf(emptyList<LegendModel>())
    var detailModel by mutableStateOf(LegendModel("", "", emptyList()))

    private val _uiEvents = Channel<UIEvents>()
    val uiEvents = _uiEvents.receiveAsFlow()

    init {
        fetchLegends()
    }

    fun dispatch(intent: UIDispatchEvent) {
        when (intent) {
            is UIDispatchEvent.GoToDetail -> {
                navigateToDetail(intent.titleLegend)
            }
        }
    }



    private fun fetchLegends() {
        viewModelScope.launch {
            firebaseRepository.getLegends().collect {
                if (it.isNotEmpty()) legendList = it
                else setMessageToast("Error al obtener la data")
            }
        }
    }


    private fun navigateToDetail(legend: String) {
        viewModelScope.launch {
            val data = legendList.first { it.title == legend }
            detailModel = detailModel.updateFrom(data)
            navigateTo(DetailDestination)
        }
    }

    private fun navigateTo(destination: Any) {
        viewModelScope.launch {
            _uiEvents.send(UIEvents.NavigateTo(destination))
        }
    }

    private fun setMessageToast(message: String){
        viewModelScope.launch {
            _uiEvents.send(UIEvents.ShowError(message))
        }
    }
}