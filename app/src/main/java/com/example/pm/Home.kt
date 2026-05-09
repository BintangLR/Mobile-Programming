package com.example.pm

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.pm.databinding.ActivityHomeBinding

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val fullname = intent.getStringExtra("fullname")

        binding.tvWelcome.text = "Welcome $fullname"
    }
}