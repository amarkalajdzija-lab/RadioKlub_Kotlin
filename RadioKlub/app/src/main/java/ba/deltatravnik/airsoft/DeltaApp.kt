package ba.deltatravnik.airsoft

import android.app.Application

class DeltaApp : Application() {

    companion object {
        lateinit var instance: DeltaApp
            private set
    }

    override fun onCreate() {
        super.onCreate()
        instance = this
    }
}
