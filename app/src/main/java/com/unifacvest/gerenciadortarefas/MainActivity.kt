package com.unifacvest.gerenciadortarefas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Surface

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val app = applicationContext as? GerenciadorTarefasApp
        val container = app?.container ?: AppContainer(applicationContext)

        setContent {
            Surface {
                AppNav(container = container)
            }
        }
    }
}
