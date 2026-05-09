package com.example.q

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainMenuActivity : AppCompatActivity() {

    private lateinit var tvNamaUser: TextView
    private lateinit var btnLogout: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main_menu)

        // Terima data dari Login
        val fullName = intent.getStringExtra("FULLNAME") ?: "User"

        // Inisialisasi komponen
        tvNamaUser = findViewById(R.id.tvNamaUser)
        btnLogout  = findViewById(R.id.btnLogout)

        // Tampilkan nama user
        tvNamaUser.text = fullName

        // Tombol LOGOUT
        btnLogout.setOnClickListener {
            // Kembali ke halaman Register
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }
    }
}