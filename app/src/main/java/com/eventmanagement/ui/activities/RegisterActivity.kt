package com.eventmanagement.ui.activities

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.eventmanagement.databinding.ActivityRegisterBinding
import com.eventmanagement.utils.SharedPreferencesManager
import com.eventmanagement.viewmodels.AuthViewModel

class RegisterActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityRegisterBinding
    private val authViewModel: AuthViewModel by viewModels()
    private lateinit var sharedPrefManager: SharedPreferencesManager
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        sharedPrefManager = SharedPreferencesManager(this)
        setupObservers()
        setupClickListeners()
    }
    
    private fun setupObservers() {
        authViewModel.registerResponse.observe(this) { response ->
            if (response.success) {
                binding.successText.text = response.message
                binding.successText.visibility = View.VISIBLE
                
                // Clear fields and go back to login after 2 seconds
                android.os.Handler(android.os.Looper.getMainLooper()).postDelayed({
                    startActivity(Intent(this, LoginActivity::class.java))
                    finish()
                }, 2000)
            } else {
                binding.errorText.text = response.message
                binding.errorText.visibility = View.VISIBLE
            }
        }
        
        authViewModel.isLoading.observe(this) { isLoading ->
            binding.registerButton.isEnabled = !isLoading
            binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        }
        
        authViewModel.error.observe(this) { error ->
            binding.errorText.text = error
            binding.errorText.visibility = View.VISIBLE
        }
    }
    
    private fun setupClickListeners() {
        binding.registerButton.setOnClickListener {
            val name = binding.nameInput.text.toString()
            val email = binding.emailInput.text.toString()
            val password = binding.passwordInput.text.toString()
            val confirmPassword = binding.confirmPasswordInput.text.toString()
            
            when {
                name.isEmpty() || email.isEmpty() || password.isEmpty() -> {
                    binding.errorText.text = "Please fill all fields"
                    binding.errorText.visibility = View.VISIBLE
                }
                password != confirmPassword -> {
                    binding.errorText.text = "Passwords do not match"
                    binding.errorText.visibility = View.VISIBLE
                }
                else -> {
                    binding.errorText.visibility = View.GONE
                    authViewModel.register(name, email, password)
                }
            }
        }
        
        binding.loginLink.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }
}
