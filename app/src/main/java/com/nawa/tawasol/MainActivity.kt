package com.nawa.tawasol

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.ui.Modifier
import com.nawa.tawasol.navigation.AppNav
import com.nawa.tawasol.ui.theme.TawasolTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TawasolTheme {
                        AppNav(modifier = Modifier)
            }
        }
    }
}



