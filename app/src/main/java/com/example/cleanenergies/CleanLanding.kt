package com.example.cleanenergies

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class CleanLanding : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_clean_landing)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = getString(R.string.app_name)
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
