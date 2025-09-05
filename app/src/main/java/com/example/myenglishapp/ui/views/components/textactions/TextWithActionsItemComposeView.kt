package com.example.myenglishapp.ui.views.components.textactions

import android.speech.tts.TextToSpeech
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import com.example.myenglishapp.R
import com.example.myenglishapp.domain.models.ParagraphResponse

@Composable
fun TextWithActionsItemComposeView(paragraphResponse: ParagraphResponse, tss: TextToSpeech?, onWordClick: (String) -> Unit, ) {
    Row(modifier = Modifier.fillMaxWidth()) {
        IconButton(content = {
            Image(painterResource(R.drawable.hearing), null)
        }, onClick = {
            tss?.speak(paragraphResponse.body, TextToSpeech.QUEUE_FLUSH, null, null)
        })

        ExternalTextWithActionsComposeView(
            text = paragraphResponse.body,
            clickableWords = paragraphResponse.words,
            onWordClick = onWordClick
        )
    }
}