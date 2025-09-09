package org.amper.ridercom.auth.ui.registration

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextAlign
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.launch
import org.amper.ridercom.app.route.Route
import org.amper.ridercom.auth.ui.registration.account.AccountDetailsState
import org.amper.ridercom.auth.ui.registration.account.AccountRegistration
import org.amper.ridercom.auth.ui.registration.account.hasErrorOnKey
import org.amper.ridercom.auth.ui.registration.detail.DetailsRegistration
import org.amper.ridercom.auth.ui.registration.detail.UserDetailsState
import org.amper.ridercom.auth.ui.registration.detail.hasErrors
import org.amper.ridercom.core.domain.model.BackData
import org.amper.ridercom.core.domain.model.ToToolBarBack
import org.amper.ridercom.core.ui.AppButton
import org.amper.ridercom.core.ui.AppDatePicker
import org.amper.ridercom.core.ui.CardInputText
import org.amper.ridercom.core.ui.InputTextData
import org.amper.ridercom.core.ui.LoadingView
import org.amper.ridercom.core.ui.PasswordCardInputText
import org.amper.ridercom.core.util.extension.toDate
import org.amper.ridercom.core.util.extension.toMillis
import org.amper.ridercom.theme.RiderComTheme
import org.amper.ridercom.theme.spacing120dp
import org.amper.ridercom.theme.spacing16dp
import org.amper.ridercom.theme.spacing24dp
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel
import ridercom.composeapp.generated.resources.Res
import ridercom.composeapp.generated.resources.confirm_password_label
import ridercom.composeapp.generated.resources.email_label
import ridercom.composeapp.generated.resources.next_label
import ridercom.composeapp.generated.resources.password
import ridercom.composeapp.generated.resources.prev_label
import ridercom.composeapp.generated.resources.registration_title
import ridercom.composeapp.generated.resources.submit_label
import ridercom.composeapp.generated.resources.username_label

@Composable
fun RegistrationScreenRoot(
    viewModel: RegistrationViewModel = koinViewModel<RegistrationViewModel>(),
    onNavigate: (Route) -> Unit = {},
    backData: BackData? = null,
){
    val userState by viewModel.userState.collectAsStateWithLifecycle()
    val accountState by viewModel.accountDetails.collectAsStateWithLifecycle()
    val state by viewModel.state.collectAsStateWithLifecycle()
    RegistrationScreen(
        onAction = { action ->
            viewModel.onAction(action)
        },
        userState = userState,
        accountState = accountState,
        state = state,
        backData = backData,
        onNavigate = onNavigate
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun RegistrationScreen(
    onAction: (RegistrationAction) -> Unit,
    userState: UserDetailsState,
    accountState: AccountDetailsState,
    state: RegistrationState,
    backData: BackData? = null,
    onNavigate: (Route) -> Unit = {},
) {
    var showDatePickerState by remember { mutableStateOf(false) }
    val coroutineScope = rememberCoroutineScope()
    val pageCount = 2
    val pagerState = rememberPagerState(
        pageCount = { pageCount },
        initialPage = 0
    )

    state.user?.let {
        onNavigate(Route.LandingGraph)
    }

    LaunchedEffect(userState.isValidationSuccess){
        if(userState.isValidationSuccess){
            coroutineScope.launch {
                pagerState.animateScrollToPage(
                    (pagerState.currentPage + 1).coerceAtMost(pageCount - 1)
                )
            }
        }
    }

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
            if(showDatePickerState){
                AppDatePicker(
                    onDismiss = {
                        showDatePickerState = false
                    },
                    selectedDate = userState.dateOfBirth?.toMillis()
                ) { longMillis ->
                    onAction(RegistrationAction.OnDateOfBirthChange(longMillis.toDate()))
                }
            }

            Column(
                verticalArrangement = Arrangement.spacedBy(spacing16dp)
            ) {
                Text(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = spacing16dp),
                    text = stringResource(Res.string.registration_title),
                    style = MaterialTheme.typography.headlineLarge.copy(
                        color = MaterialTheme.colorScheme.onBackground
                    ),
                    textAlign = TextAlign.Center
                )

                HorizontalPager(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1F),
                    state = pagerState,
                    userScrollEnabled = false,
                    verticalAlignment = Alignment.Top
                ) { page ->
                    when(page) {
                        0 -> DetailsRegistration(
                            modifier = Modifier.padding(spacing16dp),
                            user = userState,
                            onAction = onAction,
                            onDateSelection = {
                                showDatePickerState = true
                            }
                        )
                        1 -> AccountRegistration(
                            modifier = Modifier.padding(spacing16dp),
                            accountState = accountState,
                            onAction = onAction,
                        )
                    }
                }

                PagerButton(
                    modifier = Modifier
                        .padding(spacing16dp)
                        .fillMaxWidth(),
                    isLastPage = pagerState.currentPage == pageCount - 1,
                    onPrevious = {
                        coroutineScope.launch {
                            pagerState.animateScrollToPage(
                                (pagerState.currentPage - 1).coerceAtLeast(0)
                            )
                        }
                        onAction(RegistrationAction.OnPrevious)
                    },
                    onNext = {
                        if(userState.hasErrors().not()) {
                            onAction(RegistrationAction.OnUserDetailsDone)
                        }
                    },
                    onSubmit = {
                        onAction(RegistrationAction.OnSubmit)
                    }
                )
            }

            LoadingView(
                modifier = Modifier.fillMaxSize()
                    .background(
                        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.5F)
                    ),
                shouldShow = state.isLoading
            )
        }
    }
}

@Composable
private fun PagerButton(
    modifier: Modifier = Modifier,
    isLastPage: Boolean,
    onPrevious: () -> Unit,
    onNext: () -> Unit,
    onSubmit: () -> Unit,
){
    Row(
        modifier = modifier.height(IntrinsicSize.Max),
        horizontalArrangement = Arrangement.spacedBy(spacing16dp)
    ) {
        if(isLastPage){
            AppButton(
                modifier = Modifier.weight(1F),
                text = stringResource(Res.string.prev_label),
                onClick = onPrevious
            )
        }
        AppButton(
            modifier = Modifier.weight(1F),
            text = stringResource(
                if(isLastPage) {
                    Res.string.submit_label
                } else {
                    Res.string.next_label
                }
            ),
            onClick = if(isLastPage) onSubmit else onNext
        )
    }
}

@Preview
@Composable
private fun RegistrationScreenPreview(){
    RiderComTheme {
        RegistrationScreenRoot(
            viewModel = viewModel<RegistrationViewModel>()
        )
    }
}