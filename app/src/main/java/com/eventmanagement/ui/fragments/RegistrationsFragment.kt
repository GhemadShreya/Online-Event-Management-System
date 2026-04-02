package com.eventmanagement.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.eventmanagement.databinding.FragmentRegistrationsBinding

class RegistrationsFragment : Fragment() {
    
    private var _binding: FragmentRegistrationsBinding? = null
    private val binding get() = _binding!!
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentRegistrationsBinding.inflate(inflater, container, false)
        return binding.root
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        (requireActivity() as AppCompatActivity).supportActionBar?.title = "My Registrations"
        binding.registrationsText.text = "Your event registrations will appear here"
    }
    
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
