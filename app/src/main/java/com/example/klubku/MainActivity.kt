package com.example.klubku

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.klubku.controllNavigasi.AplikasiKlubKu
import com.example.klubku.ui.theme.KlubKuTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { KlubKuTheme { AplikasiKlubKu() } }
    }
}
