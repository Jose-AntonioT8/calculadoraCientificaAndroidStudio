package com.example.pruebacalculadora

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.onClick
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.pruebacalculadora.ui.theme.PruebaCalculadoraTheme
import java.lang.Math.log
import java.lang.Math.pow
import kotlin.Double.Companion.NaN
import kotlin.math.log10
import kotlin.math.pow
import kotlin.math.sqrt


@Composable
public fun NumericButton(
    number: Int,
    onClick: (Int) -> Unit,
    colorBtn : Color = Color.White,
    contenidoCOlor : Color = Color.Black,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = { onClick(number) },
        modifier = modifier,
        colors = ButtonDefaults.buttonColors(containerColor = colorBtn, contentColor = contenidoCOlor)
    ) {
        Text(text = number.toString())
    }
}
@Composable
public fun optionButton(
    option : String,
    colorBtn : Color = Color.White,
    contenidoCOlor : Color = Color.Red,
    onClick: (String) -> Unit,
    modifier: Modifier = Modifier
){
    Button (
        onClick = { onClick(option) },
        modifier = modifier,
        colors = ButtonDefaults.buttonColors(containerColor = colorBtn, contentColor = contenidoCOlor)
    ){
        Text(text = option)
    }
}

public fun calculateOne(value: String): String {
    val operadores = arrayOf("sqrt", "log10", "pow", "abs", "sen", "cos", "tng", "arsen", "arcs", "arctng", "trunc", "round")
    var resultadoString: String

    // Limpiar espacios al inicio y al final
    val trimmedValue = value.trim()

    if (trimmedValue.isEmpty()) {
        return "Error: Expresión vacía"
    }

    var operadorEncontrado: String? = null
    var posOperador: Int = -1

    for (op in operadores) {
        val lastIndexOfOp = trimmedValue.lastIndexOf(op)
        if (lastIndexOfOp > 0 && lastIndexOfOp > posOperador) {
            posOperador = lastIndexOfOp
            operadorEncontrado = op
        } else if (lastIndexOfOp == 0 && op == "-" && trimmedValue.length > 1 && !operadores.any { trimmedValue[1].toString() == it } ) {
            continue
        }
    }
    if (operadorEncontrado == null || posOperador == 0 || posOperador == trimmedValue.length - 1) {
        if (trimmedValue.toDoubleOrNull() != null && operadorEncontrado == null) return trimmedValue // Es un número válido
        return "Error: Formato"
    }
    val numString = trimmedValue.substring(0, posOperador)

    if (numString.isEmpty() ) {
        return "Error: Falta operando"
    }
    try {
        val num1 = numString.toDouble()
        var resultado: Double = 0.0
        when (operadorEncontrado) {
            "sqrt" -> resultado = sqrt(num1)
            "log10" -> resultado = log10(num1)
            "pow"-> resultado = num1.pow(2)
            "abs" -> resultado = kotlin.math.abs(num1)
            "sen" -> resultado = kotlin.math.sin(num1)
            "cos" -> resultado = kotlin.math.cos(num1)
            "tng" -> resultado = kotlin.math.tan(num1)
            "arsen" -> resultado = kotlin.math.asin(num1)
            "arcs" -> resultado = kotlin.math.acos(num1)
            "arctng" -> resultado = kotlin.math.atan(num1)
            "trunc" -> resultado = kotlin.math.truncate(num1)
            "round" -> resultado = kotlin.math.round(num1)

            else -> return "Error: Operador desconocido"
        }
        if (resultado.isNaN()) {
            return "Error: Operación inválida"
        }
        resultadoString = if (resultado % 1 == 0.0) {
            resultado.toLong().toString()
        } else {
            String.format("%.4f", resultado).trimEnd('0').trimEnd('.')
            resultado.toString()
        }

    } catch (e: NumberFormatException) {
        resultadoString = "Error: Número inválido"
    }

    return resultadoString
}


