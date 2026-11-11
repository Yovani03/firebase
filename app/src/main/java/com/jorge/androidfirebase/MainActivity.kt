package com.jorge.androidfirebase

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.jorge.androidfirebase.ui.navigation.Navigation
import com.jorge.androidfirebase.ui.theme.AndroidfirebaseTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            AndroidfirebaseTheme() {
                Navigation(this)
            }
        }
    }
}
