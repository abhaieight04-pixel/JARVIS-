package com.jarvis.assistant

import android.app.ActivityManager
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.BatteryManager
import android.os.Build
import android.os.Environment
import android.os.StatFs
import android.os.SystemClock
import java.util.Locale

object DeviceInfo {

    fun manufacturer(): String = Build.MANUFACTURER.replaceFirstChar { it.uppercase() }

    fun model(): String = Build.MODEL

    fun batteryPercent(context: Context): Int {
        val bm = context.getSystemService(Context.BATTERY_SERVICE) as BatteryManager
        return bm.getIntProperty(BatteryManager.BATTERY_PROPERTY_CAPACITY)
    }

    fun isCharging(context: Context): Boolean {
        val intent = context.registerReceiver(null, IntentFilter(Intent.ACTION_BATTERY_CHANGED))
        val status = intent?.getIntExtra(BatteryManager.EXTRA_STATUS, -1) ?: -1
        return status == BatteryManager.BATTERY_STATUS_CHARGING ||
            status == BatteryManager.BATTERY_STATUS_FULL
    }

    fun freeStorage(context: Context): String {
        val stat = StatFs(Environment.getDataDirectory().path)
        return gb(stat.availableBytes)
    }

    private fun gb(bytes: Long): String =
        String.format(Locale.ENGLISH, "%.1f GB", bytes / 1073741824.0)

    private fun uptime(): String {
        val totalMinutes = SystemClock.elapsedRealtime() / 60000
        return "${totalMinutes / 60}h ${totalMinutes % 60}m"
    }

    fun rows(context: Context): List<Pair<String, String>> {
        val stat = StatFs(Environment.getDataDirectory().path)
        val am = context.getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager
        val mem = ActivityManager.MemoryInfo()
        am.getMemoryInfo(mem)
        val metrics = context.resources.displayMetrics
        return listOf(
            "Manufacturer" to manufacturer(),
            "Model" to model(),
            "Android" to "${Build.VERSION.RELEASE} (API ${Build.VERSION.SDK_INT})",
            "Battery" to "${batteryPercent(context)}%" + if (isCharging(context)) " (charging)" else "",
            "Storage free" to gb(stat.availableBytes),
            "Storage total" to gb(stat.totalBytes),
            "RAM free" to gb(mem.availMem),
            "RAM total" to gb(mem.totalMem),
            "Screen" to "${metrics.widthPixels} x ${metrics.heightPixels}",
            "Uptime" to uptime()
        )
    }
}
