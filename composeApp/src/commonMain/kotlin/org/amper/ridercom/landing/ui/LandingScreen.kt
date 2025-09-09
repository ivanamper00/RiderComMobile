package org.amper.ridercom.landing.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddRoad
import androidx.compose.material.icons.filled.TwoWheeler
import androidx.compose.material3.BottomAppBarDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import org.amper.ridercom.app.route.Route
import org.amper.ridercom.core.util.PermissionManager
import org.amper.ridercom.core.util.PermissionStatus
import org.amper.ridercom.home.ui.HomeScreenRoot
import org.amper.ridercom.landing.domain.model.NavBarItem
import org.amper.ridercom.landing.ui.component.BottomNavBar
import org.amper.ridercom.landing.ui.component.ProfileIcon
import org.amper.ridercom.notification.ui.NotificationScreenRoot
import org.amper.ridercom.theme.RiderComTheme
import org.amper.ridercom.theme.font.fontSize36
import org.amper.ridercom.theme.spacing16dp
import org.amper.ridercom.theme.spacing8dp
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.getKoin
import org.koin.compose.viewmodel.koinViewModel
import ridercom.composeapp.generated.resources.Res
import ridercom.composeapp.generated.resources.app_name
import ridercom.composeapp.generated.resources.activity_title
import ridercom.composeapp.generated.resources.notification_label
import ridercom.composeapp.generated.resources.settings_label

@Composable
fun LandingScreenRoot(
    permissionManager: PermissionManager = getKoin().get<PermissionManager>(),
    viewModel: LandingViewModel = koinViewModel<LandingViewModel>(),
    onNavigate: (Route) -> Unit = {}
){
    val state by viewModel.state.collectAsStateWithLifecycle()
    LandingScreen(
        permissionManager = permissionManager,
        state = state,
        onNavigate = onNavigate
    )
}

private var bottomBarH: Float? = null
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun LandingScreen(
    permissionManager: PermissionManager,
    state: LandingState,
    onNavigate: (Route) -> Unit
) {
    var hasEvent by remember { mutableStateOf(false) }
    val navController = rememberNavController()
    val bottomScrollBehavior = BottomAppBarDefaults.exitAlwaysScrollBehavior()
    var bottomBarHeight by remember { mutableStateOf(bottomBarH) }
    val defaultAppBarTitle = stringResource(Res.string.app_name)
    var appBarTitle by remember { mutableStateOf(defaultAppBarTitle) }

    LaunchedEffect(Unit) {
        when(permissionManager.checkPermissionStatus()){
            PermissionStatus.Denied,
            PermissionStatus.NotDetermined -> {
                permissionManager.requestPermission()
            }
            else -> {}
        }
    }
    Scaffold(
        modifier = Modifier
            .nestedScroll(bottomScrollBehavior.nestedScrollConnection),
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background,
                    scrolledContainerColor = MaterialTheme.colorScheme.background,
                ),
                actions = {
                    ProfileIcon(
                        url = state.profileUrl,
                        modifier = Modifier.padding(end = spacing16dp),
                        onClick = {
                            onNavigate(Route.Profile)
                        },
                    )
                },
                title = {
                    Text(
                        text = appBarTitle,
                        style = MaterialTheme.typography.bodyLarge.copy(
                            fontSize = fontSize36,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                    )
                },
            )
        },
        bottomBar ={
            Box(
                modifier = Modifier.navigationBarsPadding(),
                contentAlignment = Alignment.BottomCenter
            ) {
                BottomNavBar(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(spacing8dp)
                        .clip(RoundedCornerShape(spacing8dp))
                        .onGloballyPositioned {
                            if(bottomBarH == null){
                                bottomBarH = it.size.height.toFloat()
                            }
                            bottomBarH?.let { height ->
                                bottomBarHeight = it.size.height / height
                            }
                        },
                    navBarItems = NavBarItem.entries,
                    onClick = {
                        when(it){
                            NavBarItem.HOME -> {
                                navController.navigate(Route.Home) {
                                    restoreState = true
                                }
                            }
                            NavBarItem.SETTINGS -> {
                                navController.navigate(Route.Settings) {
                                    restoreState = true
                                }
                            }
                            NavBarItem.NOTIFICATIONS -> {
                                navController.navigate(Route.Notifications){
                                    restoreState = true
                                }
                            }
                            NavBarItem.ACTIVITIES -> {
                                navController.navigate(Route.Activities){
                                    restoreState = true
                                }
                            }
                        }
                    },
                    startNavItem = NavBarItem.HOME,
                    scrollBehavior = bottomScrollBehavior
                )
                FloatingActionButton(
                    modifier = Modifier.align(
                        Alignment.BottomCenter
                    ).graphicsLayer {
                        alpha = bottomBarHeight ?: 0F
                    }.padding(bottom = 68.dp),
                    onClick = {
                        if(bottomBarHeight == 1F){
                            onNavigate(
                                if(hasEvent){
                                    Route.Event
                                } else {
                                    Route.CreateEvent
                                }
                            )
                        }
                    },
                    containerColor = MaterialTheme.colorScheme.onBackground,
                    shape = CircleShape
                ) {
                    Icon(
                        imageVector = if(hasEvent) {
                            Icons.Default.TwoWheeler
                        } else {
                            Icons.Default.AddRoad
                        },
                        contentDescription = null,
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            modifier = Modifier.padding(top = innerPadding.calculateTopPadding()),
            navController = navController,
            startDestination = Route.Home
        ) {
            composable<Route.Home> {
                appBarTitle = defaultAppBarTitle
                HomeScreenRoot()
            }

            composable<Route.Settings> {
                appBarTitle = stringResource(Res.string.settings_label)
            }

            composable<Route.Notifications> {
                appBarTitle = stringResource(Res.string.notification_label)
                NotificationScreenRoot()
            }

            composable<Route.Activities> {
                appBarTitle = stringResource(Res.string.activity_title)
            }
        }
    }
}

@Composable
@Preview
private fun HomeScreenPreview(){
    RiderComTheme {
        LandingScreenRoot()
    }
}