package com.kishibashi.androidapp.sample.di.primitive.ui

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.kishibashi.androidapp.sample.di.primitive.databinding.ActivityMainBinding
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private val mainViewModel: MainViewModel by viewModels()

    private val binding: ActivityMainBinding by lazy {
        ActivityMainBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(binding.root)
        enableEdgeToEdge()
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        lifecycleScope.launch {
            mainViewModel.uiState.collect { uiState ->
                binding.locationView.text = uiState.location
                binding.timeView.text = uiState.time
            }
        }
    }

    override fun onResume() {
        super.onResume()

        mainViewModel.startLocationUpdates()
    }

    override fun onPause() {
        super.onPause()

        mainViewModel.stopLocationUpdates()
    }

    override fun onDestroy() {
        super.onDestroy()
    }
}
