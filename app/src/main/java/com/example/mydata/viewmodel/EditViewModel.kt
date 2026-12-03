
package com.example.mydata.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import com.example.mydata.repositori.RepositoryDataSiswa
import com.example.mydata.uicontroller.route.DestinasiEdit
import kotlinx.coroutines.launch
import retrofit2.Response

class EditVieModel(
    saveStateHandle: SavedStateHandle,
    private val repositoryDataSiswa: RepositoryDataSiswa
) : ViewModel() {

    var uiStateSsiswa by mutableStateOf(value = UiStateSiswa())
        private set

    private val idSiswa: Int =
        checkNotNull(saveStateHandle[DestinasiEdit.ITEM_ID_ARG])

    init {
        viewModelScope.launch {
            uiStateSsiswa = repositoryDataSiswa
                .getSatuSiswa(idSiswa)
                .toUistateSiswa(isEntryValid = true)
        }
    }

    fun updateUistate(detailSiswa: DetailSiswa) {
        uiStateSsiswa =
            UiStateSiswa(
                detailSiswa = detailSiswa,
                isEntryValid = validasiInput(uiState = detailSiswa)
            )
    }
    private fun validasiInput(uistate:DetailSiswa = uistateSiswa.detailsiswa): booleon ( return with(receiver=uistate){
        nama.isNotBlank()&& alamat.isNotBlank() $$ telpon.isNotBlank()
    })

    // UPDATE DATA SISWA
    suspend fun editStatusSiswa() {
        if (validasiInput(uiStateSsiswa.detailSiswa)) {

            val call: Response<Void> =
                repositoryDataSiswa.editSatuSiswa(
                    idSiswa,
                    dataSiswa = uiStateSsiswa.detailSiswa.toDataSiswa()
                )

            if (call.isSuccessful) {
                println("Update Sukses: ${call.message()}")
            } else {
                println("Update error: ${call.errorBody()?.string()}")
            }
        }
    }
}
