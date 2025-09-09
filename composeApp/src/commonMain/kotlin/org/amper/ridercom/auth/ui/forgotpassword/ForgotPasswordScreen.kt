package org.amper.ridercom.auth.ui.forgotpassword

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextAlign
import org.amper.ridercom.app.route.Route
import org.amper.ridercom.core.domain.model.BackData
import org.amper.ridercom.core.domain.model.ToToolBarBack
import org.amper.ridercom.core.ui.AppButton
import org.amper.ridercom.core.ui.CardInputText
import org.amper.ridercom.core.ui.InputTextData
import org.amper.ridercom.core.ui.ToolbarBack
import org.amper.ridercom.theme.RiderComTheme
import org.amper.ridercom.theme.spacing120dp
import org.amper.ridercom.theme.spacing16dp
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import ridercom.composeapp.generated.resources.Res
import ridercom.composeapp.generated.resources.email_label
import ridercom.composeapp.generated.resources.forgot_password_title
import ridercom.composeapp.generated.resources.submit_label

@Composable
fun ForgotPasswordScreenRoot(
    onNavigate: (Route) -> Unit = {},
    backData: BackData? = null
){
    ForgotPasswordScreen(
        onNavigate = onNavigate,
        backData = backData
    )
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ForgotPasswordScreen(
    onNavigate: (Route) -> Unit = {},
    backData: BackData? = null
){
    var email by remember { mutableStateOf("") }
    Scaffold(
        containerColor = MaterialTheme.colorScheme.surface,
        topBar = {
            backData?.ToToolBarBack()
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .clip(RoundedCornerShape(topStart = spacing120dp))
                .background(color = MaterialTheme.colorScheme.background)
        ) {

            Column(
                modifier = Modifier
                    .padding(spacing16dp),
                verticalArrangement = Arrangement.spacedBy(spacing16dp)
            ) {
                Text(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = spacing16dp),
                    text = stringResource(Res.string.forgot_password_title),
                    style = MaterialTheme.typography.headlineLarge.copy(
                        color = MaterialTheme.colorScheme.onBackground
                    ),
                    textAlign = TextAlign.Center
                )

                CardInputText(
                    data = InputTextData(
                        value = email,
                        label = stringResource(Res.string.email_label),
                        onChange = {
                            email = it
                        },
                    )
                )

                AppButton(
                    modifier = Modifier.fillMaxWidth(),
                    text = stringResource(Res.string.submit_label),
                    onClick = {

                    }
                )

            }
        }
    }
}

@Preview
@Composable
private fun ForgotPasswordScreenPreview(){
    RiderComTheme {
        ForgotPasswordScreenRoot()
    }
}