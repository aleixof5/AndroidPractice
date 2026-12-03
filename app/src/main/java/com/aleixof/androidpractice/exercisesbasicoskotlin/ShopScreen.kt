package com.aleixof.androidpractice.exercisesbasicoskotlin

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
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


@Preview(showSystemUi = true)
@Composable
fun ShopScreen(modifier: Modifier = Modifier) {
    var counter by rememberSaveable() { mutableStateOf(0) }

    Column(modifier) {
        ProductCounter(
            counter = counter,
            onIncrease = { counter++ },
            onDecrease = {
                if (counter > 0){
                counter--
            }
            },
            onReset = {counter = 0})
    }
}


@Composable
fun ProductCounter(
    counter: Int,
    onIncrease: () -> Unit,
    onDecrease: () -> Unit,
    onReset: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)

    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .padding(
                    start = 130.dp,
                    top = 160.dp
                )
        ) {
            Text(
                "Mi tienda",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                "Productos en el carrito"
            )

            Text(
                "$counter",
                fontSize = 35.sp)

            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                Button(onClick = { onIncrease() }
                ) {
                    Text(
                        "+",
                        fontSize = 25.sp
                    )
                }

                Button(onClick = { onDecrease() }
                ) {
                    Text(
                        "-",
                        fontSize = 25.sp
                    )
                }
            }
            Button(onClick = { onReset() }) {
                Text("Reset",
                    fontSize = 18.sp)
            }

        }

    }
}
