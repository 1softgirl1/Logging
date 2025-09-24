package com.example.logging
import android.util.Log
import android.widget.Button
import android.widget.EditText

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import timber.log.Timber
import timber.log.Timber.DebugTree

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val button_log: Button = findViewById(R.id.button_log)
        val button_timber: Button = findViewById(R.id.button_timber)
        val editText: EditText = findViewById(R.id.editText)

        button_log.setOnClickListener {
            val textFromEditText = editText.text.toString()
            Log.v("From EditText", textFromEditText)
        }

        Timber.plant(DebugTree())
        button_timber.setOnClickListener {
            val textFromEditText = editText.text.toString()
            Timber.v(textFromEditText)
        }

    }
}