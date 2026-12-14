package com.parentguard.kosherlock

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.parentguard.kosherlock.databinding.ActivityPinBinding

class PinLockActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPinBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPinBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val isSettingNewPin = intent.getStringExtra("mode") == "set"

        binding.pinTitle.text = if (isSettingNewPin)
            "הגדר קוד PIN חדש להורה"
        else
            getString(R.string.enter_pin_title)

        binding.btnConfirmPin.text = "אישור"

        binding.btnConfirmPin.setOnClickListener {
            val entered = binding.pinInput.text.toString()
            if (entered.length < 4) {
                Toast.makeText(this, "קוד PIN צריך לפחות 4 ספרות", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (isSettingNewPin) {
                BlockList.setPin(this, entered)
                Toast.makeText(this, "קוד ה-PIN נשמר", Toast.LENGTH_SHORT).show()
                openManagementScreen()
            } else {
                val savedPin = BlockList.getPin(this)
                if (savedPin == null || savedPin == entered) {
                    openManagementScreen()
                } else {
                    Toast.makeText(this, getString(R.string.wrong_pin), Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    /** פותח את מסך הניהול תוך דילוג על בדיקת ה-PIN החוזרת בתוך onCreate של MainActivity. */
    private fun openManagementScreen() {
        val intent = Intent(this, ManagementActivity::class.java)
        startActivity(intent)
        finish()
    }
}
