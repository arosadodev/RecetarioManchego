package com.example.recetariomanchego.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recetariomanchego.data.Ajustes
import com.example.recetariomanchego.data.AjustesRepositorio
import com.example.recetariomanchego.data.CriterioOrden
import com.example.recetariomanchego.data.Dificultad
import com.example.recetariomanchego.data.ModoTema
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class AjustesViewModel(private val repositorio: AjustesRepositorio) : ViewModel() {
    val ajustes: StateFlow<Ajustes?> = repositorio.ajustes.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = null
    )
    fun cambiarModoTema(modo: ModoTema) {
        viewModelScope.launch { repositorio.guardarModoTema(modo) }
    }
    fun cambiarColoresDinamicos(activados: Boolean) {
        viewModelScope.launch { repositorio.guardarColoresDinamicos(activados) }
    }
    fun cambiarOrden(orden: CriterioOrden) {
        viewModelScope.launch { repositorio.guardarOrden(orden) }
    }
    fun cambiarDificultad(dificultad: Dificultad?) {
        viewModelScope.launch { repositorio.guardarDificultad(dificultad) }
    }
}