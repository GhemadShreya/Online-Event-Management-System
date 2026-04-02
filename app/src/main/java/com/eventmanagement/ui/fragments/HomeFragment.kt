package com.eventmanagement.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.eventmanagement.databinding.FragmentHomeBinding
import com.eventmanagement.viewmodels.EventViewModel

class HomeFragment : Fragment() {
    
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private val eventViewModel: EventViewModel by viewModels()
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        (requireActivity() as AppCompatActivity).supportActionBar?.title = "Home"
        eventViewModel.getEvents()
        setupObservers()
    }
    
    private fun setupObservers() {
        eventViewModel.events.observe(viewLifecycleOwner) { events ->
            binding.eventsCount.text = "Total Events: ${events.size}"
            binding.upcomingEvents.text = "Featured Events: ${minOf(events.size, 6)}"
        }
        
        eventViewModel.isLoading.observe(viewLifecycleOwner) { isLoading ->
            binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        }
    }
    
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
