package com.mindmatrix.togalugombe.presentation.screens.liveassist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mindmatrix.togalugombe.domain.model.Play
import com.mindmatrix.togalugombe.domain.model.Scene
import com.mindmatrix.togalugombe.domain.usecase.GetPlaysUseCase
import com.mindmatrix.togalugombe.domain.usecase.GetSceneByIdUseCase
import com.mindmatrix.togalugombe.domain.usecase.GetScenesForPlayUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

/**
 * Live Assist exposes:
 *   • the list of plays so the user can choose one
 *   • the scenes for the currently-selected play
 *   • the current scene index (controlled by HorizontalPager swipes)
 *   • a "music playing" boolean for the ExoPlayer toggle
 */
@OptIn(ExperimentalCoroutinesApi::class)
@HiltViewModel
class LiveAssistViewModel @Inject constructor(
    getPlays: GetPlaysUseCase,
    private val getScenes: GetScenesForPlayUseCase,
    private val getSceneById: GetSceneByIdUseCase
) : ViewModel() {

    val plays: StateFlow<List<Play>> = getPlays()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    private val _selectedPlay = MutableStateFlow<Play?>(null)
    val selectedPlay: StateFlow<Play?> = _selectedPlay.asStateFlow()

    val scenes: StateFlow<List<Scene>> = _selectedPlay
        .flatMapLatest { play -> if (play == null) flowOf(emptyList()) else getScenes(play.id) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    private val _currentIndex = MutableStateFlow(0)
    val currentIndex: StateFlow<Int> = _currentIndex.asStateFlow()

    private val _isMusicPlaying = MutableStateFlow(false)
    val isMusicPlaying: StateFlow<Boolean> = _isMusicPlaying.asStateFlow()

    fun selectPlay(play: Play) {
        _selectedPlay.value = play
        _currentIndex.value = 0
        _isMusicPlaying.value = false
    }

    fun setIndex(i: Int) { _currentIndex.value = i }

    fun toggleMusic() { _isMusicPlaying.value = !_isMusicPlaying.value }

    fun getScene(id: Int) = getSceneById(id.toLong())

    fun deselectPlay() {
        _selectedPlay.value = null
        _isMusicPlaying.value = false
    }
}
