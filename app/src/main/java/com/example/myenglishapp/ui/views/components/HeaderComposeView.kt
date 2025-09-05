package com.example.myenglishapp.ui.views.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout
import com.example.myenglishapp.R
import com.example.myenglishapp.utils.getCurrentDateFormatted
import com.example.myenglishapp.ui.theme.Styles.textStyleRobotoBoldSp26
import com.example.myenglishapp.ui.theme.Styles.textStyleRobotoLightSp14
import com.example.myenglishapp.ui.theme.Styles.textStyleRobotoMediumSp12


@Composable
fun HeaderComposeView(labelTitle: String, labelDescription: String = "", modifier: Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .wrapContentHeight()
    ) {
        Image(
            painter = painterResource(id = R.drawable.ic_header),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth(),
            contentScale = ContentScale.Crop
        )

        ConstraintLayout(
            modifier = Modifier
                .fillMaxWidth()
        ) {
            val (date, title, description) = createRefs()

            Text(
                text = getCurrentDateFormatted(),
                color = Color.White,
                style = textStyleRobotoMediumSp12,
                modifier = Modifier.constrainAs(date) {
                    top.linkTo(parent.top, margin = 14.dp)
                    start.linkTo(parent.start, margin = 11.dp)
                }
            )

            Text(
                text = labelTitle,
                color = Color.White,
                style = textStyleRobotoBoldSp26,
                modifier = Modifier.constrainAs(title) {
                    top.linkTo(date.bottom, margin = 16.dp)
                    start.linkTo(parent.start, margin = 11.dp)
                }
            )

            Text(
                text = labelDescription,
                color = Color.White,
                style = textStyleRobotoLightSp14,
                modifier = Modifier
                    .constrainAs(description) {
                        top.linkTo(title.bottom, margin = 16.dp)
                        start.linkTo(title.start)
                        bottom.linkTo(parent.bottom)
                    }
                    .padding(horizontal = 8.dp)
            )
        }
    }
}
