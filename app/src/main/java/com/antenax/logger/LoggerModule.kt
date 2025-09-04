package com.antenax.logger

import android.util.Log
import com.facebook.react.bridge.ReactApplicationContext
import com.facebook.react.bridge.ReactContextBaseJavaModule
import com.facebook.react.bridge.ReactMethod

class LoggerModule(reactContext: ReactApplicationContext) : ReactContextBaseJavaModule(reactContext) {
  override fun getName() = "Logger"

  @ReactMethod
  fun d(tag: String, msg: String) { Log.d(tag, msg) }

  @ReactMethod
  fun i(tag: String, msg: String) { Log.i(tag, msg) }

  @ReactMethod
  fun e(tag: String, msg: String) { Log.e(tag, msg) }
}
