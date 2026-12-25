package com.gopalpoddar.pickdeck

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.gopalpoddar.pickdeck.presentation.auth.AuthScreen
import com.gopalpoddar.pickdeck.presentation.profile.ProfileScreen
import com.gopalpoddar.pickdeck.ui.theme.PickDeckTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PickDeckTheme {
                Scaffold( modifier = Modifier.fillMaxSize() ) { innerPadding ->
                    ProfileScreen("Gopal Poddar",
                        "gopalpoddar.contact@gmail.com",
                        {},
                        {},
                        {},
                        {},
                        {},
                        {},
                        {},
                        {})
                }
            }
        }
    }
}



@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    PickDeckTheme {
        ProfileScreen("Gopal Poddar",
            "gopalpoddar.contact@gmail.com",
            {},
            {},
            {},
            {},
            {},
            {},
            {},
            {})
    }
}