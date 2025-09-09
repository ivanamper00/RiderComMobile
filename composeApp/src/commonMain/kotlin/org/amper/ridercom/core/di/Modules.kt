package org.amper.ridercom.core.di

import org.amper.ridercom.activity.ui.UserActivityViewModel
import org.amper.ridercom.app.data.local.AppPreferenceRepo
import org.amper.ridercom.app.data.local.createDataStore
import org.amper.ridercom.app.data.remote.HttpClientFactory
import org.amper.ridercom.app.domain.local.AppPreferenceRepository
import org.amper.ridercom.auth.domain.AuthRepo
import org.amper.ridercom.auth.domain.AuthRepository
import org.amper.ridercom.auth.ui.login.LoginViewModel
import org.amper.ridercom.auth.ui.registration.RegistrationViewModel
import org.amper.ridercom.home.ui.HomeViewModel
import org.amper.ridercom.landing.ui.LandingViewModel
import org.amper.ridercom.map.domain.MapsRepo
import org.amper.ridercom.map.domain.MapsRepository
import org.amper.ridercom.map.ui.create.CreateActivityViewModel
import org.amper.ridercom.map.ui.current.ActivityViewModel
import org.amper.ridercom.messaging.ui.MessagingViewModel
import org.amper.ridercom.notification.ui.NotificationViewModel
import org.amper.ridercom.profile.ui.ProfileViewModel
import org.amper.ridercom.profile.ui.tab.touchdown.TouchdownViewModel
import org.amper.ridercom.splash.ui.SplashViewModel
import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

expect val platformModule: Module
val sharedModule = module {
    single { HttpClientFactory.create(get()) }
    single { createDataStore() }
    singleOf(::AppPreferenceRepo).bind<AppPreferenceRepository>()
    singleOf(::AuthRepo).bind<AuthRepository>()
    singleOf(::MapsRepo).bind<MapsRepository>()

    viewModelOf(::RegistrationViewModel)
    viewModelOf(::LoginViewModel)
    viewModelOf(::UserActivityViewModel)
    viewModelOf(::SplashViewModel)
    viewModelOf(::NotificationViewModel)
    viewModelOf(::MessagingViewModel)
    viewModelOf(::ProfileViewModel)
    viewModelOf(::HomeViewModel)
    viewModelOf(::TouchdownViewModel)
    viewModelOf(::LandingViewModel)
    viewModelOf(::CreateActivityViewModel)
    viewModelOf(::ActivityViewModel)
}