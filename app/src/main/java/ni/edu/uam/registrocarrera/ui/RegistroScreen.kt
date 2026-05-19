package ni.edu.uam.registrocarrera.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ni.edu.uam.registrocarrera.data.model.Carrera
import ni.edu.uam.registrocarrera.ui.theme.BackgroundLight
import ni.edu.uam.registrocarrera.ui.theme.PrimaryBlue
import ni.edu.uam.registrocarrera.viewmodel.CarreraViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegistroScreen(viewModel: CarreraViewModel, onBack: () -> Unit) {
    var nombre by remember { mutableStateOf("") }
    var descripcion by remember { mutableStateOf("") }
    var costo by remember { mutableStateOf("") }

    Scaffold(
        containerColor = BackgroundLight,
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Nueva Carrera", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            // Header Decorativo
            Surface(
                color = PrimaryBlue.copy(alpha = 0.05f),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.Info, contentDescription = null, tint = PrimaryBlue)
                    Spacer(Modifier.width(12.dp))
                    Text(
                        "Completa los detalles para dar de alta un nuevo programa académico.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = PrimaryBlue
                    )
                }
            }

            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text("Nombre") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = PrimaryBlue)
            )

            OutlinedTextField(
                value = descripcion,
                onValueChange = { descripcion = it },
                label = { Text("Descripción") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                minLines = 3,
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = PrimaryBlue)
            )

            OutlinedTextField(
                value = costo,
                onValueChange = { costo = it },
                label = { Text("Costo (Inversión)") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                prefix = { Text("$ ") },
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = PrimaryBlue)
            )

            Spacer(Modifier.weight(1f))

            Button(
                onClick = {
                    val costoLimpio = costo.replace(Regex("[^0-9.]"), "")
                    val costoDouble = costoLimpio.toDoubleOrNull() ?: 0.0

                    val nuevaCarrera = Carrera(
                        id = 0,
                        nombre = nombre,
                        descripcion = descripcion,
                        costo = costoDouble
                    )
                    viewModel.registrarCarrera(nuevaCarrera) {
                        onBack()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue),
                enabled = nombre.isNotBlank() && costo.isNotBlank()
            ) {
                Text("Publicar Carrera", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }
        }
    }
}
