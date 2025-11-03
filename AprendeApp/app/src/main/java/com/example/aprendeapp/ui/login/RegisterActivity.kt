package com.example.aprendeapp.ui.login

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.aprendeapp.databinding.ActivityRegisterBinding
import com.example.aprendeapp.util.Validation

class RegisterActivity : AppCompatActivity() {
    private lateinit var binding: ActivityRegisterBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnRegister.setOnClickListener {
            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString()
            val confirm = binding.etConfirmPassword.text.toString()

            if (!Validation.isEmailValid(email)) { binding.etEmail.error = getString(com.example.aprendeapp.R.string.email); return@setOnClickListener }
            if (!Validation.isPasswordValid(password)) { binding.etPassword.error = getString(com.example.aprendeapp.R.string.password_requirements); return@setOnClickListener }
            if (password != confirm) { binding.etConfirmPassword.error = getString(com.example.aprendeapp.R.string.confirm_password); return@setOnClickListener }

            
            finish()
        }
    }
}
