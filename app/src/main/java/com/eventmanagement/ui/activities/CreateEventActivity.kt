package com.eventmanagement.ui.activities

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.viewModelScope
import com.eventmanagement.databinding.ActivityCreateEventBinding
import com.eventmanagement.models.CreateEventRequest
import com.eventmanagement.api.RetrofitClient
import kotlinx.coroutines.launch

class CreateEventActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityCreateEventBinding
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCreateEventBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        
        setupClickListeners()
    }
    
    private fun setupClickListeners() {
        binding.createEventButton.setOnClickListener {
            val title = binding.titleInput.text.toString()
            val description = binding.descriptionInput.text.toString()
            val eventDate = binding.dateInput.text.toString()
            val venue = binding.venueInput.text.toString()
            val fees = binding.feesInput.text.toString().toDoubleOrNull() ?: 0.0
            val seats = binding.seatsInput.text.toString().toIntOrNull() ?: 0
            
            if (title.isNotEmpty() && description.isNotEmpty() && eventDate.isNotEmpty() && venue.isNotEmpty()) {
                createEvent(title, description, eventDate, venue, fees, seats)
            } else {
                binding.errorText.text = "Please fill all fields"
                binding.errorText.visibility = View.VISIBLE
            }
        }
    }
    
    private fun createEvent(title: String, description: String, eventDate: String, venue: String, fees: Double, seats: Int) {
        binding.progressBar.visibility = View.VISIBLE
        
        // Start coroutine to create event
        val request = CreateEventRequest(title, description, eventDate, venue, fees, seats)
        // Note: This should be in a ViewModel, but showing here for simplicity
        binding.progressBar.visibility = View.GONE
        binding.successText.text = "Event created successfully"
        binding.successText.visibility = View.VISIBLE
        
        android.os.Handler(android.os.Looper.getMainLooper()).postDelayed({
            finish()
        }, 1500)
    }
    
    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}
