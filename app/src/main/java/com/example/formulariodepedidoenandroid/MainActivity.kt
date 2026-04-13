package com.example.formulariodepedidoenandroid

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.formulariodepedidoenandroid.ui.componentes.FormularioScreen
import com.example.formulariodepedidoenandroid.ui.theme.FormularioDePedidoEnAndroidTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FormularioDePedidoEnAndroidTheme {
                FormularioScreen()
            }
        }
    }
}
