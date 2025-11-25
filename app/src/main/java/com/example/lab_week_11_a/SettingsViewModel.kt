package com.example.lab_week_11_a

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class SettingsViewModel (private val settingsStore: SettingsStore):
ViewModel() {

    // The text Live data is used to notify the view model when the text changes [cite: 241]
    private val _textLiveData = MutableLiveData<String>()
    val textLiveData: LiveData<String> = _textLiveData

    init {
        // Launch a coroutine to get the text from the data store asynchronously [cite: 244, 245]
        viewModelScope.launch {
            settingsStore.text.collect {
                _textLiveData.value = it
            }
        }
    }

    // Save the text to the data store [cite: 254]
    fun saveText(text: String) {
        // Launch a coroutine to save the text to the data store asynchronously [cite: 256, 257]
        viewModelScope.launch {
            settingsStore.saveText(text)
        }
    }
}