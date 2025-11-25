package com.example.lab_week_11_a

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Get the SettingsStore instance from the Application class
        val settingsStore = (application as SettingsApplication).settingsStore

        // 2. Create the SettingsViewModel instance
        // We use a custom factory because SettingsViewModel requires settingsStore as a constructor parameter
        val settingsViewModel = ViewModelProvider(this, object :
            ViewModelProvider.Factory {
            // Override the create method to instantiate SettingsViewModel
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                // Ensure the returned ViewModel is of the correct type
                @Suppress("UNCHECKED_CAST")
                return SettingsViewModel(settingsStore) as T
            }
        })[SettingsViewModel::class.java]

        // Get references to UI elements
        val textView = findViewById<TextView>(R.id.activity_main_text_view)
        val editText = findViewById<EditText>(R.id.activity_main_edit_text)
        val button = findViewById<Button>(R.id.activity_main_button)

        // 3. Observe the text LiveData from the ViewModel
        // The LiveData will be updated automatically when the value in DataStore changes (via Flow in ViewModel)
        settingsViewModel.textLiveData.observe(this) { storedText ->
            // Update the TextView when the LiveData changes
            textView.text = storedText
        }

        // 4. Set the click listener for the button
        button.setOnClickListener {
            // Call saveText in ViewModel to store the data in DataStore asynchronously
            settingsViewModel.saveText(editText.text.toString())
            // (Optional: clear the EditText after saving)
            // editText.setText("")
        }
    }
}