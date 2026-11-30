package com.example.cleanenergies

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity

class CleanLogin : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_clean_login)
    }
    fun openMain(v: View) {
        val intent = Intent(this@CleanLogin, CleanLanding::class.java)
        startActivity(intent)
    }
}
