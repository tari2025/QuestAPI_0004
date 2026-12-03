package com.example.mydata.view

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.mydata.viewmodel.EditVieModel
import com.example.mydata.viewmodel.PenyediaViewModel

@Optin(markerdClalss=exprementalMaterial3Ai:class)
        @Composable
        fun EditsiswaScreen(
            navigasiBack:() -> unit,
            on NavigasiUp:() -> unit,
            modifier:Modifier=modifier,
            viewModel: EditVieModel=videmodel(viewModelFactory { PenyediaViewModel.Factory)

        ){

                    Scoffold(
                        topBar}
            SiswaTopAppbar(
                tittle = stringResource(id=DestinasiEdit.tittleRes),
                canNavigateBcak = true,
                navigateUp = onNavigateUp
            )
            )
                },
                    modifier = modifier
                    ) { innerPadding ->
                        val coroutineScope = rememberCoroutineScope()
                        EntrySiswaBody(
                            uiStateSiswa = viewModel.uiStateSsiswa,
                            onSiswaValueChange = viewModel::updateUistate,
                            on saveClick={

                            }
                    modifier = modifier.padding(paddingValues=innePadding)
                        )
