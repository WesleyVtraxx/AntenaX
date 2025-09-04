// android/app/src/main/java/com/antenax/nativeposter/NativePosterModule.kt
package com.antenax.nativeposter

import com.facebook.react.bridge.*
import okhttp3.*
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.RequestBody.Companion.toRequestBody

class NativePosterModule(reactContext: ReactApplicationContext) : ReactContextBaseJavaModule(reactContext) {
  override fun getName() = "NativePoster"
  private val client = OkHttpClient()

  @ReactMethod
  fun postJson(url: String, body: String, promise: Promise) {
    try {
      val reqBody = body.toRequestBody("application/json; charset=utf-8".toMediaType())
      val req = Request.Builder().url(url).post(reqBody).build()
      client.newCall(req).enqueue(object: Callback {
        override fun onFailure(call: Call, e: java.io.IOException) { promise.reject("ERR", e) }
        override fun onResponse(call: Call, response: Response) {
          response.use {
            if (it.isSuccessful) promise.resolve(it.code)
            else promise.reject("HTTP_"+it.code, it.body?.string())
          }
        }
      })
    } catch (e: Exception) { promise.reject("ERR", e) }
  }
}
