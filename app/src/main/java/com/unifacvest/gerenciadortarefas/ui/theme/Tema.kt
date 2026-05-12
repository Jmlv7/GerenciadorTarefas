package com.unifacvest.gerenciadortarefas.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val EsquemaCores = lightColorScheme(
    primary = RosaChiclete,
    secondary = AzulCeleste,
    background = BrancoNeve,
    surface = BrancoNeve,
    onPrimary = Color.White,
    onSecondary = PretoFundo,
    onBackground = PretoFundo,
    onSurface = PretoFundo,
    error = RosaEscuro
)

@Composable
fun TemaChiclete(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = EsquemaCores,
        content = content
    )
}
