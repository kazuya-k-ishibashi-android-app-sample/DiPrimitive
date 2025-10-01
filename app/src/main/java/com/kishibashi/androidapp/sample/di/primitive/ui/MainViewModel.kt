package com.kishibashi.androidapp.sample.di.primitive.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kishibashi.androidapp.sample.di.primitive.ServiceLocator
import com.kishibashi.androidapp.sample.di.primitive.domain.usecase.StartLocationUpdatesUseCase
import com.kishibashi.androidapp.sample.di.primitive.domain.usecase.StopLocationUpdatesUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.format.DateTimeFormatter

class MainViewModel : ViewModel() {

    private val startLocationUpdatesUseCase: StartLocationUpdatesUseCase =
        ServiceLocator.resolve(StartLocationUpdatesUseCase::class.java)
    private val stopLocationUpdatesUseCase: StopLocationUpdatesUseCase =
        ServiceLocator.resolve(StopLocationUpdatesUseCase::class.java)

    private val dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")

    private val _uiState = MutableStateFlow(MainUiState())
    val uiState: StateFlow<MainUiState> = _uiState.asStateFlow()

    fun startLocationUpdates() {
        viewModelScope.launch {
            startLocationUpdatesUseCase().collect { location ->
                _uiState.update {
                    it.copy(
                        location = "${location.latitude} / ${location.longitude}",
                        time = location.timestamp.format(dateTimeFormatter)
                    )
                }
            }
        }
    }

    fun stopLocationUpdates() {
        stopLocationUpdatesUseCase()
    }
}
