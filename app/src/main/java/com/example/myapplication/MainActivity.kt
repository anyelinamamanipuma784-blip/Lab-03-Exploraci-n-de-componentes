package com.example.myapplication

import android.os.Bundle
import androidx.compose.foundation.Image
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.res.painterResource
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.res.painterResource
class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            // Estado para cambiar entre sección 1 (Contenedores) y 2 (Controles)
            var seccionActual by remember { mutableStateOf(1) }

            Scaffold(
                topBar = {
                    CenterAlignedTopAppBar(
                        title = {
                            Text(
                                if (seccionActual == 1) "1. CONTENEDORES" else "2. CONTROLES",
                                fontWeight = FontWeight.Bold
                            )
                        },
                        colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                            containerColor = if (seccionActual == 1) Color(0xFFF3E5F5) else Color(0xFFE3F2FD)
                        ),
                        actions = {
                            // Botón al ladito del título para cambiar de sección
                            Button(
                                onClick = { seccionActual = if (seccionActual == 1) 2 else 1 },
                                modifier = Modifier.padding(end = 8.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = Color.Black)
                            ) {
                                Text(if (seccionActual == 1) "Ir a Controles" else "Ir a Contenedores", fontSize = 10.sp)
                            }
                        }
                    )
                }
            ) { padding ->
                if (seccionActual == 1) {
                    ListaContenedores(padding)
                } else {
                    ListaControles(padding)
                }
            }
        }
    }
}

@Composable
fun ListaContenedores(padding: PaddingValues) {
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item { Tarjeta("1. LazyColumn", "Contenedor principal con scroll vertical.", Color(0xFFE3F2FD)) {
            Text("Elemento con scroll vertical")
        } }
        item { Tarjeta("2. LazyRow", "Scroll horizontal para elementos.", Color(0xFFFCE4EC)) {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(4) { i -> Box(Modifier.size(60.dp, 40.dp).background(Color.White, RoundedCornerShape(8.dp)), contentAlignment = Alignment.Center) { Text("Item $i") } }
            }
        } }
        item { Tarjeta("3. Grid", "Distribución en columnas y filas.", Color(0xFFE8F5E9)) {
            Row { repeat(3) { i -> Box(Modifier.size(40.dp).background(Color(0xFFA5D6A7)).padding(4.dp)) { Text("G-$i") }; Spacer(Modifier.width(4.dp)) } }
        } }
        item { Tarjeta("4. ConstraintLayout", "Organización basada en restricciones.", Color(0xFFFFF3E0)) { Text("Diseño flexible.") } }
        item { Tarjeta("5. Scaffold", "Estructura base con TopBar.", Color(0xFFF3E5F5)) { Text("Esqueleto de pantalla") } }
        item { Tarjeta("6. Surface", "Superficie con elevación.", Color(0xFFE0F2F1)) { Surface(shadowElevation = 4.dp) { Text("Superficie", Modifier.padding(8.dp)) } } }
        item { Tarjeta("7. Chip", "Filtro compacto.", Color(0xFFFFFDE7)) { SuggestionChip(onClick = {}, label = { Text("Chip") }) } }
        item { Tarjeta("8. BackdropScaffold", "Contenedor de dos capas.", Color(0xFFEFEBE9)) { Text("Capa superior deslizable") } }
        item { Tarjeta("9. FlowRow", "Salto de línea automático.", Color(0xFFE8EAF6)) { Text("Acomodo fluido") } }
        item { Tarjeta("10. FlowColumn", "Acomodo vertical fluido.", Color(0xFFFBE9E7)) { Text("Salto en columnas") } }
    }
}

@Composable
fun ListaControles(padding: PaddingValues) {
    var checkState by remember { mutableStateOf(true) }
    var sliderValue by remember { mutableStateOf(0.5f) }
    var switchState by remember { mutableStateOf(true) }

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item { Tarjeta("1. AlertDialog", "Diálogo de alerta.", Color(0xFFE1F5FE)) { Text("¿Confirmar acción?", fontWeight = FontWeight.Bold) } }
        item { Tarjeta("2. Card", "Contenedor Card básico.", Color(0xFFF3E5F5)) { Text("Soy una tarjeta") } }
        item { Tarjeta("3. Checkbox", "Opción seleccionada.", Color(0xFFE8F5E9)) { Checkbox(checked = checkState, onCheckedChange = {checkState = it}) } }
        item { Tarjeta("4. FloatingActionButton", "Botón flotante.", Color(0xFFFFF3E0)) { Button(onClick = {}) { Text("+") } } }
        item { Tarjeta("5. Icon", "Icono decorativo.", Color(0xFFFFEBEE)) { Text("⭐", fontSize = 24.sp) } }
        item {
            Tarjeta("6. Image", "Muestra imágenes.", Color(0xFFE0F2F1)) {
                Image(
                    // painterResource carga la imagen por defecto del proyecto
                    painter = painterResource(id = R.drawable.image),
                    contentDescription = "Icono de Android por defecto",
                    // Le damos tamaño y un fondo circular para que resalte
                    modifier = Modifier
                        .size(60.dp)
                        .background(Color(0xFFE0F7FA), CircleShape)
                )
            }
        }
        item { Tarjeta("7. ProgressBar", "Indicador de carga.", Color(0xFFE0F7FA)) { CircularProgressIndicator(modifier = Modifier.size(30.dp)) } }
        item { Tarjeta("8. RadioButton", "Selección única.", Color(0xFFFFF9C4)) { RadioButton(selected = true, onClick = {}) } }
        item { Tarjeta("9. Slider", "Control de rango.", Color(0xFFF3E5F5)) { Slider(value = sliderValue, onValueChange = {sliderValue = it}) } }
        item { Tarjeta("10. Spacer", "Espacio entre elementos.", Color(0xFFECEFF1)) { Text("Texto ... Spacer ... Texto") } }
        item { Tarjeta("11. Switch", "Interruptor ON/OFF.", Color(0xFFFBE9E7)) { Switch(checked = switchState, onCheckedChange = {switchState = it}) } }
        item { Tarjeta("12. TopAppBar", "Barra superior de App.", Color(0xFFE3F2FD)) { Text("Ejemplo de App Bar") } }
    }
}

@Composable
fun Tarjeta(titulo: String, desc: String, color: Color, contenido: @Composable () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = color)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(titulo, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Text(desc, fontSize = 13.sp, color = Color.DarkGray)
            Spacer(modifier = Modifier.height(12.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White.copy(alpha = 0.6f), RoundedCornerShape(8.dp))
                    .padding(12.dp),
                contentAlignment = Alignment.Center
            ) {
                contenido()
            }
        }
    }
}