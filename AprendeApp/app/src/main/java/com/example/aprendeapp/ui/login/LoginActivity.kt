package com.example.aprendeapp.ui.login

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.aprendeapp.databinding.ActivityLoginBinding
import com.example.aprendeapp.util.Validation

class LoginActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnLogin.setOnClickListener {
            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString()

            if (!Validation.isEmailValid(email)) {
                binding.etEmail.error = getString(com.example.aprendeapp.R.string.email)
                return@setOnClickListener
            }
            if (!Validation.isPasswordValid(password)) {
                binding.etPassword.error = getString(com.example.aprendeapp.R.string.password_requirements)
                return@setOnClickListener
            }

            startActivity(Intent(this, com.example.aprendeapp.ui.main.MainActivity::class.java))
            finish()
        }

        binding.tvRegister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }
}
