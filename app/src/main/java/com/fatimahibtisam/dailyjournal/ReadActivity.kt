package com.fatimahibtisam.dailyjournal

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ReadActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_read)

        val journalManager = JournalManager(this)
        val textView = findViewById<TextView>(R.id.tvContent)

        val filename = intent.getStringExtra("filename") ?: return
        val content = journalManager.readEntry(filename)

        textView.text = content
    }
}