package com.example.myenglishapp.ui.views.login.screens.register

import android.content.Intent
import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusManager
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.myenglishapp.utils.UIRegisterEvents
import com.example.myenglishapp.ui.theme.Styles.textStyleRobotoRegularSp14
import com.example.myenglishapp.ui.views.components.CoilImageComposeView
import com.example.myenglishapp.ui.views.components.HeaderComposeView
import com.example.myenglishapp.ui.views.components.validations.LabelsValidationsComposeView
import com.example.myenglishapp.ui.views.home.MainActivity
import com.example.myenglishapp.ui.views.login.LoginActivity
import com.example.myenglishapp.ui.views.login.UIDispatchLoginEvent
import com.example.textinputkitlibrary.main.PasswordTextField
import com.example.textinputkitlibrary.main.SimpleTextField

@Composable
fun RegisterComposeView(dispatchEvent: (UIDispatchLoginEvent) -> Unit) {
    val viewModel: RegisterViewModel = hiltViewModel()
    val focusManager: FocusManager = LocalFocusManager.current
    viewModel.requestValidations()


    LaunchedEffect(Unit) {
        viewModel.uiEvents.collect { event ->
            when (event) {
                UIRegisterEvents.ClearData -> {
                    focusManager.clearFocus()
                }

                is UIRegisterEvents.LoadImage -> {
                    if (event.loadStateImage is LoadStateImage.Error) {

                    }
                }

                /* UIRegisterEvents.GoHome -> {
                     val intent = Intent(context, MainActivity::class.java)
                     context.startActivity(intent)
                     activity?.finish()
                 }*/
            }
        }
    }


    ConstraintLayout(
        modifier = Modifier
            .fillMaxSize()
    ) {
        val (header, image, contentInputs, button) = createRefs()
        HeaderComposeView(
            labelTitle = "Register",
            labelDescription = "Create your account and unlock everything this app has to offer.",
            modifier = Modifier.constrainAs(header) {
                start.linkTo(parent.start)
                end.linkTo(parent.end)
                top.linkTo(parent.top)
            }
        )
        CoilImageComposeView(
            viewModel.imageUri, Modifier
                .size(64.dp)
                .constrainAs(image) {
                    end.linkTo(parent.end, margin = 8.dp)
                    top.linkTo(header.bottom)
                    bottom.linkTo(header.bottom)
                }, viewModel::dispatch
        )
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
                .imePadding()
                .constrainAs(contentInputs) {
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                    top.linkTo(image.bottom)
                    bottom.linkTo(parent.bottom)
                    width = Dimension.fillToConstraints
                    height = Dimension.fillToConstraints
                },
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            SimpleTextField(viewModel.urlImageInput, modifier = Modifier).RenderView(viewModel)
            Spacer(modifier = Modifier.height(24.dp))
            SimpleTextField(
                viewModel.userNameInput,
                modifier = Modifier.focusRequester(viewModel.userNameTextFocus.value)
            ).RenderView(viewModel)
            Spacer(modifier = Modifier.height(16.dp))
            SimpleTextField(
                viewModel.emailInput,
                modifier = Modifier.focusRequester(viewModel.emailTextFocus.value)
            ).RenderView(viewModel)
            Spacer(modifier = Modifier.height(16.dp))
            PasswordTextField(
                viewModel.passwordInput,
                modifier = Modifier.focusRequester(viewModel.passwordTextFocus.value)
            ).RenderView(viewModel)
            Spacer(modifier = Modifier.height(16.dp))
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color(0x80FAFAFA))
            ) {
                LabelsValidationsComposeView(viewModel)
            }
            Spacer(modifier = Modifier.weight(1f))
            Button(
                onClick = {
                    dispatchEvent(
                        UIDispatchLoginEvent.SaveUser(
                            username = viewModel.userNameInput.textValue.text,
                            email = viewModel.emailInput.textValue.text,
                            password = viewModel.passwordInput.textValue.text,
                            urlImage = viewModel.imageUri
                        )
                    )
                },
                enabled = viewModel.activeButton(),
                modifier = Modifier,
            ) {
                Text(
                    text = "Register",
                    style = textStyleRobotoRegularSp14,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }
        }
    }
}