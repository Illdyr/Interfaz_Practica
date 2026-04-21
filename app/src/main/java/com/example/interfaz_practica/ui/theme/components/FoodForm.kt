package com.example.interfaz_practica.ui.theme.components

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.interfaz_practica.ui.theme.AmarilloPrincipal
import com.example.interfaz_practica.ui.theme.BlancoSuave
import com.example.interfaz_practica.ui.theme.NegroPrincipal

@Composable
fun FoodForm(
    nombreComida: String,
    onNombreChange: (String) -> Unit,
    precioComida: String,
    onPrecioChange: (String) -> Unit,
    descripcionComida: String,
    onDescripcionChange: (String) -> Unit,
    onSeleccionarImagenClick: () -> Unit,
    onPublicarClick: () -> Unit
) {
    OutlinedTextField(
        value = nombreComida,
        onValueChange = onNombreChange,
        label = { Text("Nombre del platillo") },
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = AmarilloPrincipal,
            unfocusedBorderColor = BlancoSuave,
            focusedLabelColor = AmarilloPrincipal,
            unfocusedLabelColor = BlancoSuave,
            focusedTextColor = BlancoSuave,
            unfocusedTextColor = BlancoSuave,
            cursorColor = AmarilloPrincipal
        )
    )

    Spacer(modifier = Modifier.height(12.dp))

    OutlinedTextField(
        value = precioComida,
        onValueChange = onPrecioChange,
        label = { Text("Precio") },
        modifier = Modifier.fillMaxWidth(),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        shape = RoundedCornerShape(12.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = AmarilloPrincipal,
            unfocusedBorderColor = BlancoSuave,
            focusedLabelColor = AmarilloPrincipal,
            unfocusedLabelColor = BlancoSuave,
            focusedTextColor = BlancoSuave,
            unfocusedTextColor = BlancoSuave,
            cursorColor = AmarilloPrincipal
        )
    )

    Spacer(modifier = Modifier.height(12.dp))

    OutlinedTextField(
        value = descripcionComida,
        onValueChange = onDescripcionChange,
        label = { Text("Descripción") },
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = AmarilloPrincipal,
            unfocusedBorderColor = BlancoSuave,
            focusedLabelColor = AmarilloPrincipal,
            unfocusedLabelColor = BlancoSuave,
            focusedTextColor = BlancoSuave,
            unfocusedTextColor = BlancoSuave,
            cursorColor = AmarilloPrincipal
        )
    )

    Spacer(modifier = Modifier.height(16.dp))

    Button(
        onClick = onSeleccionarImagenClick,
        modifier = Modifier.fillMaxWidth(),
        colors = ButtonDefaults.buttonColors(
            containerColor = AmarilloPrincipal,
            contentColor = NegroPrincipal
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Text(
            text = "Seleccionar imagen de galería",
            style = MaterialTheme.typography.labelLarge
        )
    }

    Spacer(modifier = Modifier.height(12.dp))

    Button(
        onClick = onPublicarClick,
        modifier = Modifier.fillMaxWidth(),
        colors = ButtonDefaults.buttonColors(
            containerColor = AmarilloPrincipal,
            contentColor = NegroPrincipal
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Text(
            text = "Agregar platillo",
            style = MaterialTheme.typography.labelLarge
        )
    }
}