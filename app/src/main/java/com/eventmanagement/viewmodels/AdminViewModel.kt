package com.eventmanagement.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.eventmanagement.api.RetrofitClient
import com.eventmanagement.models.DashboardStats
import kotlinx.coroutines.launch

class AdminViewModel : ViewModel() {
    
    private val _dashboardStats = MutableLiveData<DashboardStats>()
    val dashboardStats: LiveData<DashboardStats> = _dashboardStats
    
    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading
    
    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error
    
    fun getDashboardStats() {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                val response = RetrofitClient.apiService.getDashboardStats()
                if (response.success && response.stats != null) {
                    _dashboardStats.value = response.stats
                } else {
                    _error.value = "Failed to load stats"
                }
            } catch (e: Exception) {
                _error.value = e.message ?: "Error loading stats"
            } finally {
                _isLoading.value = false
            }
        }
    }
}
