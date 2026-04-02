package com.eventmanagement.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.eventmanagement.api.RetrofitClient
import com.eventmanagement.models.Event
import com.eventmanagement.models.EventResponse
import kotlinx.coroutines.launch

class EventViewModel : ViewModel() {
    
    private val _events = MutableLiveData<List<Event>>()
    val events: LiveData<List<Event>> = _events
    
    private val _eventDetail = MutableLiveData<Event>()
    val eventDetail: LiveData<Event> = _eventDetail
    
    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading
    
    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error
    
    fun getEvents() {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                val response = RetrofitClient.apiService.getEvents()
                if (response.success) {
                    _events.value = response.data
                } else {
                    _error.value = "Failed to load events"
                }
            } catch (e: Exception) {
                _error.value = e.message ?: "Error loading events"
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    fun getEventDetail(eventId: Int) {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                val response = RetrofitClient.apiService.getEventDetail(eventId)
                if (response.success && response.event != null) {
                    _eventDetail.value = response.event
                } else {
                    _error.value = "Failed to load event details"
                }
            } catch (e: Exception) {
                _error.value = e.message ?: "Error loading event"
            } finally {
                _isLoading.value = false
            }
        }
    }
}
