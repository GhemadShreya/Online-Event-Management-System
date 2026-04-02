package com.eventmanagement.ui.activities

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.eventmanagement.R
import com.eventmanagement.databinding.ActivityMainBinding
import com.eventmanagement.ui.fragments.HomeFragment
import com.eventmanagement.ui.fragments.EventsFragment
import com.eventmanagement.ui.fragments.RegistrationsFragment
import com.eventmanagement.ui.fragments.ProfileFragment
import com.eventmanagement.utils.SharedPreferencesManager

class MainActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityMainBinding
    private lateinit var sharedPrefManager: SharedPreferencesManager
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        sharedPrefManager = SharedPreferencesManager(this)
        setSupportActionBar(binding.toolbar)
        setupBottomNavigation()
        
        if (savedInstanceState == null) {
            loadFragment(HomeFragment())
            binding.bottomNavigation.selectedItemId = R.id.nav_home
        }
    }
    
    private fun setupBottomNavigation() {
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    loadFragment(HomeFragment())
                    true
                }
                R.id.nav_events -> {
                    loadFragment(EventsFragment())
                    true
                }
                R.id.nav_registrations -> {
                    loadFragment(RegistrationsFragment())
                    true
                }
                R.id.nav_profile -> {
                    loadFragment(ProfileFragment())
                    true
                }
                else -> false
            }
        }
    }
    
    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
    
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }
    
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_admin -> {
                if (sharedPrefManager.getUserRole() == "Admin") {
                    startActivity(Intent(this, AdminDashboardActivity::class.java))
                }
                true
            }
            R.id.action_logout -> {
                sharedPrefManager.logout()
                startActivity(Intent(this, LoginActivity::class.java))
                finish()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}
