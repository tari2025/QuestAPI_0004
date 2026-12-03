
package com.example.mydata.view

import android.widget.Toast
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mydata.uicontroller.route.DestinasiEdit
import com.example.mydata.viewmodel.EditViewModel
import com.example.mydata.viewmodel.PenyediaViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditsiswaScreen(
    navigasiBack: () -> Unit,
    onNavigasiUp: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: EditViewModel = viewModel(
        factory = PenyediaViewModel.Factory
    )
) {

    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()

    Scaffold(
        topBar = {
            SiswaTopAppBar(
                title = stringResource(
                    id = DestinasiEdit.titleRes
                ),
                canNavigateBack = true,
                navigateUp = onNavigasiUp
            )
        },
        modifier = modifier
    ) { innerPadding ->

        EntrySiswaBody(
            uiStateSiswa = viewModel.uiStateSiswa,
            onSiswaValueChange = viewModel::updateUiState,

            onSaveClick = {
                coroutineScope.launch {

                    val berhasil = viewModel.editStatusSiswa()

                    if (berhasil) {

                        Toast.makeText(
                            context,
                            "Data berhasil diperbarui",
                            Toast.LENGTH_SHORT
                        ).show()

                        navigasiBack()

                    } else {

                        Toast.makeText(
                            context,
                            viewModel.errorMessage,
                            Toast.LENGTH_LONG
                        ).show()
                    }
                }
            },

            modifier = modifier.padding(
                paddingValues = innerPadding
            )
        )
    }
}
