package com.fatimahibtisam.dailyjournal

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Switch
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate

class SettingsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        val prefs = PreferencesManager(this)

        val etName = findViewById<EditText>(R.id.etName)
        val switchDark = findViewById<Switch>(R.id.switchDark)
        val btnSave = findViewById<Button>(R.id.btnSave)

        etName.setText(prefs.getUserName())
        switchDark.isChecked = prefs.isDarkMode()

        btnSave.setOnClickListener {
            prefs.setUserName(etName.text.toString())
            prefs.setDarkMode(switchDark.isChecked)

            if (switchDark.isChecked) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
            }

            recreate()
        }
    }
}