package com.pab.resepkita

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        // 1. Inisialisasi View (Pastikan ID sesuai dengan XML modern terbaru)
        val etEmail = findViewById<TextInputEditText>(R.id.et_email)
        val etPassword = findViewById<TextInputEditText>(R.id.et_password)
        val btnLogin = findViewById<MaterialButton>(R.id.btn_login)

        // PERBAIKAN: btn_daftar sekarang adalah TextView di XML modern
        val btnDaftar = findViewById<TextView>(R.id.btn_daftar)

        // 2. DATA DUMMY (AUTH)
        val dummyUsername = "aldi123"
        val dummyEmail = "aldi@gmail.com"
        val dummyPassword = "123456"

        btnLogin.setOnClickListener {
            val inputUser = etEmail.text.toString().trim()
            val inputPass = etPassword.text.toString().trim()

            // 🔐 VALIDASI KOSONG
            if (inputUser.isEmpty() || inputPass.isEmpty()) {
                Toast.makeText(this, "Email & Password wajib diisi", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // 🔐 AUTH LOGIN
            val isValidUser = (inputUser == dummyUsername || inputUser == dummyEmail)
            val isValidPass = (inputPass == dummyPassword)

            if (isValidUser && isValidPass) {
                // ✅ LOGIN BERHASIL
                val intent = Intent(this, MainActivity::class.java).apply {
                    putExtra("USERNAME", dummyUsername)
                    putExtra("EMAIL", dummyEmail)
                    // Menghapus tumpukan activity lama agar tidak bisa 'Back' ke Login
                    flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                }
                startActivity(intent)
                finish()
            } else {
                // ❌ LOGIN GAGAL
                Toast.makeText(this, "Email / Password salah", Toast.LENGTH_SHORT).show()
            }
        }

        // 3. DAFTAR → REGISTER
        btnDaftar.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }
}