public fun calculateSimpleExpression(value: String): String {
    val operadores = arrayOf("+", "-", "*", "/", "%", "^", "log")
    var resultadoString: String

    // Limpiar espacios al inicio y al final
    val trimmedValue = value.trim()

    if (trimmedValue.isEmpty()) {
        return "Error: Expresión vacía"
    }

    var operadorEncontrado: String? = null
    var posOperador: Int = -1

    for (op in operadores) {
        val lastIndexOfOp = trimmedValue.lastIndexOf(op)
        if (lastIndexOfOp > 0 && lastIndexOfOp > posOperador) {
            posOperador = lastIndexOfOp
            operadorEncontrado = op
        } else if (lastIndexOfOp == 0 && op == "-" && trimmedValue.length > 1 && !operadores.any { trimmedValue[1].toString() == it } ) {
            continue
        }
    }


    if (operadorEncontrado == null || posOperador == 0 || posOperador == trimmedValue.length - 1) {
        if (trimmedValue.toDoubleOrNull() != null && operadorEncontrado == null) return trimmedValue // Es un número válido
        return "Error: Formato"
    }
    var num1String = trimmedValue.substring(0, posOperador)
    var num2String = trimmedValue.substring(posOperador + 1)


    if (operadorEncontrado=="log"){
         num1String = trimmedValue.substring(0, posOperador)
         num2String = trimmedValue.substring(posOperador + 3)

    }

    if (num1String.isEmpty() || num2String.isEmpty()) {
        return "Error: Falta operando"
    }

    if (operadores.contains(num1String) || operadores.contains(num2String)){
        return "Error: Operando inválido"
    }


    try {
        val num1 = num1String.toDouble()
        val num2 = num2String.toDouble()
        var resultado: Double = 0.0

        when (operadorEncontrado) {
            "+" -> resultado = num1 + num2
            "%"->{
                if (num2 == 0.0) {
                    return "Error: División por cero"
                }
                resultado = num1 % num2
            }
            "-" -> resultado = num1 - num2
            "*" -> resultado = num1 * num2
            "log" -> resultado = kotlin.math.log(num1, num2)
            "/" -> {
                if (num2 == 0.0) {
                    return "Error: División por cero"
                }
                resultado = num1 / num2
            }
            "^" -> resultado = num1.pow(num2)

            else -> return "Error: Operador desconocido"
        }

        resultadoString = if (resultado % 1 == 0.0) {
            resultado.toLong().toString()
        } else {
            String.format("%.4f", resultado).trimEnd('0').trimEnd('.')
            resultado.toString()
        }

    } catch (e: NumberFormatException) {
        resultadoString = "Error: Número inválido"
    }

    return resultadoString
}
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PruebaCalculadoraTheme {
                var numPantalla by remember { mutableStateOf("") }
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(
                        modifier = Modifier
                            .padding(innerPadding)
                            .padding(16.dp)
                    ) {
                        TextField(
                            value = numPantalla,
                            onValueChange = { numPantalla = it },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            enabled = false,
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        var calcCien by remember { mutableStateOf(true) }
                        Text(
                            text = "Calculadora científica "
                        )
                        Switch(
                            checked = calcCien,
                            onCheckedChange = {
                                calcCien = it
                            }
                        )
                        Spacer(modifier = Modifier.height(16.dp))

                        LazyVerticalGrid(
                            columns = GridCells.Fixed(4), // 4 columnas
                            modifier = Modifier.fillMaxWidth(),
                            verticalArrangement = Arrangement.spacedBy(8.dp), // Espacio vertical
                            horizontalArrangement = Arrangement.spacedBy(8.dp) // Espacio horizontal
                        ) {
                            item {
                                NumericButton(
                                    number = 1,
                                    onClick = { numeroPresionado ->
                                        numPantalla += numeroPresionado.toString()
                                    }
                                )
                            }
                            item {
                                NumericButton(
                                    number = 2,
                                    onClick = { numeroPresionado ->
                                        numPantalla += numeroPresionado.toString()
                                    }
                                )
                            }
                            item {
                                NumericButton(
                                    number = 3,
                                    onClick = { numeroPresionado ->
                                        numPantalla += numeroPresionado.toString()
                                    }
                                )
                            }
                            item{
                                optionButton(
                                    option = "C",
                                    onClick = {
                                        numPantalla = ""
                                    }
                                )
                            }
                            item {
                                NumericButton(
                                    number = 4,
                                    onClick = { numeroPresionado ->
                                        numPantalla += numeroPresionado.toString()
                                    }
                                )
                            }
                            item {
                                NumericButton(
                                    number = 5,
                                    onClick = { numeroPresionado ->
                                        numPantalla += numeroPresionado.toString()
                                    }
                                )
                            }
                            item {
                                NumericButton(
                                    number = 6,
                                    onClick = { numeroPresionado ->
                                        numPantalla += numeroPresionado.toString()
                                    }
                                )
                            }
                            item{
                                optionButton(
                                    option = "+",
                                    onClick = {
                                        numPantalla +="+"
                                    }
                                )
                            }
                            item {
                                NumericButton(
                                    number = 7,
                                    onClick = { numeroPresionado ->
                                        numPantalla += numeroPresionado.toString()
                                    }
                                )
                            }
                            item {
                                NumericButton(
                                    number = 8,
                                    onClick = { numeroPresionado ->
                                        numPantalla += numeroPresionado.toString()
                                    }
                                )
                            }
                            item {
                                NumericButton(
                                    number = 9,
                                    onClick = { numeroPresionado ->
                                        numPantalla += numeroPresionado.toString()
                                    }
                                )
                            }
                            item{
                                optionButton(
                                    option = "-",
                                    onClick = {
                                        numPantalla +="-"
                                    }
                                )
                            }
                            item {
                                NumericButton(
                                    number = 0,
                                    onClick = { numeroPresionado ->
                                        numPantalla += numeroPresionado.toString()
                                    }
                                )
                            }
                            item{
                                optionButton(
                                    option = "*",
                                    onClick = {
                                        numPantalla +="*"
                                    }
                                )
                            }
                            item{
                                optionButton(
                                    option = "/",
                                    onClick = {
                                        numPantalla +="/"
                                    }
                                )
                            }
                            item{
                                optionButton(
                                    option = "=",
                                    onClick = {
                                        numPantalla = calculateSimpleExpression(numPantalla)
                                    },
                                    contenidoCOlor = Color.White,
                                    colorBtn = Color.Red
                                )
                            }
                            item{
                                optionButton(
                                    option = "%",
                                    onClick = {
                                        numPantalla +="%"
                                    }
                                )
                            }
                            item{
                                optionButton(
                                    option =".",
                                    onClick = {
                                        numPantalla +="."
                                    }
                                )
                            }
                            if (calcCien){
                                item{
                                    optionButton(
                                        option = "sqrt",
                                        onClick = {
                                            numPantalla +="sqrt"
                                            numPantalla = calculateOne(numPantalla)
                                        },
                                        contenidoCOlor = Color.Black
                                    )
                                }
                                item{
                                    optionButton(
                                        option = "log10",
                                        onClick = {
                                            numPantalla +="log10"
                                            numPantalla = calculateOne(numPantalla)
                                        },
                                        contenidoCOlor = Color.Black
                                    )
                                }
                                item{
                                    optionButton(
                                        option = "pow",
                                        onClick = {
                                            numPantalla +="pow"
                                            numPantalla = calculateOne(numPantalla)
                                        },
                                        contenidoCOlor = Color.Black
                                    )
                                }
                                item{
                                    optionButton(
                                        option = "log",
                                        onClick = {
                                            numPantalla +="log"
                                        },
                                        contenidoCOlor = Color.Black
                                    )
                                }
                                item{
                                    optionButton(
                                        option = "abs",
                                        onClick = {
                                            numPantalla +="abs"
                                            numPantalla = calculateOne(numPantalla)
                                        },
                                        contenidoCOlor = Color.Black
                                    )
                                }
                                item{
                                    optionButton(
                                        option = "sen",
                                        onClick = {
                                            numPantalla +="sen"
                                            numPantalla = calculateOne(numPantalla)
                                        },
                                        contenidoCOlor = Color.Black
                                    )
                                }
                                item{
                                    optionButton(
                                        option = "cos",
                                        onClick = {
                                            numPantalla +="cos"
                                            numPantalla = calculateOne(numPantalla)
                                        },
                                        contenidoCOlor = Color.Black
                                    )
                                }
                                item{
                                    optionButton(
                                        option = "tng",
                                        onClick = {
                                            numPantalla +="tng"
                                            numPantalla = calculateOne(numPantalla)
                                        },
                                        contenidoCOlor = Color.Black
                                    )
                                }
                                item{
                                    optionButton(
                                        option = "arsen",
                                        onClick = {
                                            numPantalla +="arsen"
                                            numPantalla = calculateOne(numPantalla)
                                        },
                                        contenidoCOlor = Color.Black
                                    )
                                }
                                item{
                                    optionButton(
                                        option = "arcs",
                                        onClick = {
                                            numPantalla +="arcs"
                                            numPantalla = calculateOne(numPantalla)
                                        },
                                        contenidoCOlor = Color.Black
                                    )
                                }
                                item{
                                    optionButton(
                                        option = "arctng",
                                        onClick = {
                                            numPantalla +="arctng"
                                            numPantalla = calculateOne(numPantalla)
                                        },
                                        contenidoCOlor = Color.Black
                                    )
                                }
                                item{
                                    optionButton(
                                        option = "^",
                                        onClick = {
                                            numPantalla +="^"
                                        },
                                        contenidoCOlor = Color.Black
                                    )
                                }
                                item{
                                    optionButton(
                                        option = "trunc",
                                        onClick = {
                                            numPantalla +="trunc"
                                            numPantalla = calculateOne(numPantalla)
                                        },
                                        contenidoCOlor = Color.Black
                                    )
                                }
                                item{
                                    optionButton(
                                        option = "round",
                                        onClick = {
                                            numPantalla +="round"
                                            numPantalla = calculateOne(numPantalla)
                                        },
                                        contenidoCOlor = Color.Black
                                    )
                                }
                            }

                        }

                    }
                }
            }
        }
    }

    fun addNum(numPantalla: String, number: Number): String {
        var valor = numPantalla + "${number.toString()}";
        return valor;
    }



    @Preview(showBackground = true)
    @Composable
    fun GreetingPreview() {
        PruebaCalculadoraTheme {

        }
    }
}