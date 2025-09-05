package com.example.myenglishapp.ui.views.components.textactions

import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withLink
import androidx.compose.ui.text.withStyle
import com.example.myenglishapp.ui.theme.Styles.bodyLegendsStyle
import com.example.myenglishapp.ui.theme.Styles.wordsLegendsStyle

@Composable
fun ExternalTextWithActionsComposeView(
    text: String,
    clickableWords: List<String>,
    onWordClick: (String) -> Unit,
) {
    val annotatedText = buildAnnotatedString {
        var currentIndex = 0

        for (word in clickableWords) {
            val startIndex = text.indexOf(word, currentIndex)
            if (startIndex == -1) continue

            if (currentIndex < startIndex) {
                withStyle(
                    style = bodyLegendsStyle
                ) {
                    append(text.substring(currentIndex, startIndex))
                }
            }

            withLink(
                LinkAnnotation.Clickable(
                    tag = word,
                    styles = TextLinkStyles(style = wordsLegendsStyle()),
                    linkInteractionListener = { onWordClick(word) }
                )
            ) {
                append(word)
            }

            currentIndex = startIndex + word.length
        }

        if (currentIndex < text.length) {
            withStyle(
                style = bodyLegendsStyle
            ) {
                append(text.substring(currentIndex))
            }
        }
    }

    BasicText(text = annotatedText)
}