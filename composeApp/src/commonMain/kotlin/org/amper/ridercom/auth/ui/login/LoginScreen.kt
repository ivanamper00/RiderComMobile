package org.amper.ridercom.auth.ui.login

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.amper.ridercom.app.route.Route
import org.amper.ridercom.core.domain.DataError
import org.amper.ridercom.core.domain.model.AlertButtonData
import org.amper.ridercom.core.domain.model.AlertData
import org.amper.ridercom.core.domain.model.asString
import org.amper.ridercom.core.domain.toUiText
import org.amper.ridercom.core.ui.AppButton
import org.amper.ridercom.core.ui.CardInputText
import org.amper.ridercom.core.ui.ErrorAlertDialog
import org.amper.ridercom.core.ui.InputTextData
import org.amper.ridercom.core.ui.LoadingView
import org.amper.ridercom.core.ui.PasswordCardInputText
import org.amper.ridercom.core.util.JsonSerializer
import org.amper.ridercom.theme.RiderComTheme
import org.amper.ridercom.theme.spacing120dp
import org.amper.ridercom.theme.spacing16dp
import org.amper.ridercom.theme.spacing24dp
import org.amper.ridercom.theme.spacing36dp
import org.amper.ridercom.theme.spacing8dp
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel
import ridercom.composeapp.generated.resources.Res
import ridercom.composeapp.generated.resources.email_label
import ridercom.composeapp.generated.resources.email_placeholder
import ridercom.composeapp.generated.resources.forgot_password_label
import ridercom.composeapp.generated.resources.invalid_cred_message
import ridercom.composeapp.generated.resources.login_label
import ridercom.composeapp.generated.resources.login_title
import ridercom.composeapp.generated.resources.ok_label
import ridercom.composeapp.generated.resources.password
import ridercom.composeapp.generated.resources.password_placeholder
import ridercom.composeapp.generated.resources.sign_up_placeholder

@Composable
fun LoginScreenRoot(
    viewModel: LoginViewModel = koinViewModel<LoginViewModel>(),
    onNavigate: (Route) -> Unit = {}
){
    val state by viewModel.loginState.collectAsStateWithLifecycle()
    LoginScreen(
        state = state,
        onAction = viewModel::onAction,
        onNavigate = onNavigate
    )
}

@Composable
private fun LoginScreen(
    state: LoginState,
    onAction: (LoginAction) -> Unit = {},
    onNavigate: (Route) -> Unit = {}
) {

    state.user?.let {
        onNavigate(Route.LandingGraph)
    }

    Scaffold {
        Box {
            Column(
                modifier = Modifier.fillMaxSize()
                    .background(color = MaterialTheme.colorScheme.surface)
            ) {
                //Logo Section
                Box(
                    modifier = Modifier
                        .weight(0.3F)
                        .fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {

                }

                //Login Scection
                Column(
                    modifier = Modifier
                        .weight(0.7F)
                        .fillMaxSize()
                        .clip(RoundedCornerShape(topStart = spacing120dp))
                        .background(color = MaterialTheme.colorScheme.background)
                        .padding(spacing24dp),
                ) {
                    Text(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = spacing16dp),
                        text = stringResource(Res.string.login_title),
                        style = MaterialTheme.typography.headlineLarge,
                        textAlign = TextAlign.Center
                    )

                    Spacer(
                        modifier = Modifier.height(spacing16dp)
                    )
                    CardInputText(
                        data = InputTextData(
                            value = state.email,
                            label = stringResource(Res.string.email_label),
                            placeholder = stringResource(Res.string.email_placeholder),
                            onChange = {
                                onAction(LoginAction.OnEmailChange(it))
                            },
                            hasError = state.hasErrorOnKey(state::email.name)
                        )
                    )
                    Spacer(
                        modifier = Modifier.height(spacing16dp)
                    )

                    PasswordCardInputText(
                        data = InputTextData(
                            value = state.password,
                            label = stringResource(Res.string.password),
                            placeholder = stringResource(Res.string.password_placeholder),
                            onChange = {
                                onAction(LoginAction.OnPasswordChange(it))
                            },
                            hasError = state.hasErrorOnKey(state::password.name)
                        )
                    )

                    Text(
                        modifier = Modifier
                            .padding(top = spacing8dp)
                            .clickable(
                                onClick = {
                                    onNavigate(Route.ForgotPassword)
                                }
                            ),
                        text = stringResource(Res.string.forgot_password_label),
                        style = MaterialTheme.typography.bodyMedium,
                        textAlign = TextAlign.End
                    )

                    Spacer(
                        modifier = Modifier.height(spacing24dp)
                    )

                    AppButton(
                        text = stringResource(Res.string.login_label),
                        modifier = Modifier.fillMaxWidth(),
                        onClick = {
                            onAction(LoginAction.OnLogin)
                        }
                    )

                    Spacer(
                        modifier = Modifier.height(spacing36dp)
                    )

                    Text(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(
                                onClick = {
                                    onNavigate(Route.Registration)
                                }
                            ),
                        text =  stringResource(Res.string.sign_up_placeholder),
                        textAlign = TextAlign.Center
                    )
                }
            }

            LoadingView(
                modifier = Modifier.fillMaxSize()
                    .background(
                        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.5F)
                    ),
                shouldShow = state.isLoading
            )

            state.error?.let {
                ErrorAlertDialog(
                    onDismissRequest = {
                        onAction(LoginAction.OnErrorDialogClosed)
                    },
                    alertData = AlertData(
                        message = if(it == DataError.Remote.UNAUTHORIZED){
                            stringResource(Res.string.invalid_cred_message)
                        } else {
                            it.toUiText().asString()
                        },
                        positiveButton = AlertButtonData(
                            label = stringResource(Res.string.ok_label),
                        )
                    )
                )
            }
        }
    }
}

@Preview
@Composable
fun LoginScreenPreview(){
    RiderComTheme {
        LoginScreenRoot()
    }
}