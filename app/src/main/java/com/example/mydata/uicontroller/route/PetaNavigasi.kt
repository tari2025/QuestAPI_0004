
package com.example.mydata.uicontroller.route

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.mydata.view.HalamanEntryScreen
import com.example.mydata.view.HalamanHomeScreen
import com.example.mydata.view.DetailSiswaScreen
import com.example.mydata.view.EditsiswaScreen

@Composable
fun DataSiswaApp(
    navController: NavHostController = rememberNavController(),
    modifier: Modifier = Modifier
) {
    HostNavigasi(
        navController = navController,
        modifier = modifier
    )
}

@Composable
fun HostNavigasi(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {

    // Kembali ke Home dan membuat ulang halaman
    fun kembaliKeHome() {
        navController.navigate(DestinasiHome.route) {
            popUpTo(DestinasiHome.route) {
                inclusive = true
                saveState = false
            }

            launchSingleTop = true
            restoreState = false
        }
    }

    NavHost(
        navController = navController,
        startDestination = DestinasiHome.route,
        modifier = modifier
    ) {

        // HALAMAN HOME
        composable(DestinasiHome.route) {
            HalamanHomeScreen(
                navigateToItemEntry = {
                    navController.navigate(DestinasiEntry.route)
                },
                navigateToItemDetail = { idSiswa ->
                    navController.navigate(
                        "${DestinasiDetail.route}/$idSiswa"
                    )
                }
            )
        }

        // HALAMAN TAMBAH DATA
        composable(DestinasiEntry.route) {
            HalamanEntryScreen(
                navigateBack = {
                    kembaliKeHome()
                }
            )
        }

        // HALAMAN DETAIL DAN DELETE
        composable(
            route = DestinasiDetail.routeWithArgs,
            arguments = listOf(
                navArgument(DestinasiDetail.ITEM_ID_ARG) {
                    type = NavType.IntType
                }
            )
        ) {
            DetailSiswaScreen(
                navigateToEditItem = { idSiswa ->
                    navController.navigate(
                        "${DestinasiEdit.route}/$idSiswa"
                    )
                },
                navigateBack = {
                    kembaliKeHome()
                }
            )
        }

        // HALAMAN EDIT DATA
        composable(
            route = DestinasiEdit.routeWithArgs,
            arguments = listOf(
                navArgument(DestinasiEdit.ITEM_ID_ARG) {
                    type = NavType.IntType
                }
            )
        ) {
            EditsiswaScreen(
                navigasiBack = {
                    kembaliKeHome()
                },
                onNavigasiUp = {
                    navController.navigateUp()
                }
            )
        }
    }
}
