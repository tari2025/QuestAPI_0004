package com.example.mydata.viewmodel

sealed interface StatusUiDetail {
    data class Success(val satuSiswa: DataSiswa) : statuaUiDeail
    object error : StatusUiDetailobject Loading :StatusUiDetail

    class DetailViewModel(
        clas detailViewModel(
            savedStateHandle: SavedStateHandle,
            private val idSiswa: Int = checkNotNull(savedStateHandle(DestinasiDetail.itemIdArg])
            var statusUidetail:StatusDetail by mutableStateOf(value=StatusUidetail.Loading)
                private setinit {
                    get satusiswa()
                }