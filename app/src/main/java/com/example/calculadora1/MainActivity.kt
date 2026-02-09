package com.example.calculadora1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.calculadora1.ui.theme.Calculadora1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Calculadora1Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting( modifier: Modifier = Modifier) {
    var num1 by remember { mutableStateOf(" ") }
    var num by remember { mutableStateOf(" ") }
    var Operacion by remember { mutableStateOf("") }
    val Resultado = (num.toDoubleOrNull()?:0.0) + (num1.toDoubleOrNull()?:0.0)
    val n1 = num1.toDoubleOrNull() ?: 0.0
    val n2 = num.toDoubleOrNull() ?: 0.0
    val resultado = when (Operacion) {
        "+" -> n1 + n2
        "-" -> n1 - n2
        "*" -> n1 * n2
        "/" -> if (n2 != 0.0) n1 / n2 else "Error"
        else -> 0.0
    }

    Column(modifier = modifier
        .fillMaxSize()
        .wrapContentSize(Alignment.Center),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center){
        TextField(
            value = num1,
            onValueChange = { num1 = it },
            label = {Text(text = "NUMERO 1")}
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            modifier = modifier,
            text = " $Operacion",
            fontSize = 20.sp
        )
        Spacer(modifier = Modifier.height(16.dp))


        TextField(
            value = num,
            onValueChange = { num = it },
            label = {Text(text = "NUMERO")}
        )
        Text(
            modifier = modifier,
            text = "El resultado es $resultado",
            fontSize = 20.sp
        )
        Row {
            Button(onClick = { Operacion = "+" }) { Text("+") }
            Button(onClick = { Operacion = "-" }) { Text("-") }
            Button(onClick = { Operacion = "*" }) { Text("*") }
            Button(onClick = { Operacion = "/" }) { Text("/") }
        }
        Spacer(modifier = Modifier.height(16.dp))
    }

}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Calculadora1Theme {
        Greeting( )
    }
}