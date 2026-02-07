package ru.yandex.practicum.sprint9koh37

import android.os.Bundle
import android.telephony.PhoneNumberFormattingTextWatcher
import android.text.Editable
import android.text.TextWatcher
import android.util.Log
import android.widget.Button
import android.widget.EditText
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

        setTheme(when ((Math.random()*3).toInt()) {
            0 -> R.style.Theme_Sprint9koh37_Opt1
            1 -> R.style.Theme_Sprint9koh37_Opt2
            2 -> R.style.Theme_Sprint9koh37_Opt3
            else -> R.style.Theme_Sprint9koh37_Opt1
        })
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

        val etPhone: EditText = findViewById(R.id.etPhone)

        etPhone.addTextChangedListener(PhoneNumberFormattingTextWatcher())

    }
}

interface Attrs {
    val titleTextColor: Int
}