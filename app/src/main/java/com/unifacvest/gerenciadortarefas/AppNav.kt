package com.unifacvest.gerenciadortarefas

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.unifacvest.gerenciadortarefas.ui.screens.TelaLogin
import com.unifacvest.gerenciadortarefas.ui.screens.TelaTarefas
import com.unifacvest.gerenciadortarefas.ui.theme.TemaChiclete
import com.unifacvest.gerenciadortarefas.viewmodel.TarefaViewModel
import com.unifacvest.gerenciadortarefas.viewmodel.TarefaViewModelFactory

@Composable
fun AppNav(container: AppContainer) {
    val navController = rememberNavController()
    
    // Pegando o banco de dados e DAO em português
    val dao = container.banco.tarefaDao()
    
    val vm: TarefaViewModel = viewModel(factory = TarefaViewModelFactory(dao))

    TemaChiclete {
        NavHost(navController = navController, startDestination = "login") {
            composable("login") {
                TelaLogin(aoSucesso = {
                    navController.navigate("tarefas") {
                        popUpTo("login") { inclusive = true }
                    }
                })
            }

            composable("tarefas") {
                TelaTarefas(
                    viewModel = vm,
                    aoSair = {
                        navController.navigate("login") {
                            popUpTo("tarefas") { inclusive = true }
                        }
                    }
                )
            }
        }
    }
}
