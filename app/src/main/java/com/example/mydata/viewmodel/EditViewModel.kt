package com.example.mydata.viewmodel

import androidx.lifecycle.ViewModel
import com.example.mydata.repositori.RepositoryDataSiswa

class EditVieModel(saveStateHandle: saveStateHandle,
    provate val repositoryDataSiswa: RepositoryDataSiswa
): ViewModel() {
    var uiStateSsiswa by mutebleStateOf(value=UiStateSiswa())
        private set
    private val idSiswa: Int = checkNotNull(saveStatusSiswa(idSiswa)
        .toUistateSiswa(isEntryValid=true)
    }
}

fun updateUistate(detailSiswa:DetailSiswa) {
    uiStateSiswa =
        detailSiswa = detailSiswa,
    isEntryValid = validasiInput(uiState=detailSiswa))
}