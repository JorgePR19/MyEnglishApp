package com.example.myenglishapp.ui.views.login.screens.login

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.unit.dp
import com.example.myenglishapp.ui.theme.Styles.textStyleRobotoRegularSp14
import com.example.myenglishapp.ui.views.components.HeaderComposeView
import com.example.myenglishapp.ui.views.login.LoginViewModel
import com.example.myenglishapp.ui.views.login.UIDispatchLoginEvent
import com.example.textinputkitlibrary.main.PasswordTextField
import com.example.textinputkitlibrary.main.SimpleTextField

@Composable
fun LoginComposeView(
    viewModel: LoginViewModel,
    dispatchEvent: (UIDispatchLoginEvent) -> Unit,
) {
    Column(modifier = Modifier.fillMaxSize()) {
        HeaderComposeView(
            labelTitle = "Login",
            labelDescription = "Join now to enjoy every feature and make the most of your journey.",
            modifier = Modifier
        )
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = 16.dp, end = 16.dp, top = 24.dp, bottom = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            SimpleTextField(viewModel.emailInput, modifier = Modifier).RenderView(viewModel)
            Spacer(modifier = Modifier.height(22.dp))
            PasswordTextField(viewModel.passwordInput, modifier = Modifier.focusRequester(viewModel.passwordTextFocus.value)).RenderView(viewModel)
            Spacer(modifier = Modifier.height(22.dp))
            Button(
                onClick = {
                    dispatchEvent(UIDispatchLoginEvent.DoLogin)
                },
                enabled = true,
                modifier = Modifier.padding(8.dp),
            ) {
                Text(
                    text = "Login",
                    style = textStyleRobotoRegularSp14,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }
            Spacer(modifier = Modifier.weight(1f))
            OutlinedButton(
                onClick = {
                    dispatchEvent(UIDispatchLoginEvent.GoToRegister)
                },
                enabled = true,
            ) {
                Text(
                    text = "Create Account",
                    style = textStyleRobotoRegularSp14,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }
        }
    }
}