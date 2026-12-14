package com.parentguard.kosherlock

import android.accessibilityservice.AccessibilityService
import android.content.Intent
import android.view.accessibility.AccessibilityEvent

/**
 * בכל פעם שמסך/אפליקציה חדשים עולים לקדמת הבמה, אנדרואיד שולח אירוע
 * TYPE_WINDOW_STATE_CHANGED. אנחנו בודקים את שם החבילה (package name)
 * מול רשימת החסימות שההורה שמר, ואם היא חסומה - שולחים את המכשיר
 * הביתה ומציגים מסך "חסום".
 *
 * שים לב: זו חסימה ברמת האפליקציה (כשהיא נפתחת היא נסגרת מיד).
 * זה לא דורש root ולא דורש שינוי קבצי מערכת.
 */
class BlockerAccessibilityService : AccessibilityService() {

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        val pkg = event?.packageName?.toString() ?: return
        if (pkg == packageName) return // לעולם לא לחסום את עצמנו

        val blocked = BlockList.load(this)
        if (blocked.contains(pkg)) {
            performGlobalAction(GLOBAL_ACTION_HOME)

            val intent = Intent(this, BlockedAppActivity::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            intent.putExtra("blocked_package", pkg)
            startActivity(intent)
        }
    }

    override fun onInterrupt() {
        // לא נדרש טיפול מיוחד
    }
}
