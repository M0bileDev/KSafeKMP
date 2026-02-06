package com.example.ksafekmp

import android.app.Application

class KSafeApplication : Application(){
    override fun onCreate() {
        super.onCreate()
        AppModule.init(this.applicationContext)
    }
}