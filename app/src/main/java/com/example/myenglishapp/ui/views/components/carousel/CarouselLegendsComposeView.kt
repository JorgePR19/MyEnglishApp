package com.example.myenglishapp.ui.views.components.carousel

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.carousel.CarouselState
import androidx.compose.material3.carousel.HorizontalMultiBrowseCarousel
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.myenglishapp.domain.models.LegendModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CarouselLegendsComposeView(
    items: List<LegendModel>, stateRemember: CarouselState,
    navigateToDetail: (String) -> Unit,
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        HorizontalMultiBrowseCarousel(
            state = stateRemember,
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight()
                .padding(top = 16.dp, bottom = 16.dp),
            preferredItemWidth = 200.dp,
            itemSpacing = 8.dp,
            contentPadding = PaddingValues(horizontal = 16.dp)
        ) {
            val item = items[it]
            val alpha = when (it) {
                stateRemember.currentItem -> 1f
                stateRemember.currentItem + 1 -> 0.6f
                stateRemember.currentItem - 1 -> 0.6f
                else -> 0f
            }

            CarouselItemComposeView(
                item = item,
                alpha = alpha,
                modifier = Modifier.maskClip(MaterialTheme.shapes.extraLarge),
                navigateToDetail
            )
        }
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(top = 8.dp, bottom = 16.dp)
        ) {
            repeat(items.size) { index ->
                Box(
                    modifier = Modifier
                        .size(if (stateRemember.currentItem == index) 10.dp else 8.dp)
                        .background(
                            color = if (stateRemember.currentItem == index) Color.Blue else Color.Gray,
                            shape = CircleShape
                        )
                )
            }
        }
    }
}