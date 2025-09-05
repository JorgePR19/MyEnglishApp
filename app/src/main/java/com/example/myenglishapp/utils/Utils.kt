package com.example.myenglishapp.utils

import com.example.myenglishapp.domain.models.LegendModel
import com.example.myenglishapp.ui.views.login.screens.register.LoadStateImage
import com.example.myenglishapp.ui.views.login.screens.register.UIDispatchRegisterEvent
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object Constants {
    const val FIRE_STORE_LEGEND_COLLECTION = "Legends"
    const val FIRE_STORE_USER_COLLECTION = "User"
}

sealed class UIEvents {
    data class NavigateTo<T>(val route: T) : UIEvents()
    data class ShowError(val message: String) : UIEvents()
}

sealed class UIEventsLogin {
    data class NavigateTo<T>(val route: T) : UIEventsLogin()
    data class ShowError(val message: String) : UIEventsLogin()
    data object GoHome : UIEventsLogin()
    data object ClearData : UIEventsLogin()
}

sealed class UIRegisterEvents {
    data object ClearData : UIRegisterEvents()
    data class LoadImage(val loadStateImage: LoadStateImage) : UIRegisterEvents()
}

fun getCurrentDateFormatted(): String {
    val date = Date()
    val formatter = SimpleDateFormat("dd MMM yyyy", Locale.US)
    return formatter.format(date)
}

fun LegendModel.updateFrom(legend: LegendModel): LegendModel {
    return this.copy(
        title = legend.title,
        image = legend.image,
        paragraphs = legend.paragraphs
    )
}