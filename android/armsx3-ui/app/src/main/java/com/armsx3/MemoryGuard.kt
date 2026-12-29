
package com.armsx3

import android.os.Debug
import android.util.Log

object MemoryGuard {
private const val TAG = "KimSX3"
private const val CRITICAL_MB = 2100L
@Volatile private var running = false

external fun cleanRam()

fun start() {
if (running) return
running = true
Thread {
while (running) {
val info = Debug.MemoryInfo()
Debug.getMemoryInfo(info)
val mb = info.totalPss / 1024L
Log.i(TAG, "RAM: $mb MB")
if (mb >= CRITICAL_MB) {
try { cleanRam() } catch (e: Throwable) { }
}
Thread.sleep(2000)
}
}.start()
}
}
