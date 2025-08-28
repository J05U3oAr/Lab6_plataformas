package com.example.lab_6

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab_6.ui.theme.Lab_6Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Lab_6Theme {
                ContadorApp()
            }
        }
    }
}

@Composable
fun ContadorApp() {
    // Estados
    var contador by remember { mutableStateOf(0) }
    var totalIncrementos by remember { mutableStateOf(0) }
    var totalDecrementos by remember { mutableStateOf(0) }
    var valorMaximo by remember { mutableStateOf(0) }
    var valorMinimo by remember { mutableStateOf(0) }
    var totalCambios by remember { mutableStateOf(0) }
    var historial by remember { mutableStateOf(listOf<Pair<Int, Boolean>>()) } // Int = valor, Boolean = true si incremento

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Título
        Text(
            text = "Arodi Josué Chávez Ramírez",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // Contador con botones
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = {
                    contador--
                    totalDecrementos++
                    totalCambios++
                    if (totalCambios == 1 || contador < valorMinimo) valorMinimo = contador
                    historial = historial + (contador to false)
                },
                modifier = Modifier.size(60.dp)
            ) {
                Text("-", fontSize = 24.sp)
            }

            Text(
                text = contador.toString(),
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(24.dp)
            )

            Button(
                onClick = {
                    contador++
                    totalIncrementos++
                    totalCambios++
                    if (contador > valorMaximo) valorMaximo = contador
                    if (totalCambios == 1 || contador < valorMinimo) valorMinimo = contador
                    historial = historial + (contador to true)
                },
                modifier = Modifier.size(60.dp)
            ) {
                Text("+", fontSize = 24.sp)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Estadísticas
        Text("Total incrementos: $totalIncrementos")
        Text("Total decrementos: $totalDecrementos")
        Text("Valor máximo: $valorMaximo")
        Text("Valor mínimo: $valorMinimo")
        Text("Total cambios: $totalCambios")

        Spacer(modifier = Modifier.height(16.dp))

        // Historial
        Text("Historial:", fontWeight = FontWeight.Bold, fontSize = 18.sp)
        LazyVerticalGrid(
            columns = GridCells.Fixed(5),
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .padding(8.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            items(historial) { (valor, incremento) ->
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .background(if (incremento) Color(0xFF4CAF50) else Color(0xFFF44336)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = valor.toString(),
                        color = Color.White,
                        fontSize = 14.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Botón reiniciar
        Button(
            onClick = {
                contador = 0
                totalIncrementos = 0
                totalDecrementos = 0
                valorMaximo = 0
                valorMinimo = 0
                totalCambios = 0
                historial = emptyList()
            },
            colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
        ) {
            Text("Reiniciar", color = Color.White)
        }
    }
}
