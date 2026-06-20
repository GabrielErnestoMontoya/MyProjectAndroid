package com.example.myproyectandroid

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.LargeFloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SmallFloatingActionButton
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.SnackbarResult.*
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myproyectandroid.ui.theme.MyProyectAndroidTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyProyectAndroidTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

/*@Composable
fun ExamplesButtons (){
   // Button(onClick = {/* Accion */} ) {
     //   Text(text = "Aceptar")
//}

    Column(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
         Button(onClick = {/* Accion */} ) {
           Text(text = "Aceptar")
}
        FilledTonalButton(onClick = {/* Accion */}) {
            Text(text = "Guardar Borrador")
        }

        OutlinedButton(onClick = {/* Accion */}) {
            Text(text = "Editar Perfil")
        }
        TextButton(onClick = {/* Accion */}) {
            Text(text = "Cancelar")
        }
        Button(onClick = {/* Accion */}) {
            Icon(Icons.Default.Add, contentDescription = null)
            Spacer(Modifier.size(ButtonDefaults.IconSpacing))
        }
    }
}
*/
/*@Composable
fun ExamplesFAB() {
    Column(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        SmallFloatingActionButton(
            onClick = {},
            containerColor = MaterialTheme.colorScheme.secondaryContainer,
            contentColor = MaterialTheme.colorScheme.secondary
        ) {
            Icon(Icons.Filled.Add, contentDescription = "Small")
        }
        LargeFloatingActionButton(
            onClick = {},
            shape = CircleShape
        ) {
            Icon(Icons.Filled.Add, contentDescription = "Large")
        }
        ExtendedFloatingActionButton(
            onClick = {},

        ) {
            Icon(Icons.Filled.Add, contentDescription = "Extended")
        }
    }
}

*/
/*
@Composable
fun EjemploDialogoCompose() {
    // 1. Definimos el estado (¿se muestra el diálogo?)
    var showDialog by remember { mutableStateOf(false) }

    // Botón que activa el diálogo
    Button(onClick = { showDialog = true }) {
        Text("Eliminar elemento")
    }

    // 2. Declaramos el Diálogo
    if (showDialog) {
        AlertDialog(
            onDismissRequest = {
                // Se ejecuta cuando el usuario toca fuera del diálogo o pulsa "Atrás"
                showDialog = false
            },
            title = {
                Text(text = "Confirmar eliminación")
            },
            text = {
                Text(text = "¿Estás seguro de que deseas borrar este archivo permanentemente?")
            },
            confirmButton = {
                TextButton(onClick = {
                    showDialog = false
                    // Aquí iría tu lógica de borrado
                }) {
                    Text("Confirmar")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDialog = false }) {
                    Text("Cancelar")
                }
            }
        )
    }
}
*/

@Composable
fun CardBonito(
    count: String = "123",
    date: String = "20/01/2026",
    title: String = "Título de ejemplo",
    direction: String = "Av. Siempre Viva 123",
    mount: String = "$1,500.00"
) {
    // El Box principal actúa como el RelativeLayout contenedor
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        // 1. LA CARD (Contenedor principal de datos)
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 24.dp), // Espacio para el "Mount" que sobresale arriba
            shape = RoundedCornerShape(5.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF6200EE)) // Color de ejemplo
        ) {
            Column(
                modifier = Modifier
                    .padding(10.dp)
                    .fillMaxWidth()
            ) {
                // Fila Superior (Count y Date) - Equivalente al RelativeLayout interno
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(text = count, color = Color.White, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodySmall)
                    Text(text = date, color = Color.White, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodySmall)
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Título
                Text(
                    text = title,
                    color = Color.White,
                    fontSize = 20.sp,
                    fontFamily = FontFamily.SansSerif,
                    fontWeight = FontWeight.Medium
                )

                // Dirección
                Text(
                    text = direction,
                    color = Color.White,
                    style = MaterialTheme.typography.bodySmall
                )

                // Espacio extra al final (el View vacío del XML)
                Spacer(modifier = Modifier.height(24.dp))
            }
        }

        // 2. EL MONTO (Texto centrado arriba que sobresale)
        Surface(
            modifier = Modifier.align(Alignment.TopCenter),
            color = Color(0xFF3700B3), // Color de fondo del monto
            shape = RoundedCornerShape(8.dp),
            shadowElevation = 4.dp
        ) {
            Text(
                text = mount,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                color = Color.White,
                style = MaterialTheme.typography.headlineMedium,
                fontFamily = FontFamily.SansSerif
            )
        }

        // 3. LOS BOTONES FLOTANTES (FABs en horizontal)
        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter) // Los posicionamos abajo al centro
                .offset(y = 20.dp), // Los movemos hacia afuera de la card para el efecto visual
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            SmallFloatingActionButton(
                onClick = { /* Info */ },
                containerColor = MaterialTheme.colorScheme.primary
            ) {
                Icon(Icons.Default.Info, contentDescription = "Info")
            }

            SmallFloatingActionButton(
                onClick = { /* Edit */ },
                containerColor = MaterialTheme.colorScheme.secondary
            ) {
                Icon(Icons.Default.Edit, contentDescription = "Edit")
            }
        }
    }
}


@Composable
fun PantallaPrincipal() {
    // 1. Las variables de ESTADO se colocan AQUÍ (dentro del Composable)

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    // 2. El Scaffold organiza la estructura visual
    Scaffold(
        snackbarHost = {
            // El Host es el "escenario" donde aparecerá el Snackbar
            SnackbarHost(hostState = snackbarHostState)
        }
    ) { paddingValues ->
        // 3. El contenido principal
        // Usamos paddingValues para que el contenido no quede debajo de la TopBar o Snackbar

        Box(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Button(onClick = {
                // 4. Lanzamos la corrutina (el "hilo" asíncrono)
                scope.launch {
                    val result = snackbarHostState.showSnackbar(
                        message = "Elemento eliminado",
                        actionLabel = "Deshacer",
                        duration = SnackbarDuration.Short
                    )

                    // Opcional: Manejar la acción del botón "Deshacer"
                    when (result) {
                        SnackbarResult.ActionPerformed -> {
                            /* Aquí pondrías la lógica para restaurar el item */
                            print("ActionPerformed")
                            Log.d("MI_APP", "ActionPerformed")
                        }
                        SnackbarResult.Dismissed -> { /* Se cerró solo */
                            print("Dismissed")
                            Log.e("MI_APP", "Dismissed")
                        }

                        Dismissed -> TODO()
                        ActionPerformed -> TODO()
                    }
                }
            }) {
                Text("Mostrar Snackbar")
            }

        }
        CardBonito()
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyProyectAndroidTheme {
        //Greeting("Android")
        //ExamplesButtons ()
        //ExamplesFAB()
        //EjemploDialogoCompose()
        //CardBonito()
        PantallaPrincipal()
    }
}