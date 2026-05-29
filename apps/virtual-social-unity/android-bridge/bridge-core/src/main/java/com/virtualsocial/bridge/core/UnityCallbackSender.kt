package com.virtualsocial.bridge.core

object UnityCallbackSender {
    const val GAME_OBJECT = "NativeBridgeDispatcher"
    const val METHOD = "OnNativeCallback"

    fun describeTarget(): String {
        return "$GAME_OBJECT::$METHOD"
    }
}
