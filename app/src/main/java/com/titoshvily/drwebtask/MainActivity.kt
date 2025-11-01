package com.titoshvily.drwebtask

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.titoshvily.drwebtask.presentation.appdetail.AppDetailViewModel
import com.titoshvily.drwebtask.presentation.applist.AppListViewModel
import com.titoshvily.drwebtask.presentation.navigation.NavGraph

import com.titoshvily.drwebtask.ui.theme.DrWebTaskTheme

class MainActivity : ComponentActivity() {

    private val appContainer by lazy { AppContainer(applicationContext) }

    private val appListViewModel: AppListViewModel by viewModels {
        object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return appContainer.provideAppListViewModel() as T
            }
        }
    }

    private val appDetailViewModel: AppDetailViewModel by viewModels {
        object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return appContainer.provideAppDetailViewModel() as T
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            DrWebTaskTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    NavGraph(
                        appListViewModel = appListViewModel,
                        appDetailViewModel = appDetailViewModel
                    )
                }
            }
        }
    }
}