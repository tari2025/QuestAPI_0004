package com.example.mydata.uicontroller.route

import com.example.mydata.R

object DestinasiDetail : DestinasiNavigasi {
    override val route = "detail_siswa"
    override val titleRes = R.string.detail_siswa

    const val itemIdArg = "idSiswa"
    const val ITEM_ID_ARG = "idSiswa"
    val routeWithArgs = "$route/{$itemIdArg}"
}
