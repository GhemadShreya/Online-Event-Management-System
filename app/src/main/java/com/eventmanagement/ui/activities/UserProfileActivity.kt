package com.eventmanagement.ui.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.eventmanagement.databinding.ActivityUserProfileBinding
import com.eventmanagement.utils.SharedPreferencesManager

class UserProfileActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityUserProfileBinding
    private lateinit var sharedPrefManager: SharedPreferencesManager
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityUserProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        sharedPrefManager = SharedPreferencesManager(this)
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        
        displayUserProfile()
    }
    
    private fun displayUserProfile() {
        binding.apply {
            userName.text = sharedPrefManager.getUserName()
            userEmail.text = sharedPrefManager.getUserEmail()
            userRole.text = "Role: ${sharedPrefManager.getUserRole()}"
        }
    }
    
    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}
