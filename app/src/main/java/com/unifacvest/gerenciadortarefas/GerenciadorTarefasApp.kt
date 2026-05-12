package com.unifacvest.gerenciadortarefas

import android.app.Application

class GerenciadorTarefasApp : Application() {
    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}
