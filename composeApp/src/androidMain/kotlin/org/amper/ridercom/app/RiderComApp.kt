package org.amper.ridercom.app

import android.app.Activity
import android.app.Application
import android.os.Bundle
import androidx.activity.ComponentActivity
import org.amper.ridercom.app.data.local.initAndroidAppContext
import org.amper.ridercom.core.di.initKoin
import org.amper.ridercom.core.util.setCurrentActivity
import org.koin.android.ext.koin.androidContext

class RiderComApp: Application() {

    override fun onCreate() {
        super.onCreate()
        initKoin { androidContext(this@RiderComApp) }
        initAndroidAppContext(this@RiderComApp)

        registerActivityLifecycleCallbacks(object: ActivityLifecycleCallbacks{
            override fun onActivityCreated(p0: Activity, p1: Bundle?) {
                setCurrentActivity(p0 as ComponentActivity)
            }

            override fun onActivityStarted(p0: Activity) {}

            override fun onActivityResumed(p0: Activity) {}

            override fun onActivityPaused(p0: Activity) {}

            override fun onActivityStopped(p0: Activity) {}

            override fun onActivitySaveInstanceState(
                p0: Activity,
                p1: Bundle
            ) {}

            override fun onActivityDestroyed(p0: Activity) {}

        })
    }
}