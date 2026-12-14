package com.parentguard.kosherlock

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.parentguard.kosherlock.databinding.ActivityBlockedBinding

class BlockedAppActivity : AppCompatActivity() {

    private lateinit var binding: ActivityBlockedBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBlockedBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.blockedTitle.text = getString(R.string.blocked_title)
        binding.blockedBody.text = getString(R.string.blocked_body)
        binding.btnClose.text = getString(R.string.btn_close)

        binding.btnClose.setOnClickListener { finish() }
    }
}
