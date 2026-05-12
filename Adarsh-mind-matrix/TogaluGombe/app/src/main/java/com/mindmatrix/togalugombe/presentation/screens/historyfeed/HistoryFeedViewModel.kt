package com.mindmatrix.togalugombe.presentation.screens.historyfeed

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mindmatrix.togalugombe.domain.model.HistoryFeedItem
import com.mindmatrix.togalugombe.domain.usecase.GetHistoryFeedUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

/**
 * ViewModel backing the History Feed screen.
 *
 * Exposes the curated list of historical / cultural video clips that the user can scroll
 * through and play in-place. The list is fed from Room via [GetHistoryFeedUseCase] and
 * survives configuration changes thanks to [stateIn].
 */
@HiltViewModel
class HistoryFeedViewModel @Inject constructor(
    getHistoryFeedUseCase: GetHistoryFeedUseCase
) : ViewModel() {

    val feed: StateFlow<List<HistoryFeedItem>> = getHistoryFeedUseCase()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )
}
