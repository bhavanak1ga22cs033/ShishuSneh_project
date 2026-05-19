package com.shishusneh.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shishusneh.app.data.repository.ShishuSnehRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn

@HiltViewModel
class ProfileViewModel @Inject constructor(
    repository: ShishuSnehRepository
) : ViewModel() {
    val profile = repository.profile
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)
}
