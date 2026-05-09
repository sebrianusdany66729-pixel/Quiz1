package com.example.q

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    private lateinit var etLoginUsername: EditText
    private lateinit var etLoginPassword: EditText
    private lateinit var tvErrorLoginUsername: TextView
    private lateinit var tvErrorLoginPassword: TextView
    private lateinit var btnLogin: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        // Terima data dari Register
        val usernameFromRegister = intent.getStringExtra("USERNAME") ?: ""
        val passwordFromRegister = intent.getStringExtra("PASSWORD") ?: ""
        val fullNameFromRegister = intent.getStringExtra("FULLNAME") ?: ""

        // Inisialisasi komponen
        etLoginUsername        = findViewById(R.id.etLoginUsername)
        etLoginPassword        = findViewById(R.id.etLoginPassword)
        tvErrorLoginUsername   = findViewById(R.id.tvErrorLoginUsername)
        tvErrorLoginPassword   = findViewById(R.id.tvErrorLoginPassword)
        btnLogin               = findViewById(R.id.btnLogin)

        // Tombol LOGIN
        btnLogin.setOnClickListener {
            val username = etLoginUsername.text.toString().trim()
            val password = etLoginPassword.text.toString().trim()

            // Reset error
            tvErrorLoginUsername.visibility = View.GONE
            tvErrorLoginPassword.visibility = View.GONE

            var valid = true

            // Validasi kosong
            if (username.isEmpty()) {
                tvErrorLoginUsername.text = "Username tidak boleh kosong!"
                tvErrorLoginUsername.visibility = View.VISIBLE
                valid = false
            }

            if (password.isEmpty()) {
                tvErrorLoginPassword.text = "Password tidak boleh kosong!"
                tvErrorLoginPassword.visibility = View.VISIBLE
                valid = false
            }

            // Validasi username & password harus sama dengan data register
            if (valid) {
                if (username != usernameFromRegister || password != passwordFromRegister) {
                    Toast.makeText(this, "Username atau Password salah!", Toast.LENGTH_SHORT).show()
                } else {
                    // Pindah ke Main Menu
                    val intent = Intent(this, MainMenuActivity::class.java)
                    intent.putExtra("FULLNAME", fullNameFromRegister)
                    startActivity(intent)
                    finish()
                }
            }
        }
    }
}