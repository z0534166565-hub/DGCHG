package com.parentguard.kosherlock

import android.content.Context

/**
 * אחסון פשוט ומקומי (SharedPreferences) של:
 * - רשימת שמות החבילות (package names) שחסומים.
 * - קוד ה-PIN של ההורה, השומר על מסך הניהול.
 */
object BlockList {
    private const val PREFS = "kosherlock_prefs"
    private const val KEY_BLOCKED = "blocked_packages"
    private const val KEY_PIN = "pin_code"

    fun load(context: Context): Set<String> {
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        return prefs.getStringSet(KEY_BLOCKED, emptySet()) ?: emptySet()
    }

    fun save(context: Context, packages: Set<String>) {
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        prefs.edit().putStringSet(KEY_BLOCKED, packages).apply()
    }

    fun getPin(context: Context): String? {
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        return prefs.getString(KEY_PIN, null)
    }

    fun setPin(context: Context, pin: String) {
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        prefs.edit().putString(KEY_PIN, pin).apply()
    }
}
