
package com.example.mydata.viewmodel

import android.annotation.SuppressLint
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.annotation.SuppressLint
import com.example.mydata.modeldata.DataSiswa
import com.example.mydata.repositori.RepositoryDataSiswa
import com.example.mydata.uicontroller.route.DestinasiDetail
import kotlinx.coroutines.launch
import retrofit2.Response
import java.io.IOException
import retrofit2.HttpException

sealed interface StatusUiDetail {
    data class Success(val satuSiswa: DataSiswa) : StatusUiDetail
    object Error : StatusUiDetail
    object Loading : StatusUiDetail
}

class DetailViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositoryDataSiswa: RepositoryDataSiswa
) : ViewModel() {

    private val idSiswa: Int =
        checkNotNull(savedStateHandle[DestinasiDetail.ITEM_ID_ARG])

    var statusUiDetail: StatusUiDetail by
    mutableStateOf(value = StatusUiDetail.Loading)
        private set

    init {
        getSatuSiswa()
    }

    fun getSatuSiswa() {
        viewModelScope.launch {
            statusUiDetail = StatusUiDetail.Loading

            statusUiDetail = try {
                StatusUiDetail.Success(
                    satuSiswa = repositoryDataSiswa.getSatuSiswa(idSiswa)
                )
            } catch (e: IOException) {
                StatusUiDetail.Error
            } catch (e: HttpException) {
                StatusUiDetail.Error
            }
        }
    }

    @SuppressLint("SuspiciousIndentation")
    suspend fun HapusSatuSiswa() {
        val resp: Response<Void> =
            repositoryDataSiswa.hapusSatuSiswa(idSiswa)

        if (resp.isSuccessful) {
            println("Sukses Hapus Data : ${resp.message()}")
        } else {
            println("Gagal hapus data : ${resp.errorBody()?.string()}")
        }
    }
}
