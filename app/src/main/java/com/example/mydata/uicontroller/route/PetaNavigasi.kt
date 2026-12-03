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
import com.example.mydata.view.EditSiswaScreen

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
                navigateToItemDetail = {
                    navController.navigate(
                        "${DestinasiDetail.route}/$it"
                    )
                }
            )
        }

        // HALAMAN TAMBAH DATA
        composable(DestinasiEntry.route) {
            HalamanEntryScreen(
                navigateBack = {
                    navController.popBackStack()
                }
            )
        }

        // HALAMAN DETAIL
        composable(
            route = DestinasiDetail.routeWithArgs,
            arguments = listOf(
                navArgument(DestinasiDetail.ITEM_ID_ARG) {
                    type = NavType.IntType
                }
            )
        ) {
            DetailSiswaScreen(
                navigateBack = {
                    navController.popBackStack()
                },
                navigateToEditItem = {
                    navController.navigate(
                        "${DestinasiEdit.route}/$it"
                    )
                }
            )
        }

        // HALAMAN EDIT
        composable(
            route = DestinasiEdit.routeWithArgs,
            arguments = listOf(
                navArgument(DestinasiEdit.ITEM_ID_ARG) {
                    type = NavType.IntType
                }
            )
        ) {
            EditSiswaScreen(
                navigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}