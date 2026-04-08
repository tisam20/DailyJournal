package com.fatimahibtisam.dailyjournal

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate

class MainActivity : AppCompatActivity() {

    private lateinit var journalManager: JournalManager
    private lateinit var listView: ListView
    private lateinit var btnTambah: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val prefs = PreferencesManager(this)

        if (prefs.isDarkMode()) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
        } else {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
        }

        setContentView(R.layout.activity_main)
        val btnSettings = findViewById<Button>(R.id.btnSettings)

        btnSettings.setOnClickListener {
            startActivity(Intent(this, SettingsActivity::class.java))
        }

        journalManager = JournalManager(this)

        listView = findViewById(R.id.listView)
        btnTambah = findViewById(R.id.btnTambah)

        btnTambah.setOnClickListener {
            startActivity(Intent(this, WriteActivity::class.java))
        }

        loadData()
    }

    override fun onResume() {
        super.onResume()
        loadData()
    }

    private fun loadData() {
        val entries = journalManager.getAllEntries()

        if (entries.isEmpty()) {
            val emptyList = listOf("Belum ada jurnal")
            listView.adapter = ArrayAdapter(
                this,
                android.R.layout.simple_list_item_1,
                emptyList
            )
            return
        }

        listView.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            entries
        )

        listView.setOnItemClickListener { _, _, position, _ ->
            val intent = Intent(this, ReadActivity::class.java)
            intent.putExtra("filename", entries[position])
            startActivity(intent)
        }

        listView.setOnItemLongClickListener { _, _, position, _ ->
            val filename = entries[position]
            journalManager.deleteEntry(filename)
            loadData()
            true
        }
    }
}