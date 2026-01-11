package com.pab.resepkita

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class RegisterActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        // 1. Inisialisasi View
        // btn_register tetap MaterialButton (tombol utama)
        val btnRegister = findViewById<MaterialButton>(R.id.btn_register)

        // PERBAIKAN: btn_login sekarang adalah TextView di XML modern (teks "Login" di bawah)
        val btnLogin = findViewById<TextView>(R.id.btn_login)

        // 2. Aksi klik REGISTER
        btnRegister.setOnClickListener {
            // Logika: Setelah daftar, biasanya user diarahkan ke Login
            val intent = Intent(this, LoginActivity::class.java)
            // Menghapus tumpukan activity agar tidak bisa kembali ke halaman register
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }

        // 3. Aksi klik LOGIN (Jika user sudah punya akun)
        btnLogin.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            // Tidak perlu finish() jika ingin user bisa menekan tombol back kembali ke Register
        }
    }
}