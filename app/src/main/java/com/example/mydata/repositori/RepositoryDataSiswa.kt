
package com.example.mydata.repositori

import com.example.mydata.apiservice.ServiceApiSiswa
import com.example.mydata.modeldata.DataSiswa
import retrofit2.Response

interface RepositoryDataSiswa {

    // READ: Menampilkan semua data siswa
    suspend fun getDataSiswa(): List<DataSiswa>

    // CREATE: Menambahkan data siswa
    suspend fun postDataSiswa(dataSiswa: DataSiswa): Response<Void>

    // READ: Menampilkan satu data siswa
    suspend fun getSatuSiswa(id: Int): DataSiswa

    // UPDATE: Mengubah data siswa
    suspend fun editSatuSiswa(
        id: Int,
        dataSiswa: DataSiswa
    ): Response<Void>

    // DELETE: Menghapus data siswa
    suspend fun hapusSatuSiswa(id: Int): Response<Void>
}

class JaringanRepositoryDataSiswa(
    private val serviceApiSiswa: ServiceApiSiswa
) : RepositoryDataSiswa {

    // READ
    override suspend fun getDataSiswa(): List<DataSiswa> =
        serviceApiSiswa.getSiswa()

    // CREATE
    override suspend fun postDataSiswa(
        dataSiswa: DataSiswa
    ): Response<Void> =
        serviceApiSiswa.postSiswa(dataSiswa)

    // READ DETAIL
    override suspend fun getSatuSiswa(
        id: Int
    ): DataSiswa =
        serviceApiSiswa.getStatusSiswa(id)

    // UPDATE
    override suspend fun editSatuSiswa(
        id: Int,
        dataSiswa: DataSiswa
    ): Response<Void> =
        serviceApiSiswa.editSatuSiswa(id, dataSiswa)

    // DELETE
    override suspend fun hapusSatuSiswa(
        id: Int
    ): Response<Void> =
        serviceApiSiswa.hapusSatuSiswa(id)
}
