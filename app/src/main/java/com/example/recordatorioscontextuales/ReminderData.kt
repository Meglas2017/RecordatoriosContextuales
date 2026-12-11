package com.example.recordatorioscontextuales

import androidx.compose.ui.graphics.Color
import java.time.LocalDateTime
import kotlin.math.sin

object ReminderData{

    val recordatorios: List<Recordatorio> = listOf(
        Recordatorio(
            id = 1,
            titulo = "Entregar informe",
            descripcion = "Finalizar y enviar el informe semanal",
            categoria = Categoria.Trabajo,
            prioridad = Prioridad.Alta,
            estado = EstadoRecordatorio.Pendiente,
            fechaVencimiento = LocalDateTime.now().plusDays(1),
            sincronizado = false

        ),
        Recordatorio(
            id = 2,
            titulo = "Ir al gimnasio",
            descripcion = "Realizar la rutins de entrenamiento",
            categoria = Categoria.Personal,
            prioridad = Prioridad.Media,
            estado = EstadoRecordatorio.EnCurso,

        ),
        Recordatorio(
            id = 3,
            titulo = "Solicitar turno medico",
            descripcion = "Consultar disponibilidad de turnos",
            categoria = Categoria.Salud,
            prioridad = Prioridad.Alta,
            estado = EstadoRecordatorio.Pendiente,
            ubicacion = Ubicacion(
                latitud = -25.8241,
                longitud = -65.2225,
                descripcion = "Centro medico"
            ),
            aviso = LocalDateTime.now().plusDays(2),

            ),
        Recordatorio(
            id = 4,
            titulo = "Estudiar Kotlin",
            descripcion = "Repasar data classes y colecciones",
            categoria = Categoria.Estudios,
            prioridad = Prioridad.Baja,
            estado = EstadoRecordatorio.Completado,
            sincronizado = true
            ),
        Recordatorio(
            id = 5,
            titulo = "Reunion de equipo",
            descripcion = "Revisar el avance del proyecto",
            categoria = Categoria.Trabajo,
            prioridad = Prioridad.Media,
            estado = EstadoRecordatorio.Pendiente,
            fechaVencimiento = LocalDateTime.now().plusDays(3),
        ),
    )

    val categorias : Set<Categoria> = recordatorios.map{it.categoria}.toSet()

    //map: asocia cada categoria con una etiqueta y un color
    val estiloCategoria: Map<Categoria, Pair<String, Color>> = mapOf(
        Categoria.Personal to ("Personal" to Color(0xFF197602)),
        Categoria.Trabajo to ("Trabajo" to Color(0xFF7B1FA2)),
        Categoria.Salud to ("Salud" to Color(0xFF00897B)),
        Categoria.Estudios to ("Estudios" to Color(0xFFEF6C00)),
    )

    //filtra por estado
    fun porEstado(
        estado: EstadoRecordatorio): List<Recordatorio>{
            return recordatorios.filter { it.estado == estado}
        }

    //filtra por prioridad
    fun porPrioridad(
        prioridad: Prioridad): List<Recordatorio>{
        return recordatorios.filter {it.prioridad == prioridad}
    }
    //devuelve unicamente los recordatorios pendientes
    fun pendientes(): List<Recordatorio>{
        return porEstado(EstadoRecordatorio.Pendiente)
    }
}
