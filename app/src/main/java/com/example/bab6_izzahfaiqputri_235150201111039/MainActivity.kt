package com.example.bab6_izzahfaiqputri_235150201111039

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
//import android.os.Bundle
//import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
// Ganti dengan nama tema project Anda yang sebenarnya (terletak di ui.theme)
//import com.example.bab6_izzahfaiqputri_235150201111039.ui.theme.BAB6_izzahfaiqputri_235150201111039Theme
import androidx.navigation.compose.rememberNavController
import com.example.bab6_izzahfaiqputri_235150201111039.ui.theme.BAB6_izzahfaiqputri_235150201111039Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Pastikan menggunakan nama tema project Anda
            BAB6_izzahfaiqputri_235150201111039Theme {
                // Membuat NavHostController yang akan mengingat state navigasi
                val navController = rememberNavController()
                // Memanggil fungsi NavGraph untuk menampilkan Navigation Host
                NavGraph(navController = navController)
            }
        }
    }
}