package org.amper.ridercom.core.di

import androidx.activity.ComponentActivity
import androidx.appcompat.app.AppCompatActivity
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.engine.okhttp.OkHttp
import org.amper.ridercom.core.util.PermissionManager
import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

actual val platformModule: Module = module {
    single<HttpClientEngine> { OkHttp.create() }
    singleOf(::PermissionManager)
}