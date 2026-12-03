
package com.example.mydata.apiservice

import com.example.mydata.modeldata.DataSiswa
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

interface ServiceApiSiswa {


    // CREATE: Menambahkan data siswa
    @POST(value"insertTM.php")
    suspend fun postSiswa(
        @Body dataSiswa: DataSiswa):retrofit2.Response<Void>
    // READ: Menampilkan semua data siswa
    @GET(value"bacaTeman.php/{id}")
    suspend fun getStatusSiswa(@Query(value="id") id int): DataSiswa




    // UPDATE: Mengubah data siswa
    @PUT(value = "editTM.php/{id}")
    suspend fun editSatuSiswa(
        @Query(value = "id") id: Int,
        @Body dataSiswa: DataSiswa
    ): retrofit2.Response<DataSiswa> // bagian kanan terpotong di layar, kemungkinan Response<DataSiswa> atau Response<Void>

    @DELETE(value = "deleteTM.php/{id}")
    suspend fun hapusSatuSiswa(@Query(value = "id") id: Int): retrofit2.Response<Void>
}