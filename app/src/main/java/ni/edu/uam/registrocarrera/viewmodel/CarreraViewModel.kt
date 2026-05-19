package ni.edu.uam.registrocarrera.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import ni.edu.uam.registrocarrera.data.model.Carrera
import ni.edu.uam.registrocarrera.data.remote.RetrofitCliente

sealed class UiState {
    object Loading : UiState()
    data class Success(
        val allData: List<Carrera>,
        val filteredData: List<Carrera>
    ) : UiState()
    data class Error(val message: String) : UiState()
}

class CarreraViewModel : ViewModel() {

    private val _uiState = MutableStateFlow<UiState>(UiState.Loading)
    val uiState = _uiState.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    private val _selectedCategory = MutableStateFlow("Todas")
    val selectedCategory = _selectedCategory.asStateFlow()

    private var originalList: List<Carrera> = emptyList()

    init {
        obtenerCarreras()
    }

    fun obtenerCarreras() {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            try {
                Log.d("CarreraViewModel", "Llamando a la API...")
                val lista = RetrofitCliente.api.listar()
                originalList = lista
                Log.d("CarreraViewModel", "Lista recibida: ${lista.size} elementos")
                applyFilters()
            } catch (e: Exception) {
                Log.e("CarreraViewModel", "Error al obtener carreras", e)
                _uiState.value = UiState.Error(e.message ?: "Error de conexión")
            }
        }
    }

    fun onSearchQueryChanged(query: String) {
        _searchQuery.value = query
        applyFilters()
    }

    fun onCategorySelected(category: String) {
        _selectedCategory.value = category
        applyFilters()
    }

    private fun applyFilters() {
        val query = _searchQuery.value.lowercase()
        val category = _selectedCategory.value

        val filtered = originalList.filter { carrera ->
            val matchesSearch = carrera.nombre.lowercase().contains(query) || 
                               carrera.descripcion.lowercase().contains(query)
            val matchesCategory = category == "Todas" || carrera.categoria == category
            matchesSearch && matchesCategory
        }

        _uiState.value = UiState.Success(
            allData = originalList,
            filteredData = filtered
        )
    }

    fun registrarCarrera(carrera: Carrera, onSuccess: () -> Unit) {
        viewModelScope.launch {
            try {
                Log.d("CarreraViewModel", "Enviando carrera al servidor: $carrera")
                RetrofitCliente.api.registrar(carrera)
                obtenerCarreras()
                onSuccess()
            } catch (e: Exception) {
                Log.e("CarreraViewModel", "Error fatal al registrar carrera", e)
            }
        }
    }
}
