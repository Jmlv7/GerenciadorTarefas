package com.unifacvest.gerenciadortarefas.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tarefas")
data class TarefaEntidade(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val titulo: String,
    val descricao: String,
    val status: String,
    val prioridade: String = "Média", // Extra: Prioridade
    val criadoEm: Long = System.currentTimeMillis()
)

object StatusTarefa {
    const val ANDAMENTO = "Tarefa em andamento"
    const val FINALIZADA = "Tarefa finalizada"
    const val FALHA = "Falha da tarefa"
    
    val lista = listOf(ANDAMENTO, FINALIZADA, FALHA)
}

object PrioridadeTarefa {
    const val ALTA = "Alta"
    const val MEDIA = "Média"
    const val BAIXA = "Baixa"
    
    val lista = listOf(ALTA, MEDIA, BAIXA)
}
