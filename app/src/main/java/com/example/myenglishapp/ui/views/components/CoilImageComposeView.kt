package com.example.myenglishapp.ui.views.components

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import coil.compose.AsyncImagePainter
import coil.compose.SubcomposeAsyncImage
import coil.compose.SubcomposeAsyncImageContent
import com.example.myenglishapp.ui.views.login.screens.register.LoadStateImage
import com.example.myenglishapp.ui.views.login.screens.register.UIDispatchRegisterEvent


@Composable
fun CoilImageComposeView(
    imageUri: String,
    modifier: Modifier,
    dispatchEvent: (UIDispatchRegisterEvent) -> Unit,
) {
    SubcomposeAsyncImage(
        model = imageUri,
        contentDescription = "",
        contentScale = ContentScale.Crop,
        modifier = modifier
            .clip(CircleShape)
    ) {
        val state = painter.state
        when (state) {
            AsyncImagePainter.State.Empty -> {
                dispatchEvent(UIDispatchRegisterEvent.LoadImage(LoadStateImage.Empty))
            }

            is AsyncImagePainter.State.Error -> {
                dispatchEvent(UIDispatchRegisterEvent.LoadImage(LoadStateImage.Error))

            }

            is AsyncImagePainter.State.Loading -> {
                CircularProgressIndicator()
                dispatchEvent(UIDispatchRegisterEvent.LoadImage(LoadStateImage.Loading))
            }

            is AsyncImagePainter.State.Success -> {
                SubcomposeAsyncImageContent()
                dispatchEvent(UIDispatchRegisterEvent.LoadImage(LoadStateImage.Success))
            }
        }
    }
}