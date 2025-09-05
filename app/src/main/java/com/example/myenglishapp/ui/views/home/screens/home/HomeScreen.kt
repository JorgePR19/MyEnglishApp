@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.myenglishapp.ui.views.home.screens.home

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.carousel.rememberCarouselState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.myenglishapp.domain.models.LegendModel
import com.example.myenglishapp.ui.theme.Styles.textStyleRobotoThinSp18
import com.example.myenglishapp.ui.views.home.UIDispatchEvent
import com.example.myenglishapp.ui.views.components.DottedLineComposeView
import com.example.myenglishapp.ui.views.components.HeaderComposeView
import com.example.myenglishapp.ui.views.components.carousel.CarouselLegendsComposeView

@Composable
fun HomeScreen(
    listLegendState: List<LegendModel>,
    dispatchEvent: (UIDispatchEvent) -> Unit,
) {
    val stateRemember = rememberCarouselState { listLegendState.count() }

    Column(modifier = Modifier.fillMaxSize()) {
        HeaderComposeView(
            labelTitle = "Welcome!",
            labelDescription = "Explore all the features, enjoy every moment, and make the most out of everything this app has to offer.",
            modifier = Modifier
        )
        Text(
            "Legends and Short Stories",
            Modifier
                .fillMaxWidth()
                .padding(16.dp),
            textAlign = TextAlign.Center,
            style = textStyleRobotoThinSp18
        )
        DottedLineComposeView(
            Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        )
        CarouselLegendsComposeView(listLegendState, stateRemember) {
            dispatchEvent(UIDispatchEvent.GoToDetail(it))
        }
    }
}
