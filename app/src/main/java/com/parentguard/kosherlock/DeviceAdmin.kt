package com.parentguard.kosherlock

import android.app.admin.DeviceAdminReceiver
import android.content.Context
import android.content.Intent

/**
 * כאשר הילד מנסה לכבות את הרשאת "מנהל ההתקן" דרך ההגדרות,
 * המערכת מציגה לו את הטקסט מתוך onDisableRequested לפני שהיא מאפשרת זאת.
 * זו לא חסימה מוחלטת (אנדרואיד תמיד מאפשר לכבות מנהל התקן דרך ההגדרות),
 * אבל זו שכבת הגנה נוספת שמקשה על כיבוי מקרי/חפוז של ההגנה.
 */
class DeviceAdmin : DeviceAdminReceiver() {

    override fun onEnabled(context: Context, intent: Intent) {
        super.onEnabled(context, intent)
    }

    override fun onDisableRequested(context: Context, intent: Intent): CharSequence {
        return context.getString(R.string.admin_disable_warning)
    }
}
