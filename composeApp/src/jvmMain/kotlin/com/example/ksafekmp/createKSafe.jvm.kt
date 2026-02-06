package com.example.ksafekmp

import eu.anifantakis.lib.ksafe.KSafe

private val kSafe by lazy {
    KSafe()
}

actual fun createKSafe(): KSafe = kSafe