package com.aleixof.androidpractice.exercisesbasicoskotlin

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/*
Tu aplicación deberá cumplir estas condiciones:
1. Mostrar el título Bienvenido a mi App.
2. Mostrar un TextField donde el usuario pueda escribir su nombre.
3. Incorporar un botón Saludar.
4. Al pulsar el botón, mostrar el mensaje ¡Hola, nombre!, utilizando el nombre introducido.
5. Si el usuario no ha escrito nada o solamente ha introducido espacios, mostrar Introduce un nombre.
 */

@Preview(showSystemUi = true)
@Composable
fun WelcomeScreen() {
    var name by rememberSaveable { mutableStateOf(String) }
    var greeting = "Hola $name"

    Column(modifier= modifier) {
        WelcomeForm(
            name = "",
            greeting = greeting,
            onNameChange = "",
            onGreet =
        ) { }
    }

}

@Composable
fun WelcomeForm(
    name: String,
    greeting: String,
    onNameChange: (String) -> Unit,
    onGreet: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 150.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "Bienvenido a mi App",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            "Introduce tu nombre",
            fontSize = 16.sp,
            modifier = Modifier
                .padding(top = 5.dp)
        )

        TextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Escribe tu nombre") }
        )

        Button(onClick = { onGreet()} ) {
            Text("Saludar")
        }

        Text(greeting)


    }
}