package com.eventmanagement.ui.fragments

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.eventmanagement.databinding.FragmentProfileBinding
import com.eventmanagement.ui.activities.UserProfileActivity
import com.eventmanagement.utils.SharedPreferencesManager

class ProfileFragment : Fragment() {
    
    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!
    private lateinit var sharedPrefManager: SharedPreferencesManager
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        (requireActivity() as AppCompatActivity).supportActionBar?.title = "Profile"
        sharedPrefManager = SharedPreferencesManager(requireContext())
        
        displayUserInfo()
        setupClickListeners()
    }
    
    private fun displayUserInfo() {
        binding.apply {
            userName.text = sharedPrefManager.getUserName()
            userEmail.text = sharedPrefManager.getUserEmail()
            userRole.text = "Role: ${sharedPrefManager.getUserRole()}"
        }
    }
    
    private fun setupClickListeners() {
        binding.editProfileButton.setOnClickListener {
            startActivity(Intent(requireContext(), UserProfileActivity::class.java))
        }
    }
    
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
