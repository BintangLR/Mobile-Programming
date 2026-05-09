package com.example.pm

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.pm.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val savedUsername = intent.getStringExtra("username")
        val savedPassword = intent.getStringExtra("password")

        binding.btnLogin.setOnClickListener {

            val username = binding.etLoginUsername.text.toString()
            val password = binding.etLoginPassword.text.toString()

            if (username == savedUsername &&
                password == savedPassword
            ) {
                Toast.makeText(
                    this,
                    "Login berhasil",
                    Toast.LENGTH_SHORT
                ).show()

                val fullname = intent.getStringExtra("fullname")
                val intent = android.content.Intent(this, HomeActivity::class.java)

                intent.putExtra("fullname", fullname)
                startActivity(intent)

            }
            else {
                Toast.makeText(
                    this,
                    "Username atau Password salah",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
}