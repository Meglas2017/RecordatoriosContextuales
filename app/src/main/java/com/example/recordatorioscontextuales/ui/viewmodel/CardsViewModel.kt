package com.example.recordatorioscontextuales.ui.viewmodel



import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

// UiState: datos que la pantalla necesita para dibujarse
data class CardsUiState(
    val nombres: List<String> = emptyList()
)

// ViewModel: conserva y actualiza el UiState
class CardsViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(
        CardsUiState(nombres = listOf("Ana", "Luis", "Sofía"))
    )

    val uiState: StateFlow<CardsUiState> = _uiState.asStateFlow()
}