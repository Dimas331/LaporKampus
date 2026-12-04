package com.dimas.laporkampus.ui.profile

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class ProfileViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState = _uiState.asStateFlow()

    fun mulaiEdit() = _uiState.update {
        it.copy(sedangEdit = true, drafNama = it.nama, drafBio = it.bio)
    }

    fun ubahDrafNama(teks: String) =
        _uiState.update { it.copy(drafNama = teks) }

    fun ubahDrafBio(teks: String) =
        _uiState.update { it.copy(drafBio = teks) }

    fun simpan() {
        val state = _uiState.value
        if (!state.bisaSimpan) return
        _uiState.update {
            it.copy(
                nama = state.drafNama.trim(),
                bio = state.drafBio.trim(),
                sedangEdit = false,
            )
        }
    }

    fun batal() = _uiState.update { it.copy(sedangEdit = false) }

    fun toggleModeGelap() = _uiState.update { it.copy(modeGelap = !it.modeGelap) }
}
