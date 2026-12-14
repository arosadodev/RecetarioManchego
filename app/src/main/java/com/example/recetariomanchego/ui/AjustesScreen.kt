package com.example.recetariomanchego.ui

import android.os.Build
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.example.recetariomanchego.R
import com.example.recetariomanchego.data.Ajustes
import com.example.recetariomanchego.data.CriterioOrden
import com.example.recetariomanchego.data.ModoTema

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AjustesScreen(
    ajustes: Ajustes,
    onCambiarModoTema: (ModoTema) -> Unit,
    onCambiarColoresDinamicos: (Boolean) -> Unit,
    onCambiarOrden: (CriterioOrden) -> Unit,
    onVolver: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.titulo_ajustes)) },
                navigationIcon = {
                    IconButton(onClick = onVolver) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.volver)
                        )
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            TituloAjuste(stringResource(R.string.ajuste_tema))
            ModoTema.entries.forEach { modo ->
                OpcionRadio(
                    texto = stringResource(modo.etiquetaRes),
                    seleccionada = ajustes.modoTema == modo,
                    onSeleccionar = { onCambiarModoTema(modo) }
                )
            }

            // Los colores dinámicos solo existen a partir de Android 12
            val coloresDisponibles = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    TituloAjuste(stringResource(R.string.ajuste_colores_dinamicos))
                    Text(
                        text = stringResource(R.string.colores_dinamicos_ayuda),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Switch(
                    checked = ajustes.coloresDinamicos,
                    onCheckedChange = onCambiarColoresDinamicos,
                    enabled = coloresDisponibles
                )
            }

            TituloAjuste(
                texto = stringResource(R.string.ajuste_orden),
                modifier = Modifier.padding(top = 16.dp)
            )
            CriterioOrden.entries.forEach { criterio ->
                OpcionRadio(
                    texto = stringResource(criterio.etiquetaRes),
                    seleccionada = ajustes.orden == criterio,
                    onSeleccionar = { onCambiarOrden(criterio) }
                )
            }
        }
    }
}

@Composable
private fun TituloAjuste(texto: String, modifier: Modifier = Modifier) {
    Text(
        text = texto,
        style = MaterialTheme.typography.titleMedium,
        modifier = modifier
    )
}

@Composable
private fun OpcionRadio(
    texto: String,
    seleccionada: Boolean,
    onSeleccionar: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .selectable(
                selected = seleccionada,
                onClick = onSeleccionar,
                role = Role.RadioButton
            )
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(selected = seleccionada, onClick = null)
        Spacer(modifier = Modifier.width(8.dp))
        Text(text = texto, style = MaterialTheme.typography.bodyLarge)
    }
}