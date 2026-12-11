package com.jarvis.assistant

import android.content.Context
import java.time.LocalDate
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.util.Locale

object CommandProcessor {

    fun reply(context: Context, raw: String): String {
        val q = raw.lowercase(Locale.ENGLISH).trim()
        return when {
            "help" in q ->
                "Right now I can tell you the time, the date, your battery level, " +
                    "and your phone status. Notifications, calls, alarms and voice are coming in later stages."

            "how are you" in q ->
                "All systems running normally. How can I help?"

            "time" in q ->
                "It is " + LocalTime.now().format(DateTimeFormatter.ofPattern("hh:mm a", Locale.ENGLISH)) + "."

            "date" in q || "today" in q || "day" in q ->
                "Today is " + LocalDate.now().format(DateTimeFormatter.ofPattern("EEEE, d MMMM yyyy", Locale.ENGLISH)) + "."

            "battery" in q -> {
                val pct = DeviceInfo.batteryPercent(context)
                val state = if (DeviceInfo.isCharging(context)) "and charging" else "and not charging"
                "Battery is at $pct percent $state."
            }

            "storage" in q ->
                "You have " + DeviceInfo.freeStorage(context) + " of storage free."

            "status" in q ->
                "Battery " + DeviceInfo.batteryPercent(context) + " percent, " +
                    DeviceInfo.freeStorage(context) + " storage free, running " +
                    DeviceInfo.manufacturer() + " " + DeviceInfo.model() + "."

            "hello" in q || "hi" == q || "hey" in q ->
                "Hello. JARVIS at your service."

            else ->
                "I don't know that command yet. Type \"help\" to see what I can do."
        }
    }
}
