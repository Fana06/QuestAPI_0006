package com.example.mydatasiswa.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mydatasiswa.modeldata.DetailSiswa
import com.example.mydatasiswa.modeldata.UiStateSiswa
import com.example.mydatasiswa.modeldata.toDataSiswa
import com.example.mydatasiswa.modeldata.toUiStateSiswa
import com.example.mydatasiswa.repositori.RepositoryDataSiswa
import com.example.mydatasiswa.route.DestinasiEdit
import kotlinx.coroutines.launch

class EditViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositoryDataSiswa: RepositoryDataSiswa
) : ViewModel() {

    var uiStateSiswa by mutableStateOf(UiStateSiswa())
        private set

    val siswaId: Int = checkNotNull(savedStateHandle[DestinasiEdit.itemIdArg])

    init {
        viewModelScope.launch {
            try {
                val siswa = repositoryDataSiswa.getSiswaById(siswaId)
                uiStateSiswa = siswa.toUiStateSiswa(isEntryValid = true)
            } catch (e: Exception) {
                // handle error
            }
        }
    }

    private fun validasiInput(
        uiState: DetailSiswa = uiStateSiswa.detailSiswa
    ): Boolean {
        return with(uiState) {
            nama.isNotBlank() &&
                    alamat.isNotBlank() &&
                    telpon.isNotBlank()
        }
    }

    fun updateUiState(detailSiswa: DetailSiswa) {
        uiStateSiswa = UiStateSiswa(
            detailSiswa = detailSiswa,
            isEntryValid = validasiInput(detailSiswa)
        )
    }

    suspend fun updateSiswa(): Boolean {
        if (validasiInput()) {
            return try {
                val response = repositoryDataSiswa.updateDataSiswa(
                    siswaId,
                    uiStateSiswa.detailSiswa.toDataSiswa()
                )
                response.isSuccessful
            } catch (e: Exception) {
                false
            }
        }
        return false
    }
}
