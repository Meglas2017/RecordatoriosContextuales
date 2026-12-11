package com.example.recordatorioscontextuales.screens


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.dp
import com.example.recordatorioscontextuales.Categoria
import com.example.recordatorioscontextuales.Prioridad
import components.CampoDescripcion
import components.CampoTitulo
import components.SelectorCategoria
import components.SelectorPrioridad

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReminderFormScreen(
    titulo: String,
    descripcion: String,
    categoria: Categoria?,
    prioridad: Prioridad?,
    onTituloChange: (String) -> Unit,
    onDescripcionChange: (String) -> Unit,
    onCategoriaChange: (Categoria) -> Unit,
    onPrioridadChange: (Prioridad) -> Unit,
    onGuardar: () -> Unit,
    onCancelar: () -> Unit,
    puedeGuardar: Boolean = true,
    guardando: Boolean = false
){

    //Validaciones
    val tituloValido = titulo.trim().length >= 4
    val descripcionValida = descripcion.length <= 200
    val categoriaValida =
        categoria != null && Categoria.opciones.contains(categoria)
    val prioridadValida =
        prioridad != null && Prioridad.opciones.contains(prioridad)

    val formularioValido =
        tituloValido &&
                descripcionValida &&
                categoriaValida &&
                prioridadValida &&
                puedeGuardar

    //Mensajes de errores
    val errorTitulo = when {
        titulo.isBlank() -> "El titulo es obligatorio"
        !tituloValido -> "El titulo debe tener al menos 4 caracteres"
        else -> null
    }

    val errorDescripcion =
        if (!descripcionValida){
            "La descripcion debe tener menos de 200 caracteres"
        } else {
            null

        }

    val errorCategoria =
        if (!categoriaValida) "Selecciona una categoria" else null

    val errorPrioridad =
        if (!prioridadValida) "Selecciona una prioridad" else null







    Scaffold(
        topBar = {
            TopAppBar(
                title =  {
                    Text("Nuevo recordatorio")
                },
                navigationIcon = {
                    TextButton(
                        onClick = onCancelar,
                        enabled = !guardando
                    ) {
                        Text("Volver")
                    }
                }
            )
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            CampoTitulo(
                value = titulo,
                onValueChange = onTituloChange,
                errorMessage = errorTitulo
            )

            CampoDescripcion(
                value = descripcion,
                onValueChange = { nuevoTexto ->
                    if (nuevoTexto.length <= 200){
                        onDescripcionChange(nuevoTexto)
                    }
                },
                errorMessage = errorDescripcion
            )

            SelectorCategoria(
                categoria = categoria,
                onCategoriaChange = onCategoriaChange,
                errorMessage = errorCategoria
            )

            SelectorPrioridad(
                prioridad = prioridad,
                onPrioridadChange = onPrioridadChange,
                errorMessage = errorPrioridad
            )



            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                TextButton(
                    onClick = onCancelar,
                    modifier = Modifier.weight(1f),
                    enabled = !guardando
                ) {
                    Text("Cancelar")
                }

                Button(
                    onClick = onGuardar,
                    modifier = Modifier.weight(1f),
                    enabled = formularioValido && !guardando
                ) {
                    Text(
                        if (guardando) "Guardando..."
                        else "Guardar"
                    )
                }
            }
        }
    }
}