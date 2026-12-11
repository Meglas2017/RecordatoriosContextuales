package com.example.recordatorioscontextuales.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.recordatorioscontextuales.EstadoRecordatorio
import com.example.recordatorioscontextuales.Prioridad
import com.example.recordatorioscontextuales.Recordatorio
import com.example.recordatorioscontextuales.ReminderData
import components.UiStateContent

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReminderListScreen(
    recordatorios: List<Recordatorio>,
    onCreateClick: () -> Unit,
    onReminderClick: (Int) -> Unit
) {
    val pendientes = recordatorios.count {
        it.estado == EstadoRecordatorio.Pendiente
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Mis recordatorios")
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onCreateClick
            ) {
                Text(
                    text = "+",
                    fontSize = 24.sp
                )
            }
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 20.dp, vertical = 12.dp)
        ) {
            Text(
                text = "Organiza tus tareas",
                fontSize = 15.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(18.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                ResumenCard(
                    titulo = "Total",
                    cantidad = recordatorios.size.toString(),
                    modifier = Modifier.weight(1f)
                )

                ResumenCard(
                    titulo = "Pendientes",
                    cantidad = pendientes.toString(),
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(22.dp))

            Text(
                text = "Lista de tareas",
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.height(12.dp))

            if (recordatorios.isEmpty()) {
                UiStateContent(
                    estaVacio = true,
                    modifier = Modifier.weight(1f)
                )
            } else {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentPadding = PaddingValues(bottom = 80.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(
                        items = recordatorios,
                        key = { it.id }
                    ) { recordatorio ->
                        RecordatorioCard(
                            recordatorio = recordatorio,
                            onClick = {
                                onReminderClick(recordatorio.id)
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ResumenCard(
    titulo: String,
    cantidad: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = titulo,
                fontSize = 14.sp,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = cantidad,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
fun RecordatorioCard(
    recordatorio: Recordatorio,
    onClick: (() -> Unit)? = null
) {
    val estilo = ReminderData.estiloCategoria[recordatorio.categoria]
    val colorCategoria = estilo?.second
        ?: MaterialTheme.colorScheme.primary

    val colorPrioridad = when (recordatorio.prioridad) {
        Prioridad.Baja -> Color(0xFF388E3C)
        Prioridad.Media -> Color(0xFFF57C00)
        Prioridad.Alta -> Color(0xFFD32F2F)
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(enabled = onClick != null) {
                onClick?.invoke()
            },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = recordatorio.titulo,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = recordatorio.descripcion,
                fontSize = 14.sp,
                color = Color.DarkGray
            )

            Spacer(modifier = Modifier.height(14.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Etiqueta(
                    texto = estilo?.first
                        ?: recordatorio.categoria.etiqueta,
                    color = colorCategoria
                )

                Etiqueta(
                    texto = recordatorio.prioridad.etiqueta,
                    color = colorPrioridad
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Estado: ${recordatorio.estado.etiqueta}",
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
                color = when (recordatorio.estado) {
                    EstadoRecordatorio.Pendiente ->
                        Color(0xFFB26A00)
                    EstadoRecordatorio.EnCurso ->
                        Color(0xFF2457A7)
                    EstadoRecordatorio.Completado ->
                        Color(0xFF388E3C)
                }
            )

            recordatorio.ubicacion?.let { ubicacion ->
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Ubicacion: ${ubicacion.descripcion ?: ""}",
                    fontSize = 13.sp,
                    color = Color.Gray
                )
            }
        }
    }
}

@Composable
fun Etiqueta(
    texto: String,
    color: Color
) {
    Surface(
        shape = RoundedCornerShape(8.dp),
        color = color.copy(alpha = 0.15f)
    ) {
        Text(
            text = texto,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium,
            color = color
        )
    }
}
