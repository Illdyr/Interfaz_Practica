package com.example.interfaz_practica.ui.theme.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.example.interfaz_practica.ui.theme.AmarilloPrincipal
import com.example.interfaz_practica.ui.theme.NegroPrincipal
import com.example.interfaz_practica.ui.theme.NegroSuave
import com.example.interfaz_practica.ui.theme.components.FoodForm
import com.example.interfaz_practica.ui.theme.model.Platillo

@Composable
fun RestaurantScreen(innerPadding: PaddingValues) {
    var nombreComida by remember { mutableStateOf("") }
    var precioComida by remember { mutableStateOf("") }
    var descripcionComida by remember { mutableStateOf("") }
    var mensajePublicado by remember {
        mutableStateOf("Aquí aparecerán los mensajes de la aplicación.")
    }
    var imagenUri by remember { mutableStateOf<Uri?>(null) }
    var mostrarLista by remember { mutableStateOf(false) }

    val platillosAgregados = remember { mutableStateListOf<Platillo>() }
    val scrollState = rememberScrollState()

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        imagenUri = uri
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(innerPadding)
            .verticalScroll(scrollState)
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = "Publicar comida",
            style = MaterialTheme.typography.headlineLarge,
            color = AmarilloPrincipal
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (imagenUri != null) {
            Image(
                painter = rememberAsyncImagePainter(imagenUri),
                contentDescription = "Imagen seleccionada desde la galería",
                modifier = Modifier
                    .size(180.dp)
                    .clip(RoundedCornerShape(16.dp)),
                contentScale = ContentScale.Crop
            )
        } else {
            Card(
                modifier = Modifier.size(180.dp),
                colors = CardDefaults.cardColors(containerColor = NegroSuave)
            ) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = "Sin imagen",
                        color = MaterialTheme.colorScheme.onSurface,
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        FoodForm(
            nombreComida = nombreComida,
            onNombreChange = { nombreComida = it },
            precioComida = precioComida,
            onPrecioChange = { precioComida = it },
            descripcionComida = descripcionComida,
            onDescripcionChange = { descripcionComida = it },
            onSeleccionarImagenClick = {
                launcher.launch("image/*")
            },
            onPublicarClick = {
                if (
                    nombreComida.isNotBlank() &&
                    precioComida.isNotBlank() &&
                    descripcionComida.isNotBlank() &&
                    imagenUri != null
                ) {
                    platillosAgregados.add(
                        Platillo(
                            nombre = nombreComida,
                            precio = precioComida,
                            descripcion = descripcionComida,
                            imagenUri = imagenUri
                        )
                    )

                    mensajePublicado = "Platillo agregado correctamente."

                    nombreComida = ""
                    precioComida = ""
                    descripcionComida = ""
                    imagenUri = null
                } else {
                    mensajePublicado = "Completa todos los campos y selecciona una imagen."
                }
            }
        )

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = { mostrarLista = !mostrarLista },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = AmarilloPrincipal,
                contentColor = NegroPrincipal
            ),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(
                text = if (mostrarLista) {
                    "Ocultar platillos agregados"
                } else {
                    "Ver platillos agregados (${platillosAgregados.size})"
                },
                style = MaterialTheme.typography.labelLarge
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = NegroSuave),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
        ) {
            Text(
                text = mensajePublicado,
                modifier = Modifier.padding(16.dp),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
        }

        if (mostrarLista) {
            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Platillos agregados",
                style = MaterialTheme.typography.headlineLarge,
                color = AmarilloPrincipal
            )

            Spacer(modifier = Modifier.height(12.dp))

            if (platillosAgregados.isEmpty()) {
                Text(
                    text = "Todavía no has agregado platillos.",
                    color = MaterialTheme.colorScheme.onBackground,
                    style = MaterialTheme.typography.bodyLarge
                )
            } else {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    platillosAgregados.forEach { platillo ->
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = NegroSuave),
                            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                if (platillo.imagenUri != null) {
                                    Image(
                                        painter = rememberAsyncImagePainter(platillo.imagenUri),
                                        contentDescription = "Imagen del platillo",
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(160.dp)
                                            .clip(RoundedCornerShape(12.dp)),
                                        contentScale = ContentScale.Crop
                                    )

                                    Spacer(modifier = Modifier.height(10.dp))
                                }

                                Text(
                                    text = platillo.nombre,
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = AmarilloPrincipal
                                )

                                Spacer(modifier = Modifier.height(4.dp))

                                Text(
                                    text = "Precio: C$ ${platillo.precio}",
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = MaterialTheme.colorScheme.onSurface
                                )

                                Spacer(modifier = Modifier.height(4.dp))

                                Text(
                                    text = "Descripción: ${platillo.descripcion}",
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))
    }
}