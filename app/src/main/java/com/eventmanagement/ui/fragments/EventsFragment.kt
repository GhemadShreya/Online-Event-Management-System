package com.eventmanagement.ui.fragments

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.eventmanagement.databinding.FragmentEventsBinding
import com.eventmanagement.ui.adapters.EventsAdapter
import com.eventmanagement.ui.activities.EventDetailActivity
import com.eventmanagement.viewmodels.EventViewModel

class EventsFragment : Fragment() {
    
    private var _binding: FragmentEventsBinding? = null
    private val binding get() = _binding!!
    private val eventViewModel: EventViewModel by viewModels()
    private lateinit var eventsAdapter: EventsAdapter
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentEventsBinding.inflate(inflater, container, false)
        return binding.root
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        (requireActivity() as AppCompatActivity).supportActionBar?.title = "Events"
        setupRecyclerView()
        eventViewModel.getEvents()
        setupObservers()
    }
    
    private fun setupRecyclerView() {
        eventsAdapter = EventsAdapter { eventId ->
            val intent = Intent(requireContext(), EventDetailActivity::class.java)
            intent.putExtra("event_id", eventId)
            startActivity(intent)
        }
        
        binding.eventsRecyclerView.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = eventsAdapter
        }
    }
    
    private fun setupObservers() {
        eventViewModel.events.observe(viewLifecycleOwner) { events ->
            eventsAdapter.submitList(events)
        }
        
        eventViewModel.isLoading.observe(viewLifecycleOwner) { isLoading ->
            binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        }
        
        eventViewModel.error.observe(viewLifecycleOwner) { error ->
            binding.errorText.text = error
            binding.errorText.visibility = View.VISIBLE
        }
    }
    
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
