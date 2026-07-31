package com.ghopur.pjokstopwatchai.engine

import kotlinx.coroutines.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class StopwatchEngine {
    private var startTime = 0L
    private var elapsedTime = 0L
    private var timerJob: Job? = null
    
    private val _timeMs = MutableStateFlow(0L)
    val timeMs: StateFlow<Long> = _timeMs

    private val _isRunning = MutableStateFlow(false)
    val isRunning: StateFlow<Boolean> = _isRunning

    fun start() {
        if (_isRunning.value) return
        _isRunning.value = true
        startTime = System.currentTimeMillis() - elapsedTime
        timerJob = CoroutineScope(Dispatchers.Default).launch {
            while (isActive) {
                elapsedTime = System.currentTimeMillis() - startTime
                _timeMs.value = elapsedTime
                delay(10) // 10ms precision (0.01 sec)
            }
        }
    }

    fun pause() {
        _isRunning.value = false
        timerJob?.cancel()
        timerJob = null
    }

    fun reset() {
        pause()
        elapsedTime = 0L
        _timeMs.value = 0L
    }
}
