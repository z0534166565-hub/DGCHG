package com.parentguard.kosherlock

import android.app.admin.DevicePolicyManager
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.pm.ApplicationInfo
import android.os.Bundle
import android.provider.Settings
import android.widget.ArrayAdapter
import android.widget.CheckBox
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.parentguard.kosherlock.databinding.ActivityMainBinding

data class AppRow(val label: String, val packageName: String, var checked: Boolean)

/**
 * מסך הניהול בפועל. לא נגיש ישירות - מגיעים אליו רק דרך MainActivity,
 * שבודק PIN לפני כן (ראה PinLockActivity).
 */
class ManagementActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var rows: MutableList<AppRow>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.titleText.text = getString(R.string.title_main)
        binding.labelApps.text = getString(R.string.label_apps)
        binding.btnEnableAccessibility.text = getString(R.string.btn_enable_accessibility)
        binding.btnEnableAdmin.text = getString(R.string.btn_enable_admin)
        binding.btnSetPin.text = getString(R.string.btn_set_pin)
        binding.btnSave.text = getString(R.string.btn_save)

        binding.btnEnableAccessibility.setOnClickListener {
            startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
        }

        binding.btnEnableAdmin.setOnClickListener {
            val dpm = getSystemService(Context.DEVICE_POLICY_SERVICE) as DevicePolicyManager
            val adminComponent = ComponentName(this, DeviceAdmin::class.java)
            if (!dpm.isAdminActive(adminComponent)) {
                val intent = Intent(DevicePolicyManager.ACTION_ADD_DEVICE_ADMIN)
                intent.putExtra(DevicePolicyManager.EXTRA_DEVICE_ADMIN, adminComponent)
                startActivity(intent)
            } else {
                Toast.makeText(this, "מנהל ההתקן כבר פעיל", Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnSetPin.setOnClickListener {
            startActivity(Intent(this, PinLockActivity::class.java).putExtra("mode", "set"))
        }

        loadAppList()

        binding.btnSave.setOnClickListener {
            val blocked = rows.filter { it.checked }.map { it.packageName }.toSet()
            BlockList.save(this, blocked)
            Toast.makeText(this, getString(R.string.saved_toast), Toast.LENGTH_SHORT).show()
        }
    }

    /** טוען את רשימת האפליקציות המותקנות (לא אפליקציות מערכת) ומסמן את מה שכבר חסום. */
    private fun loadAppList() {
        val pm = packageManager
        val currentlyBlocked = BlockList.load(this)

        val installed = pm.getInstalledApplications(0)
            .filter { app -> app.flags and ApplicationInfo.FLAG_SYSTEM == 0 }
            .filter { app -> app.packageName != packageName }

        rows = installed.map { app ->
            val label = pm.getApplicationLabel(app).toString()
            AppRow(label, app.packageName, currentlyBlocked.contains(app.packageName))
        }.sortedBy { it.label.lowercase() }.toMutableList()

        val adapter = object : ArrayAdapter<AppRow>(this, R.layout.item_app, rows) {
            override fun getView(position: Int, convertView: android.view.View?, parent: android.view.ViewGroup): android.view.View {
                val view = convertView ?: layoutInflater.inflate(R.layout.item_app, parent, false)
                val row = rows[position]
                val checkBox = view.findViewById<CheckBox>(R.id.checkBox)
                val nameView = view.findViewById<android.widget.TextView>(R.id.appName)
                nameView.text = row.label
                checkBox.setOnCheckedChangeListener(null)
                checkBox.isChecked = row.checked
                checkBox.setOnCheckedChangeListener { _, isChecked -> row.checked = isChecked }
                return view
            }
        }
        binding.appsListView.adapter = adapter
    }
}
