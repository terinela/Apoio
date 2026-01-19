package com.example.apoio.model


import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.apoio.repository.AddressRepository
import kotlinx.coroutines.launch

class FormViewModel : ViewModel() {

    private val repository = AddressRepository()

    var address by mutableStateOf<AddressResponse?>(null)
        private set

    fun buscarCep(cep: String) {
        viewModelScope.launch {
            address = repository.getAddress(cep)
        }
    }
}