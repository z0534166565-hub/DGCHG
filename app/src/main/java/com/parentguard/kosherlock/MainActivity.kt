package com.parentguard.kosherlock

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

/**
 * נקודת הכניסה היחידה שמופיעה במגירת האפליקציות.
 * תפקידה היחיד הוא לנתב: אם עוד אין PIN - למסך הגדרת PIN ראשוני.
 * אם כבר יש PIN - למסך הזנת PIN, ורק לאחריו למסך הניהול האמיתי.
 */
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val intent = if (BlockList.getPin(this) == null) {
            Intent(this, PinLockActivity::class.java).putExtra("mode", "set")
        } else {
            Intent(this, PinLockActivity::class.java).putExtra("mode", "enter")
        }
        startActivity(intent)
        finish()
    }
}
