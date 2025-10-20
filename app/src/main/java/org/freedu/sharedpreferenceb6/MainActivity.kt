package org.freedu.sharedpreferenceb6

import android.content.Context
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import org.freedu.sharedpreferenceb6.databinding.ActivityMainBinding
import androidx.core.content.edit

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    private val PREFS_NAME = "my_prefs"
    private val KEY_NAME = "key_name"
    private val KEY_NOTIFY = "key_notify"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)



        loadPreferences()

        binding.saveBtn.setOnClickListener {
            val name = binding.nameET.text.toString().trim()
            val notify = binding.notifySwitch.isChecked

            if (name.isEmpty()) {
                Toast.makeText(this, "Please enter your name", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            prefs.edit().apply {
                putString(KEY_NAME, name)
                putBoolean(KEY_NOTIFY, notify)
                apply()
            }

            Toast.makeText(this, "Saved Successfully", Toast.LENGTH_SHORT).show()
            updateSavedDataText(name, notify)
        }

        binding.clearBtn.setOnClickListener {
            val prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            prefs.edit { clear() }
            binding.nameET.setText("")
            binding.notifySwitch.isChecked = false
            updateSavedDataText(null, false)
            Toast.makeText(this, "Data Cleared", Toast.LENGTH_SHORT).show()
        }
    }

    private fun loadPreferences() {
        val prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val savedName = prefs.getString(KEY_NAME, null)
        val savedNotify = prefs.getBoolean(KEY_NOTIFY, false)

        if (savedName != null) {
            binding.nameET.setText(savedName)
            binding.notifySwitch.isChecked = savedNotify
            updateSavedDataText(savedName, savedNotify)
        } else {
            updateSavedDataText(null, false)
        }
    }

    private fun updateSavedDataText(name: String?, notify: Boolean) {
        binding.savedDataTV.text = if (name == null) {
            "Saved: (none)"
        } else {
            "Saved: Name = $name  •  Notifications = ${if (notify) "ON" else "OFF"}"
        }
    }
}