package com.pab.resepkita

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.pab.resepkita.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1. Tangkap data dari LoginActivity
        val username = intent.getStringExtra("USERNAME") ?: "User"
        val email = intent.getStringExtra("EMAIL") ?: "user@mail.com"

        // 2. Fragment pertama (Home) juga biasanya butuh username
        val homeFragment = HomeFragment().apply {
            arguments = Bundle().apply { putString("USERNAME", username) }
        }
        replaceFragment(homeFragment)

        binding.bottomNavigationView.setOnItemSelectedListener {
            when (it.itemId) {
                R.id.home -> {
                    val fragment = HomeFragment().apply {
                        arguments = Bundle().apply { putString("USERNAME", username) }
                    }
                    replaceFragment(fragment)
                }
                R.id.favorite -> replaceFragment(FavoriteFragment())
                R.id.profile -> {
                    // 3. Kirim data ke ProfileFragment saat diklik
                    val profileFragment = ProfileFragment().apply {
                        arguments = Bundle().apply {
                            putString("USER_NAME", username)
                            putString("USER_EMAIL", email)
                        }
                    }
                    replaceFragment(profileFragment)
                }
            }
            true
        }
    }

    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.frame_layout, fragment)
            .addToBackStack(null) // Tambahkan ini agar alur navigasi lebih natural
            .commit()
    }


}