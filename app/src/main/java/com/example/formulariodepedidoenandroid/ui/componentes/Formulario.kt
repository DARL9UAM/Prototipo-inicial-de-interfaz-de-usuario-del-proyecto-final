package com.example.formulariodepedidoenandroid.ui.componentes

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.foundation.text.KeyboardOptions

@Composable
fun FormularioScreen() {
    var nombre by remember { mutableStateOf("") }
    var telefono by remember { mutableStateOf("") }
    var direccion by remember { mutableStateOf("") }
    var producto by remember { mutableStateOf("") }
    var cantidad by remember { mutableStateOf("") }

    var snackbarHostState = remember { SnackbarHostState() }
    var scope = rememberCoroutineScope()

    val nombreError = nombre.isBlank()
    val telefonoError = telefono.length != 8
    val direccionError = direccion.isBlank()
    val productoError = producto.isBlank()
    val cantidadError = cantidad.isBlank() || cantidad.toIntOrNull() == null

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) {innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = "Formulario de Pedido",
                style = MaterialTheme.typography.headlineLarge)
            Spacer(modifier = Modifier.height(20.dp))
            //Nombre
            OutlinedTextField(
                value = nombre,
                onValueChange = {nombre = it},
                label = {Text("Nombre")},
                isError = nombreError,
                singleLine = true
            )
            Spacer(modifier = Modifier.height(10.dp))
            //Telefono
            OutlinedTextField(
                value = telefono,
                onValueChange = { input ->
                    if (input.all { it.isDigit() } && input.length <= 8) {
                        telefono = input
                    }
                },
                label = { Text("Telefono") },
                isError = telefonoError && telefono.isNotEmpty(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                supportingText = {
                    if(telefonoError && telefono.isNotEmpty()){
                        Text("El telefono debe tener 8 digitos")
                    }
                },
                singleLine = true
            )
            Spacer(modifier = Modifier.height(10.dp))
            //Direccion
            OutlinedTextField(
                value = direccion,
                onValueChange = {direccion = it},
                label = {Text("Direccion")},
                isError = direccionError,
                singleLine = true
            )
            Spacer(modifier = Modifier.height(10.dp))
            //Producto
            OutlinedTextField(
                value = producto,
                onValueChange = {producto = it},
                label = {Text("Producto")},
                isError = productoError,
                singleLine = true
            )
            Spacer(modifier = Modifier.height(10.dp))
            OutlinedTextField(
                value = cantidad,
                onValueChange = {input ->
                    if (input.all { it.isDigit() }) {
                        cantidad = input
                    }
                },
                label = {Text("Cantidad")},
                isError = cantidadError,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true
            )
            Spacer(modifier = Modifier.height(20.dp))

            Button(modifier = Modifier.fillMaxWidth(0.8f),onClick = {
                if (nombreError || telefonoError || direccionError || productoError || cantidadError){
                    scope.launch {
                        snackbarHostState.showSnackbar(
                            message = "Por favor, complete todos los campos correctamente"
                        )
                    }
                }
                else{
                    //Limpiar campos al enviar el pedido
                    nombre = ""
                    telefono = ""
                    direccion = ""
                    producto = ""
                    cantidad = ""
                    scope.launch {
                        snackbarHostState.showSnackbar(
                            message = "¡Sea ha enviado el pedido con exito!"
                        )
                    }
                }
            }) { Text(text = "Enviar")}
        }
    }

}