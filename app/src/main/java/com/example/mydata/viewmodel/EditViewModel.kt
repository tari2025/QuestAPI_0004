
package com.example.mydata.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mydata.repositori.RepositoryDataSiswa
import com.example.mydata.uicontroller.route.DestinasiEdit
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

class EditViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositoryDataSiswa: RepositoryDataSiswa
) : ViewModel() {

    var uiStateSiswa by mutableStateOf(UIStateSiswa())
        private set

    var errorMessage by mutableStateOf("")
        private set

    private val idSiswa: Int =
        checkNotNull(savedStateHandle[DestinasiEdit.ITEM_ID_ARG])

    init {
        viewModelScope.launch {
            try {
                uiStateSiswa = repositoryDataSiswa
                    .getSatuSiswa(idSiswa)
                    .toUiStateSiswa(isEntryValid = true)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                errorMessage = "Gagal mengambil data: ${e.message}"
            }
        }
    }

    fun updateUiState(detailSiswa: DetailSiswa) {
        uiStateSiswa = UIStateSiswa(
            detailSiswa = detailSiswa,
            isEntryValid = validasiInput(detailSiswa)
        )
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

    // UPDATE DATA SISWA
    suspend fun editStatusSiswa(): Boolean {

        errorMessage = ""

        if (!validasiInput()) {
            errorMessage = "Semua data wajib diisi"
            return false
        }

        return try {

            val dataSiswa = uiStateSiswa.detailSiswa
                .toDataSiswa()
                .copy(id = idSiswa)

            val response = repositoryDataSiswa.editSatuSiswa(
                idSiswa,
                dataSiswa = dataSiswa
            )

            if (response.isSuccessful) {
                println("Update berhasil")
                true
            } else {
                errorMessage =
                    "Update gagal: HTTP ${response.code()} " +
                            "${response.errorBody()?.string().orEmpty()}"

                println(errorMessage)
                false
            }

        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            errorMessage = "Update gagal: ${e.message}"
            println(errorMessage)
            false
        }
    }
}
