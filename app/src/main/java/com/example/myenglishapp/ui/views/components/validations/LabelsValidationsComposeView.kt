package com.example.myenglishapp.ui.views.components.validations

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.myenglishapp.R
import com.example.myenglishapp.ui.theme.Styles.textStyleRobotoLightSp10
import com.example.myenglishapp.ui.views.login.screens.register.RegisterViewModel


@Composable
fun LabelsValidationsComposeView(mainViewModel: RegisterViewModel) {
    val validations = listOf(
        stringResource(R.string.validate_numbers) to mainViewModel.numbers,
        stringResource(R.string.validate_uppercase) to mainViewModel.upper,
        stringResource(R.string.validate_special_character) to mainViewModel.specialCharacter,
        stringResource(R.string.validate_three_numbers_in_sequence) to mainViewModel.threeConsecutive,
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        validations.forEach { (label, value) ->
            ValidationsRequest(label, value)
        }
    }
}

@Composable
private fun ValidationsRequest(title: String, status: Boolean) {
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Image(painter = painterResource(getImage(status)), null)
        Spacer(modifier = Modifier.width(4.dp))
        Text(title, style = textStyleRobotoLightSp10)
    }
    Spacer(modifier = Modifier.height(8.dp))
}

private fun getImage(status: Boolean): Int {
    return if (status) R.drawable.ic_success else R.drawable.ic_error
}
