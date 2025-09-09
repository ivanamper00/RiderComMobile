package org.amper.ridercom.profile.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.Recommend
import androidx.compose.material.icons.filled.TwoWheeler
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.text.style.TextAlign
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import org.amper.ridercom.app.route.Route
import org.amper.ridercom.core.domain.model.BackData
import org.amper.ridercom.core.domain.model.ToToolBarBack
import org.amper.ridercom.core.ui.ImageLoader
import org.amper.ridercom.core.util.CollapsingNestedScrollConnection
import org.amper.ridercom.core.ui.CustomTabRow
import org.amper.ridercom.core.util.getConvertedTotal
import org.amper.ridercom.profile.ui.component.IconLabel
import org.amper.ridercom.profile.ui.tab.about.AboutView
import org.amper.ridercom.profile.ui.tab.activity.ActivitiesViewRoot
import org.amper.ridercom.profile.ui.tab.touchdown.TouchdownsViewRoot
import org.amper.ridercom.theme.RiderComTheme
import org.amper.ridercom.theme.font.fontSize24
import org.amper.ridercom.theme.spacing120dp
import org.amper.ridercom.theme.spacing16dp
import org.amper.ridercom.theme.spacing8dp
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel
import ridercom.composeapp.generated.resources.Res
import ridercom.composeapp.generated.resources.logout_label

@Preview
@Composable
private fun ProfileScreenPreview() {
    RiderComTheme {
        ProfileScreenRoot(
            viewModel = viewModel<ProfileViewModel>(),
            backData = BackData()
        )
    }
}

@Composable
fun ProfileScreenRoot(
    viewModel: ProfileViewModel = koinViewModel<ProfileViewModel>(),
    backData: BackData? = null,
    onNavigate: (Route) -> Unit = {}
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    ProfileScreen(
        state = state,
        onAction = viewModel::onAction,
        backData = backData,
        onNavigate = onNavigate,
    )
}

@Composable
private fun ProfileScreen(
    state: ProfileState,
    onAction: (ProfileAction) -> Unit,
    backData: BackData?,
    onNavigate: (Route) -> Unit
) {
    val collapsingNestedScrollConnection = remember {
        CollapsingNestedScrollConnection(0.23F)
    }

    if(state.isLoggedOut){
        onNavigate(Route.Splash)
    }

    Scaffold(
        modifier = Modifier
            .nestedScroll(collapsingNestedScrollConnection),
        containerColor = MaterialTheme.colorScheme.surface,
        topBar = {
            backData?.ToToolBarBack(
                actions = {
                    TextButton(
                        onClick = {
                            onAction(ProfileAction.Logout)
                        }
                    ) {
                        Text(
                            text = stringResource(Res.string.logout_label),
                            style = MaterialTheme.typography.bodyMedium.copy(
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth()
                    .fillMaxHeight(collapsingNestedScrollConnection.collapsingHeight)
                    .clipToBounds(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceAround
            ) {
                ElevatedCard(
                    modifier = Modifier
                        .fillMaxWidth(0.35F)
                        .aspectRatio(1F),
                    shape = CircleShape,
                    elevation = CardDefaults.elevatedCardElevation(defaultElevation = spacing8dp)
                ) {
                    ImageLoader(
                        modifier = Modifier.fillMaxSize()
                            .padding(spacing8dp)
                            .clip(CircleShape),
                        url = state.profile.profilePic.orEmpty()
                    )
                }
            }
            Column (
                modifier = Modifier
                    .clip(RoundedCornerShape(topStart = spacing120dp))
                    .background(color = MaterialTheme.colorScheme.background)
                    .fillMaxSize()
                    .padding(top = spacing16dp),
                verticalArrangement = Arrangement.spacedBy(spacing8dp),
            ) {

                Text(
                    modifier = Modifier
                        .fillMaxWidth(),
                    text = state.profile.username.orEmpty(),
                    style = MaterialTheme.typography.bodyLarge.copy(
                        color = MaterialTheme.colorScheme.onBackground,
                        fontSize = fontSize24
                    ),
                    textAlign = TextAlign.Center
                )
                Text(
                    modifier = Modifier
                        .fillMaxWidth(),
                    text = state.profile.address.orEmpty(),
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = MaterialTheme.colorScheme.onBackground
                    ),
                    textAlign = TextAlign.Center
                )

                Row(
                    modifier = Modifier.fillMaxWidth()
                        .padding(top = spacing8dp),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    IconLabel(
                        imageVector = Icons.Filled.TwoWheeler,
                        contentColor = MaterialTheme.colorScheme.onBackground,
                        label = state.profile.distance.getConvertedTotal()
                    )
                    IconLabel(
                        imageVector = Icons.Filled.Flag,
                        contentColor = MaterialTheme.colorScheme.onBackground,
                        label = state.profile.destinationCount.toString()
                    )
                    IconLabel(
                        imageVector = Icons.Filled.Recommend,
                        contentColor = MaterialTheme.colorScheme.onBackground,
                        label = state.profile.rating.toString()
                    )
                }

                CustomTabRow(
                    modifier = Modifier.fillMaxSize(),
                    tabs = ProfileTabEnum.entries,
                    startTab = ProfileTabEnum.ACTIVITIES,
                ) {
                    when (it) {
                        ProfileTabEnum.ACTIVITIES -> {
                            ActivitiesViewRoot(
                                onNavigate = onNavigate
                            )
                        }

                        ProfileTabEnum.ABOUT -> {
                            AboutView(
                                profile = state.profile
                            )
                        }

                        ProfileTabEnum.TOUCHDOWNS -> {
                            TouchdownsViewRoot(
                                onNavigate = onNavigate
                            )
                        }
                    }
                }
            }
        }
    }
}