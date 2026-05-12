package com.unifacvest.gerenciadortarefas.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [TarefaEntidade::class], version = 1, exportSchema = false)
abstract class BancoDados : RoomDatabase() {
    abstract fun tarefaDao(): TarefaDao

    companion object {
        @Volatile
        private var INSTANCIA: BancoDados? = null

        fun pegarBanco(contexto: Context): BancoDados {
            return INSTANCIA ?: synchronized(this) {
                val instancia = Room.databaseBuilder(
                    contexto.applicationContext,
                    BancoDados::class.java,
                    "tarefas_v2.db"
                ).build()
                INSTANCIA = instancia
                instancia
            }
        }
    }
}
