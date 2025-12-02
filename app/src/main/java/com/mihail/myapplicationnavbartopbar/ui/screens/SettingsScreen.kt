package com.mihail.myapplicationnavbartopbar.ui.screens



import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

import androidx.navigation.NavController
import com.mihail.myapplicationnavbartopbar.ui.components.MainTopAppBar
import com.mihail.myapplicationnavbartopbar.ui.components.ScreenTopBar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(navController: NavController) {
    Scaffold(
        topBar = { MainTopAppBar(
            title = "Settings",
            navController = navController,
            // Use the 'colors' parameter instead of individual color properties
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer,
                titleContentColor = MaterialTheme.colorScheme.primary
            )
        ) }
    ) { padding ->
        Text("Settings Screen", modifier = Modifier.padding(padding))
    }
}
