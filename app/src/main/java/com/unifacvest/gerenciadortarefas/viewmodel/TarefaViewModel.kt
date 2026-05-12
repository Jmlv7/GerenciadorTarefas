package com.unifacvest.gerenciadortarefas.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.unifacvest.gerenciadortarefas.data.TarefaDao
import com.unifacvest.gerenciadortarefas.data.TarefaEntidade
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TarefaViewModel(private val dao: TarefaDao) : ViewModel() {
    private val _filtroStatus = MutableStateFlow<String?>(null)
    val filtroStatus: StateFlow<String?> = _filtroStatus

    val tarefas: StateFlow<List<TarefaEntidade>> = combine(
        dao.listarTodas(),
        _filtroStatus
    ) { lista, filtro ->
        if (filtro == null) lista else lista.filter { it.status == filtro }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun definirFiltro(status: String?) {
        _filtroStatus.value = status
    }

    fun salvar(id: Long = 0, titulo: String, descricao: String, status: String, prioridade: String) {
        viewModelScope.launch {
            dao.salvar(TarefaEntidade(id, titulo, descricao, status, prioridade))
        }
    }

    fun excluir(tarefa: TarefaEntidade) {
        viewModelScope.launch {
            dao.excluir(tarefa)
        }
    }
}

class TarefaViewModelFactory(private val dao: TarefaDao) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return TarefaViewModel(dao) as T
    }
}
