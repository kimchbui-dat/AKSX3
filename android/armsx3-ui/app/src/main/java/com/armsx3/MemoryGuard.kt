package com.armsx3

import android.os.Debug
import android.util.Log

object MemoryGuard {
    private const val TAG = "KimSX3"
    private const val WARN_MB = 3500L
    private const val CRITICAL_MB = 4500L
    @Volatile private var running = false

    fun start() {
        if (running) return
        running = true
        Thread {
            while (running) {
                val info = Debug.MemoryInfo()
                Debug.getMemoryInfo(info)
                val mb = info.totalPss / 1024L
                when {
                    mb >= CRITICAL_MB -> Log.w(TAG, "RAM critical: $mb MB")
                    mb >= WARN_MB -> Log.w(TAG, "RAM warning: $mb MB")
                    else -> Log.i(TAG, "RAM: $mb MB")
                }try {
if (mb >= CRITICAL_MB) com.armsx3.core.ARMSX3().requestMemoryCleanup(2)
else if (mb >= WARN_MB) com.armsx3.core.ARMSX3().requestMemoryCleanup(1)
} catch (e: Throwable) {
}
                Thread.sleep(2000)
            }
        }.apply { isDaemon = true; name = "KimSX3-MemoryGuard" }.start()
    }

    fun stop() { running = false }
}
