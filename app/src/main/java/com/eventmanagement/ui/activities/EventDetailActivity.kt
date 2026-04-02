package com.eventmanagement.ui.activities

import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.eventmanagement.databinding.ActivityEventDetailBinding
import com.eventmanagement.models.Event
import com.eventmanagement.viewmodels.EventViewModel

class EventDetailActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityEventDetailBinding
    private val eventViewModel: EventViewModel by viewModels()
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEventDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        val eventId = intent.getIntExtra("event_id", -1)
        if (eventId != -1) {
            eventViewModel.getEventDetail(eventId)
        }
        
        setupObservers()
        setupClickListeners()
    }
    
    private fun setupObservers() {
        eventViewModel.eventDetail.observe(this) { event ->
            displayEventDetails(event)
        }
        
        eventViewModel.isLoading.observe(this) { isLoading ->
            binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        }
        
        eventViewModel.error.observe(this) { error ->
            binding.errorText.text = error
            binding.errorText.visibility = View.VISIBLE
        }
    }
    
    private fun displayEventDetails(event: Event) {
        binding.apply {
            eventTitle.text = event.title
            eventDate.text = "Date: ${event.eventDate}"
            eventVenue.text = "Venue: ${event.venue}"
            eventFees.text = "Fees: ₹${event.fees}"
            eventDescription.text = event.description
            availableSeats.text = "Available Seats: ${event.availableSeats}/${event.totalSeats}"
        }
    }
    
    private fun setupClickListeners() {
        binding.registerButton.setOnClickListener {
            // Implement registration logic
        }
        
        binding.backButton.setOnClickListener {
            onBackPressed()
        }
    }
}
