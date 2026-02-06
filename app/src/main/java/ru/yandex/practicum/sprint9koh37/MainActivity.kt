package ru.yandex.practicum.sprint9koh37

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    companion object {
        const val TAG = "SPRINT_9"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            val ime = insets.getInsets(WindowInsetsCompat.Type.ime())
            val displayCutout = insets.getInsets(WindowInsetsCompat.Type.displayCutout())
            Log.d(TAG, "setOnApplyWindowInsetsListener: systemBars.bottom=${systemBars.bottom}")
            Log.d(TAG, "setOnApplyWindowInsetsListener: ime.bottom=${ime.bottom}")
            v.setPadding(displayCutout.left, systemBars.top, displayCutout.right, systemBars.bottom)
            insets
        }

    }
}