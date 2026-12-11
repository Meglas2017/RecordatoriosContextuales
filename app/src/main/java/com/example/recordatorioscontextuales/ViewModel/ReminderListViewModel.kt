package com.example.recordatorioscontextuales.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recordatorioscontextuales.data.ReminderRepository
import ui.state.ReminderListUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ReminderListViewModel: ViewModel() {

    private val _uiState = MutableStateFlow<ReminderListUiState>(
        ReminderListUiState.Cargando
    )

    val uiState = _uiState.asStateFlow()

    init {
        cargarRecordatorios()
    }

    fun cargarRecordatorios(){
        viewModelScope.launch {
            _uiState.value = ReminderListUiState.Cargando

            try {
                val recordatorios =
                    ReminderRepository.obtenerRecordatorios()

                _uiState.value = if (recordatorios.isEmpty()){
                    ReminderListUiState.Vacio
                } else {
                    ReminderListUiState.ConDatos(recordatorios)
                }

            } catch (e: Exception){
                _uiState.value = ReminderListUiState.Error(
                    e.message ?: "Ocurrio un erro al cargar los recordatorios"
                )
            }
        }
    }

    fun reintentar (){
        ReminderRepository.activarErrorSimulado(false)
        cargarRecordatorios()
    }

    fun simularEstadoVacio(){
        ReminderRepository.vaciarRecordatorios()
        cargarRecordatorios()
    }

    fun simularEstadoError(){
        ReminderRepository.activarErrorSimulado(true)
        cargarRecordatorios()
    }

    fun restaurarDatos(){
        ReminderRepository.restaurarRecordatorios()
        cargarRecordatorios()
    }

}