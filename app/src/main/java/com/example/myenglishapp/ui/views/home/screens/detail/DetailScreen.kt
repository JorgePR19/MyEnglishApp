package com.example.myenglishapp.ui.views.home.screens.detail

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.rememberAsyncImagePainter
import coil.request.ImageRequest
import com.example.myenglishapp.domain.models.LegendModel
import com.example.myenglishapp.ui.views.components.HeaderComposeView
import com.example.myenglishapp.ui.views.components.textactions.TextWithActionsItemComposeView

@Composable
fun DetailScreen(
    legendModel: LegendModel,
    detailViewModel: DetailViewModel = hiltViewModel(),
) {
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        detailViewModel.uiEvents.collect { event ->
            when (event) {
                is UIEventsDetails.ShowAlertError -> {
                    Toast.makeText(context,event.message, Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    DisposableEffect(Unit) {
        detailViewModel.dispatch(UIDispatchEventDetail.InitializerSpeak(context))
        onDispose {
            detailViewModel.dispatch(UIDispatchEventDetail.ShutdownSpeak)
        }
    }


    ConstraintLayout(Modifier.fillMaxSize()) {
        val (header, imageLegend, list) = createRefs()
        HeaderComposeView(labelTitle = legendModel.title, modifier = Modifier.constrainAs(header) {
            start.linkTo(parent.start)
            end.linkTo(parent.end)
            top.linkTo(parent.top)
        })

        Image(
            painter = rememberAsyncImagePainter(
                ImageRequest.Builder(LocalContext.current)
                    .data(legendModel.image)
                    .crossfade(true)
                    .build()
            ),
            contentDescription = null,
            modifier = Modifier
                .width(348.dp)
                .height(150.dp)
                .padding(vertical = 16.dp)
                .alpha(0.8f)
                .constrainAs(imageLegend) {
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                    top.linkTo(header.bottom)
                    bottom.linkTo(header.bottom)
                }
                .clip(RoundedCornerShape(16.dp)),
            contentScale = ContentScale.Crop,
        )

        LazyColumn(modifier = Modifier.constrainAs(list) {
            start.linkTo(parent.start, margin = 16.dp)
            end.linkTo(parent.end, margin = 16.dp)
            top.linkTo(imageLegend.bottom)
            bottom.linkTo(parent.bottom, margin = 16.dp)
            width = Dimension.fillToConstraints
            height = Dimension.fillToConstraints
        }, state = rememberLazyListState(), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            items(legendModel.paragraphs) {
                TextWithActionsItemComposeView(
                    paragraphResponse = it,
                    tss = detailViewModel.tts
                ) { wordClick ->

                }
            }
        }
    }
}