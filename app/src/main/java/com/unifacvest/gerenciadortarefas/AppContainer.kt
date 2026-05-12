package com.unifacvest.gerenciadortarefas

import android.content.Context
import com.unifacvest.gerenciadortarefas.data.BancoDados

class AppContainer(val context: Context) {
    val banco: BancoDados = BancoDados.pegarBanco(context)
}
