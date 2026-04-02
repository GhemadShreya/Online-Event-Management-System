package com.eventmanagement.ui.activities

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.eventmanagement.databinding.ActivityLoginBinding
import com.eventmanagement.utils.SharedPreferencesManager
import com.eventmanagement.viewmodels.AuthViewModel

class LoginActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityLoginBinding
    private val authViewModel: AuthViewModel by viewModels()
    private lateinit var sharedPrefManager: SharedPreferencesManager
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        sharedPrefManager = SharedPreferencesManager(this)
        setupObservers()
        setupClickListeners()
    }
    
    private fun setupObservers() {
        authViewModel.loginResponse.observe(this) { response ->
            if (response.success && response.user != null) {
                sharedPrefManager.saveUser(
                    response.user.id,
                    response.user.email,
                    response.user.name,
                    response.user.role
                )
                startActivity(Intent(this, MainActivity::class.java))
                finish()
            } else {
                binding.errorText.text = response.message
                binding.errorText.visibility = View.VISIBLE
            }
        }
        
        authViewModel.isLoading.observe(this) { isLoading ->
            binding.loginButton.isEnabled = !isLoading
            binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        }
        
        authViewModel.error.observe(this) { error ->
            binding.errorText.text = error
            binding.errorText.visibility = View.VISIBLE
        }
    }
    
    private fun setupClickListeners() {
        binding.loginButton.setOnClickListener {
            val email = binding.emailInput.text.toString()
            val password = binding.passwordInput.text.toString()
            
            if (email.isNotEmpty() && password.isNotEmpty()) {
                binding.errorText.visibility = View.GONE
                authViewModel.login(email, password)
            } else {
                binding.errorText.text = "Please enter email and password"
                binding.errorText.visibility = View.VISIBLE
            }
        }
        
        binding.registerLink.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }
}
