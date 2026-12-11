package com.example.recordatorioscontextuales.data

import com.example.recordatorioscontextuales.Recordatorio
import com.example.recordatorioscontextuales.ReminderData
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

object ReminderRepository {

    private val _recordatorios = MutableStateFlow(
        ReminderData.recordatorios.toList()
    )

    val recordatorios: StateFlow<List<Recordatorio>> =
        _recordatorios.asStateFlow()

    private var simularError = false

    suspend fun obtenerRecordatorios(): List<Recordatorio> {
        delay(1000)
        if (simularError) {
            throw Exception("Error al obtener recordatorios")
        }
        return _recordatorios.value
    }

    suspend fun guardarRecordatorio(recordatorio: Recordatorio){
        delay(1000)
        if (simularError){
            throw Exception("Error al guardar recordatorio")
        }

        _recordatorios.value =
            _recordatorios.value + recordatorio
    }

    fun activarErrorSimulado (activar: Boolean){
        simularError = activar
    }

    fun vaciarRecordatorios(){
        _recordatorios.value = emptyList()
    }

    fun restaurarRecordatorios(){
        _recordatorios.value = ReminderData.recordatorios.toList()
        simularError = false
    }
}