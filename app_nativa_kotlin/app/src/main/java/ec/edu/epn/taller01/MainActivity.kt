package ec.edu.epn.taller01

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import ec.edu.epn.taller01.ui.theme.AppNativaKotlinTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppNativaKotlinTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    MiPrimeraApp()
                }
            }
        }
    }
}

@Composable
fun MiPrimeraApp() {
    val navController = rememberNavController()
    var textoIngresado by remember { mutableStateOf("") }

    NavHost(navController = navController, startDestination = "inicio") {
        composable("inicio") {
            PantallaInicio(
                texto = textoIngresado,
                onTextoChange = { textoIngresado = it },
                onIrSegundaPantalla = { navController.navigate("segunda") }
            )
        }
        composable("segunda") {
            SegundaPantalla(
                texto = textoIngresado,
                onVolver = { navController.popBackStack() }
            )
        }
    }
}

@Composable
fun PantallaInicio(
    texto: String,
    onTextoChange: (String) -> Unit,
    onIrSegundaPantalla: () -> Unit
) {
    var estadoMensaje by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Daniel Díaz",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(text = "Taller 01 - Android Nativo")

        Spacer(modifier = Modifier.height(16.dp))

        Image(
            painter = painterResource(id = R.drawable.foto_epn),
            contentDescription = "Edificio 21 EPN",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(190.dp)
                .clip(RoundedCornerShape(12.dp))
        )

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = texto,
            onValueChange = onTextoChange,
            label = { Text("Escribe un mensaje") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {
                estadoMensaje = if (texto.isBlank()) {
                    "Escribe un mensaje primero"
                } else {
                    "Mensaje guardado"
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Guardar mensaje")
        }

        if (estadoMensaje.isNotEmpty()) {
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = estadoMensaje,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedButton(
            onClick = onIrSegundaPantalla,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Ir a la segunda pantalla")
        }
    }
}

@Composable
fun SegundaPantalla(
    texto: String,
    onVolver: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Segunda Pantalla",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        Image(
            painter = painterResource(id = R.drawable.foto_epn),
            contentDescription = "Edificio 21 EPN",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(190.dp)
                .clip(RoundedCornerShape(12.dp))
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = if (texto.isBlank()) {
                "Bienvenido, Daniel Díaz"
            } else {
                "Mensaje ingresado: $texto"
            },
            fontSize = 16.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(onClick = onVolver) {
            Text("Volver")
        }
    }
}
