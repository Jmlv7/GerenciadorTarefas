package com.unifacvest.gerenciadortarefas.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface TarefaDao {
    @Query("SELECT * FROM tarefas ORDER BY criadoEm DESC")
    fun listarTodas(): Flow<List<TarefaEntidade>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun salvar(tarefa: TarefaEntidade)

    @Delete
    suspend fun excluir(tarefa: TarefaEntidade)
}
