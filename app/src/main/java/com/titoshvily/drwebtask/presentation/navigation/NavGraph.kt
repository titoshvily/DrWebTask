package com.titoshvily.drwebtask.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.titoshvily.drwebtask.presentation.appdetail.AppDetailScreen
import com.titoshvily.drwebtask.presentation.appdetail.AppDetailViewModel
import com.titoshvily.drwebtask.presentation.applist.AppListScreen
import com.titoshvily.drwebtask.presentation.applist.AppListViewModel

@Composable
fun NavGraph(
    appListViewModel: AppListViewModel,
    appDetailViewModel: AppDetailViewModel
) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "appList") {
        composable("appList") {
            AppListScreen(
                viewModel = appListViewModel,
                onAppClick = { packageName ->
                    navController.navigate("appDetail/$packageName")
                }
            )
        }
        composable("appDetail/{packageName}") { backStackEntry ->
            val packageName = backStackEntry.arguments?.getString("packageName") ?: ""

            LaunchedEffect(packageName) {
                appDetailViewModel.loadAppDetail(packageName)
            }

            AppDetailScreen(
                viewModel = appDetailViewModel,
                packageName = packageName,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}