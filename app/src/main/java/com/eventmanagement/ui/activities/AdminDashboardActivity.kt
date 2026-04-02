package com.eventmanagement.ui.activities

import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.eventmanagement.databinding.ActivityAdminDashboardBinding
import com.eventmanagement.viewmodels.AdminViewModel

class AdminDashboardActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityAdminDashboardBinding
    private val adminViewModel: AdminViewModel by viewModels()
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAdminDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        
        adminViewModel.getDashboardStats()
        setupObservers()
        setupClickListeners()
    }
    
    private fun setupObservers() {
        adminViewModel.dashboardStats.observe(this) { stats ->
            binding.apply {
                eventsCount.text = stats.eventsCount.toString()
                usersCount.text = stats.usersCount.toString()
                registrationsCount.text = stats.registrationsCount.toString()
                totalRevenue.text = "₹${stats.totalRevenue}"
            }
        }
        
        adminViewModel.isLoading.observe(this) { isLoading ->
            binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        }
        
        adminViewModel.error.observe(this) { error ->
            binding.errorText.text = error
            binding.errorText.visibility = View.VISIBLE
        }
    }
    
    private fun setupClickListeners() {
        binding.createEventButton.setOnClickListener {
            startActivity(android.content.Intent(this, CreateEventActivity::class.java))
        }
    }
    
    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}
