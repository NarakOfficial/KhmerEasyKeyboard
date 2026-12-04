package com.khmereasy.keyboard

import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.view.inputmethod.InputMethodManager
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var tvStatus: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnEnable = findViewById<Button>(R.id.btnEnableKeyboard)
        val btnSelect = findViewById<Button>(R.id.btnSelectKeyboard)
        tvStatus = findViewById(R.id.tvStatus)

        btnEnable.setOnClickListener {
            startActivity(Intent(Settings.ACTION_INPUT_METHOD_SETTINGS))
        }

        btnSelect.setOnClickListener {
            val imm = getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
            imm.showInputMethodPicker()
        }
    }

    override fun onResume() {
        super.onResume()
        val imm = getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
        val isEnabled = imm.enabledInputMethodList.any { it.packageName == packageName }
        tvStatus.text = if (isEnabled) {
            "ស្ថានភាព៖ បានបើកដំណើរការ Khmer Easy Keyboard រួចរាល់ — សូមជ្រើសរើសវាជាក្តារចុចលំនាំដើម!"
        } else {
            "ស្ថានភាព៖ មិនទាន់បានបើកក្នុង Settings នៅឡើយទេ។ សូមចុចប៊ូតុងទី ១ ខាងលើ។"
        }
    }
}
