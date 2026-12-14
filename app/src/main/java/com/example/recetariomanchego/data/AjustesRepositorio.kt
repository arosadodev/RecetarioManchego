package com.example.recetariomanchego.data

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import java.io.IOException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map

class AjustesRepositorio(private val dataStore: DataStore<Preferences>) {

    private companion object {
        val MODO_TEMA = stringPreferencesKey("modo_tema")
        val COLORES_DINAMICOS = booleanPreferencesKey("colores_dinamicos")
        val ORDEN = stringPreferencesKey("orden")
        val DIFICULTAD = stringPreferencesKey("dificultad")
        val porDefecto = Ajustes()
    }

    val ajustes: Flow<Ajustes> = dataStore.data
        .catch { error ->
            if (error is IOException) emit(emptyPreferences()) else throw error
        }
        .map { preferencias ->
            Ajustes(
                modoTema = ModoTema.entries.firstOrNull { it.name == preferencias[MODO_TEMA] }
                    ?: porDefecto.modoTema,
                coloresDinamicos = preferencias[COLORES_DINAMICOS]
                    ?: porDefecto.coloresDinamicos,
                orden = CriterioOrden.entries.firstOrNull { it.name == preferencias[ORDEN] }
                    ?: porDefecto.orden,
                dificultad = Dificultad.entries.firstOrNull { it.name == preferencias[DIFICULTAD] }
            )
        }

    suspend fun guardarModoTema(modo: ModoTema) {
        dataStore.edit { it[MODO_TEMA] = modo.name }
    }

    suspend fun guardarColoresDinamicos(activados: Boolean) {
        dataStore.edit { it[COLORES_DINAMICOS] = activados }
    }

    suspend fun guardarOrden(orden: CriterioOrden) {
        dataStore.edit { it[ORDEN] = orden.name }
    }

    suspend fun guardarDificultad(dificultad: Dificultad?) {
        dataStore.edit { preferencias ->
            preferencias.remove(DIFICULTAD)
            if (dificultad != null) {
                preferencias[DIFICULTAD] = dificultad.name
            }
        }
    }
}