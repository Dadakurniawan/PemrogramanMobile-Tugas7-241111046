package com.utama.aplikasiloginsederhana

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
class MainActivity : AppCompatActivity() {
    private lateinit var sessiionManager: SessiionManager
    private lateinit var etUsername: EditText
    private lateinit var etPassword: EditText
    private lateinit var btnLogin: Button

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        sessiionManager = SessiionManager(this)

        if (sessiionManager.isLoggedIn()){
            startActivity(Intent(this, HomeActivity::class.java))
            finish()
        }

        // Inisialisasi komponen
        etUsername = findViewById(R.id.etUsername)
        etPassword = findViewById(R.id.etPassword)
        btnLogin = findViewById(R.id.btnLogin)

        // Aksi saat tombol login diklik
        btnLogin.setOnClickListener {
            val username = etUsername.text.toString().trim()
            val password = etPassword.text.toString().trim()

            // Validasi sederhana
            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Username dan Password tidak boleh kosong!",
                    Toast.LENGTH_SHORT).show()

            } else {
                sessiionManager.saveLoginSession(
                    username = username
                )
                Toast.makeText(this, "Anda berhasil login!",
                    Toast.LENGTH_SHORT).show()
                val intent = Intent(this, HomeActivity::class.java)
                //intent.putExtra("username", username)
                startActivity(intent)
                finish()
            }
        }
    }
}