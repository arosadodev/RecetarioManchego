package com.example.recetariomanchego.data

import androidx.annotation.StringRes
import com.example.recetariomanchego.R

enum class ModoTema(@param:StringRes val etiquetaRes: Int) {
    SISTEMA(R.string.tema_sistema),
    CLARO(R.string.tema_claro),
    OSCURO(R.string.tema_oscuro)
}
enum class CriterioOrden(@param:StringRes val etiquetaRes: Int) {
    NOMBRE(R.string.orden_nombre),
    TIEMPO(R.string.orden_tiempo)
}
data class Ajustes(
    val modoTema: ModoTema = ModoTema.SISTEMA,
    val coloresDinamicos: Boolean = true,
    val orden: CriterioOrden = CriterioOrden.NOMBRE,
    val dificultad: Dificultad? = null
)