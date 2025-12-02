package com.mihail.myapplicationnavbartopbar

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.mihail.myapplicationnavbartopbar.ui.screens.ScaffoldApp
import com.mihail.myapplicationnavbartopbar.ui.theme.MyApplicationNavbarTopBarTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            MyApplicationNavbarTopBarTheme {
                ScaffoldApp()
            }
        }
    }
}
