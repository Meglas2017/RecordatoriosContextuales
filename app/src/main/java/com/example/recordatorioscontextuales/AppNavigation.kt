package com.example.recordatorioscontextuales


import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateListOf
import com.example.recordatorioscontextuales.screens.ReminderListScreen
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.navigation.NavType
import com.example.recordatorioscontextuales.screens.ReminderDetailScreen
import com.example.recordatorioscontextuales.screens.ReminderFormScreen
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

@Composable
fun AppNavigation(){
    val navController = rememberNavController()

    val recordatorios = remember {
        mutableStateListOf<Recordatorio>().apply{
            addAll(ReminderData.recordatorios)
        }
    }

    NavHost(
        navController = navController,
        startDestination = "listado"
    ){
        composable("listado"){
            ReminderListScreen(
                recordatorios = recordatorios,
                onCreateClick = {
                    navController.navigate("crear")
                },
                onReminderClick = { id ->
                    navController.navigate("detalle/$id")
                }
            )
        }

        composable("crear"){

            var titulo by remember { mutableStateOf("")}
            var descripcion by remember {mutableStateOf("")}
            var categoria by remember {mutableStateOf<Categoria?>(null)}
            var prioridad by remember {mutableStateOf<Prioridad?>(null)}

            ReminderFormScreen(
                titulo = titulo,
                descripcion = descripcion,
                categoria = categoria,
                prioridad = prioridad,

                onTituloChange = {titulo = it},
                onDescripcionChange = {descripcion=it},
                onCategoriaChange = {categoria=it},
                onPrioridadChange = {prioridad=it},

                onGuardar = {
                    val tituloLimpio = titulo.trim()

                    val tituloValido = tituloLimpio.length>=4
                    val descripcionValida = descripcion.length<=200
                    val categoriaValida =
                        categoria != null && Categoria.opciones.contains(categoria)
                    val prioridadValida =
                        prioridad != null && Prioridad.opciones.contains(prioridad)
                    if(
                        tituloValido &&
                        descripcionValida &&
                        categoriaValida &&
                        prioridadValida
                    ){
                        val nuevoRecordatorio = Recordatorio(
                            id = (recordatorios.maxOfOrNull {it.id} ?: 0) + 1,
                            titulo = tituloLimpio,
                            descripcion = descripcion.trim(),
                            categoria = categoria!!,
                            prioridad = prioridad!!,
                            estado = EstadoRecordatorio.Pendiente
                        )

                        recordatorios.add(nuevoRecordatorio)
                        navController.popBackStack()
                    }
                },

                onCancelar = {
                    navController.popBackStack()
                },

                puedeGuardar = titulo.isNotBlank() &&
                        categoria != null &&
                        prioridad != null,
            )
        }

        composable(
            route  = "detalle/{id}",
            arguments = listOf(
                navArgument("id"){
                    type = NavType.IntType
                }
            )
        ){backStackEntry ->
            val id = backStackEntry.arguments?.getInt("id") ?: -1

            val recordatorio = recordatorios.firstOrNull {
                it.id == id
            }

            if (recordatorio != null){
                ReminderDetailScreen(
                    recordatorio = recordatorio,
                    onVolver = {
                        navController.popBackStack()
                    }
                )
            } else {
                Text("No se encuentra el recordatorio")
            }

        }
    }
}