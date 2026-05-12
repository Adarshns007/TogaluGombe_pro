package com.mindmatrix.togalugombe.presentation.screens.gallery

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mindmatrix.togalugombe.domain.model.Puppet
import com.mindmatrix.togalugombe.domain.usecase.GetPuppetByIdUseCase
import com.mindmatrix.togalugombe.domain.usecase.GetPuppetsUseCase
import com.mindmatrix.togalugombe.presentation.navigation.Screen
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PuppetGalleryViewModel @Inject constructor(
    getPuppets: GetPuppetsUseCase
) : ViewModel() {
    val puppets: StateFlow<List<Puppet>> = getPuppets()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())
}

@HiltViewModel
class PuppetDetailViewModel @Inject constructor(
    private val getPuppet: GetPuppetByIdUseCase,
    savedState: SavedStateHandle
) : ViewModel() {

    private val _puppet = MutableStateFlow<Puppet?>(null)
    val puppet: StateFlow<Puppet?> = _puppet.asStateFlow()

    init {
        // Read the puppetId nav arg and load the matching domain object.
        val id: Long = savedState[Screen.PuppetDetail.ARG] ?: -1L
        viewModelScope.launch { _puppet.value = getPuppet(id) }
    }
}
