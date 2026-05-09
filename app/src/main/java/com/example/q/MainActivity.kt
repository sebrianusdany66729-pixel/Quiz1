package com.example.q

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var etUsername: EditText
    private lateinit var etPassword: EditText
    private lateinit var etConfirmPassword: EditText
    private lateinit var etFullName: EditText

    private lateinit var tvErrorUsername: TextView
    private lateinit var tvErrorPassword: TextView
    private lateinit var tvErrorConfirmPassword: TextView
    private lateinit var tvErrorFullName: TextView

    private lateinit var tvResultUsername: TextView
    private lateinit var tvResultFullName: TextView
    private lateinit var layoutResult: LinearLayout

    private lateinit var btnDaftar: Button
    private lateinit var btnReset: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etUsername        = findViewById(R.id.etUsername)
        etPassword        = findViewById(R.id.etPassword)
        etConfirmPassword = findViewById(R.id.etConfirmPassword)
        etFullName        = findViewById(R.id.etFullName)

        tvErrorUsername        = findViewById(R.id.tvErrorUsername)
        tvErrorPassword        = findViewById(R.id.tvErrorPassword)
        tvErrorConfirmPassword = findViewById(R.id.tvErrorConfirmPassword)
        tvErrorFullName        = findViewById(R.id.tvErrorFullName)

        tvResultUsername = findViewById(R.id.tvResultUsername)
        tvResultFullName = findViewById(R.id.tvResultFullName)
        layoutResult     = findViewById(R.id.layoutResult)

        btnDaftar = findViewById(R.id.btnDaftar)
        btnReset  = findViewById(R.id.btnReset)

        btnDaftar.setOnClickListener {
            validasiForm()
        }

        btnReset.setOnClickListener {
            resetForm()
        }
    }

    private fun validasiForm() {
        val username        = etUsername.text.toString().trim()
        val password        = etPassword.text.toString().trim()
        val confirmPassword = etConfirmPassword.text.toString().trim()
        val fullName        = etFullName.text.toString().trim()

        sembunyikanSemuaError()

        var valid = true

        if (username.isEmpty()) {
            tvErrorUsername.text = "Username tidak boleh kosong!"
            tvErrorUsername.visibility = View.VISIBLE
            valid = false
        }

        if (password.isEmpty()) {
            tvErrorPassword.text = "Password tidak boleh kosong!"
            tvErrorPassword.visibility = View.VISIBLE
            valid = false
        }

        if (confirmPassword.isEmpty()) {
            tvErrorConfirmPassword.text = "Confirm Password tidak boleh kosong!"
            tvErrorConfirmPassword.visibility = View.VISIBLE
            valid = false
        } else if (password.isNotEmpty() && password != confirmPassword) {
            tvErrorConfirmPassword.text = "Password dan Confirm Password tidak sama!"
            tvErrorConfirmPassword.visibility = View.VISIBLE
            valid = false
        }

        if (fullName.isEmpty()) {
            tvErrorFullName.text = "Full Name tidak boleh kosong!"
            tvErrorFullName.visibility = View.VISIBLE
            valid = false
        }

        if (valid) {
            Toast.makeText(this, "Registrasi berhasil! Silakan login.", Toast.LENGTH_SHORT).show()

            // Pindah ke halaman Login
            val intent = Intent(this, LoginActivity::class.java)
            intent.putExtra("USERNAME", username)
            intent.putExtra("PASSWORD", password)
            intent.putExtra("FULLNAME", fullName)
            startActivity(intent)
            finish()
        } else {
            layoutResult.visibility = View.GONE
            Toast.makeText(this, "Harap lengkapi form dengan benar!", Toast.LENGTH_SHORT).show()
        }
    }

    private fun resetForm() {
        etUsername.setText("")
        etPassword.setText("")
        etConfirmPassword.setText("")
        etFullName.setText("")
        sembunyikanSemuaError()
        layoutResult.visibility = View.GONE
        Toast.makeText(this, "Form telah direset.", Toast.LENGTH_SHORT).show()
    }

    private fun sembunyikanSemuaError() {
        tvErrorUsername.visibility        = View.GONE
        tvErrorPassword.visibility        = View.GONE
        tvErrorConfirmPassword.visibility = View.GONE
        tvErrorFullName.visibility        = View.GONE
    }
}