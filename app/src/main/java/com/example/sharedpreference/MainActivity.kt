package com.example.sharedpreference

import android.content.Context
import android.os.Bundle
import android.provider.Settings.Global.putString
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.edit
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.sharedpreference.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    private val PREFS_NAME = "my_prefs"
    private val KEY_NAME = "key_name"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)

        binding.saveBtn.setOnClickListener {
            val name = binding.nameET.text.toString().trim()


            if (name.isNotEmpty()) {
                val prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
                prefs.edit { putString(KEY_NAME, name) }

                val savedName = prefs.getString(KEY_NAME, null)
                binding.savedNameTV.text = "Saved: ${savedName ?: "(none)"}"
            }

        }
    }
}