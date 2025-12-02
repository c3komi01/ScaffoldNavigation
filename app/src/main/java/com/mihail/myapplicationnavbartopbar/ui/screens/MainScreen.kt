package com.mihail.myapplicationnavbartopbar.ui.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import com.mihail.myapplicationnavbartopbar.ui.components.MainTopAppBar // Assuming this is your custom TopAppBar

@OptIn(ExperimentalMaterial3Api::class) // Add this annotation for TopAppBarDefaults
@Composable
fun MainScreen(navController: NavController) {
    Scaffold(
        topBar = {
            MainTopAppBar(
                title = "My App",
                navController = navController,
                // Use the 'colors' parameter instead of individual color properties
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary
                )
            )
        }
    ) { padding ->
        Text("Main Screen", modifier = Modifier.padding(padding))
    }
}
