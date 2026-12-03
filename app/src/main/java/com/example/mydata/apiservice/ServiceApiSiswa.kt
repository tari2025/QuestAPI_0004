
package com.example.mydata.apiservice

import com.example.mydata.modeldata.DataSiswa
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Query

interface ServiceApiSiswa {

    // READ: Menampilkan semua data siswa
    @GET("bacaTeman.php")
    suspend fun getSiswa(): List<DataSiswa>

    // CREATE: Menambahkan data siswa
    @POST("insertTM.php")
    suspend fun postSiswa(
        @Body dataSiswa: DataSiswa
    ): Response<Void>

    // READ: Menampilkan data siswa berdasarkan ID
    @GET("bacaTeman.php")
    suspend fun getStatusSiswa(
        @Query("id") id: Int
    ): DataSiswa

    // UPDATE: Mengubah data siswa
    @PUT("editTM.php")
    suspend fun editSatuSiswa(
        @Query("id") id: Int,
        @Body dataSiswa: DataSiswa
    ): Response<DataSiswa>

    // DELETE: Menghapus data siswa
    @DELETE("deleteTM.php")
    suspend fun hapusSatuSiswa(
        @Query("id") id: Int
    ): Response<Void>
}
