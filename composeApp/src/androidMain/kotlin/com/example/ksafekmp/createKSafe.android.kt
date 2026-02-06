package com.example.ksafekmp

import android.annotation.SuppressLint
import android.content.Context
import eu.anifantakis.lib.ksafe.KSafe

//for testing purposes, do not use in production code
@SuppressLint("StaticFieldLeak")
object AppModule {
    private var applicationContext: Context? = null

    val kSafe by lazy {
        KSafe(
            applicationContext ?: throw IllegalStateException("Application context cannot be null!")
        )
    }

    fun init(context: Context) {
        applicationContext = context.applicationContext
    }
}

actual fun createKSafe(): KSafe = AppModule.kSafe