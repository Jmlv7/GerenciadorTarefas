package com.unifacvest.gerenciadortarefas.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.unifacvest.gerenciadortarefas.data.PrioridadeTarefa
import com.unifacvest.gerenciadortarefas.data.StatusTarefa
import com.unifacvest.gerenciadortarefas.data.TarefaEntidade
import com.unifacvest.gerenciadortarefas.ui.theme.*
import com.unifacvest.gerenciadortarefas.viewmodel.TarefaViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TelaTarefas(viewModel: TarefaViewModel, aoSair: () -> Unit) {
    val tarefas by viewModel.tarefas.collectAsState()
    val filtroAtual by viewModel.filtroStatus.collectAsState()
    var mostrarDialogo by remember { mutableStateOf(false) }
    var tarefaParaEditar by remember { mutableStateOf<TarefaEntidade?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Minhas Tarefas", fontWeight = FontWeight.Bold, color = Color.White) },
                actions = {
                    IconButton(onClick = aoSair) {
                        Icon(Icons.AutoMirrored.Filled.ExitToApp, contentDescription = "Sair", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = RosaChiclete)
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { mostrarDialogo = true },
                containerColor = AzulCeleste,
                contentColor = Color.White,
                shape = CircleShape
            ) {
                Icon(Icons.Default.Add, contentDescription = "Nova Tarefa")
            }
        },
        floatingActionButtonPosition = FabPosition.Center
    ) { padding ->
        Column(modifier = Modifier.padding(padding).fillMaxSize()) {
            // Filtros
            Row(
                modifier = Modifier.fillMaxWidth().padding(8.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                StatusTarefa.lista.plus("Todas").reversed().forEach { status ->
                    val nomeCurto = if (status == "Todas") "Todas" else status.split(" ").last()
                    val realStatus = if (status == "Todas") null else status
                    
                    FilterChip(
                        selected = filtroAtual == realStatus,
                        onClick = { viewModel.definirFiltro(realStatus) },
                        label = { Text(nomeCurto, fontSize = 10.sp) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = RosaChiclete,
                            selectedLabelColor = Color.White
                        )
                    )
                }
            }

            if (tarefas.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Nenhuma tarefa encontrada.", color = Color.Gray)
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(tarefas, key = { it.id }) { tarefa ->
                        CardTarefa(
                            tarefa = tarefa,
                            aoExcluir = { viewModel.excluir(tarefa) },
                            aoEditar = { tarefaParaEditar = tarefa },
                            aoMudarStatus = { novo -> viewModel.salvar(tarefa.id, tarefa.titulo, tarefa.descricao, novo, tarefa.prioridade) }
                        )
                    }
                }
            }
        }

        if (mostrarDialogo || tarefaParaEditar != null) {
            DialogoTarefa(
                tarefa = tarefaParaEditar,
                aoFechar = { 
                    mostrarDialogo = false
                    tarefaParaEditar = null
                },
                aoSalvar = { t, d, s, p ->
                    viewModel.salvar(tarefaParaEditar?.id ?: 0, t, d, s, p)
                    mostrarDialogo = false
                    tarefaParaEditar = null
                }
            )
        }
    }
}

@Composable
fun CardTarefa(
    tarefa: TarefaEntidade,
    aoExcluir: () -> Unit,
    aoEditar: () -> Unit,
    aoMudarStatus: (String) -> Unit
) {
    val corStatus = when (tarefa.status) {
        StatusTarefa.FINALIZADA -> Color(0xFF4CAF50)
        StatusTarefa.FALHA -> RosaEscuro
        else -> AzulForte
    }

    val corPrioridade = when (tarefa.prioridade) {
        PrioridadeTarefa.ALTA -> Color.Red
        PrioridadeTarefa.MEDIA -> Color(0xFFFFA000)
        else -> Color.Green
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(modifier = Modifier.size(12.dp).background(corStatus, CircleShape))
                Spacer(modifier = Modifier.width(8.dp))
                Text(tarefa.titulo, fontWeight = FontWeight.Bold, fontSize = 18.sp, modifier = Modifier.weight(1f))
                
                // Badge de Prioridade (Extra)
                Surface(
                    color = corPrioridade.copy(alpha = 0.1f),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        tarefa.prioridade, 
                        color = corPrioridade, 
                        fontSize = 10.sp, 
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                        fontWeight = FontWeight.Bold
                    )
                }

                IconButton(onClick = aoEditar) { Icon(Icons.Default.Edit, contentDescription = null, tint = AzulForte) }
                IconButton(onClick = aoExcluir) { Icon(Icons.Default.Delete, contentDescription = null, tint = RosaEscuro) }
            }
            
            Text(tarefa.descricao, color = Color.Gray, fontSize = 14.sp, modifier = Modifier.padding(vertical = 4.dp))
            
            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp), color = CinzaSuave)
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                StatusTarefa.lista.forEach { status ->
                    val selecionado = tarefa.status == status
                    val rotulo = status.split(" ").last().replace("andamento", "Andam.")
                    
                    Text(
                        text = rotulo,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (selecionado) corStatus else Color.LightGray,
                        modifier = Modifier
                            .clickable { aoMudarStatus(status) }
                            .padding(4.dp)
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DialogoTarefa(
    tarefa: TarefaEntidade?,
    aoFechar: () -> Unit,
    aoSalvar: (String, String, String, String) -> Unit
) {
    var titulo by remember { mutableStateOf(tarefa?.titulo ?: "") }
    var desc by remember { mutableStateOf(tarefa?.descricao ?: "") }
    var status by remember { mutableStateOf(tarefa?.status ?: StatusTarefa.ANDAMENTO) }
    var prioridade by remember { mutableStateOf(tarefa?.prioridade ?: PrioridadeTarefa.MEDIA) }

    AlertDialog(
        onDismissRequest = aoFechar,
        confirmButton = {
            Button(
                onClick = { aoSalvar(titulo, desc, status, prioridade) },
                enabled = titulo.isNotBlank(),
                colors = ButtonDefaults.buttonColors(containerColor = RosaChiclete)
            ) { Text("Salvar") }
        },
        dismissButton = { TextButton(onClick = aoFechar) { Text("Cancelar") } },
        title = { Text(if (tarefa == null) "Nova Tarefa" else "Editar Tarefa") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(value = titulo, onValueChange = { titulo = it }, label = { Text("Título") })
                OutlinedTextField(value = desc, onValueChange = { desc = it }, label = { Text("Descrição") }, modifier = Modifier.height(100.dp))
                
                Text("Prioridade:", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    PrioridadeTarefa.lista.forEach { p ->
                        FilterChip(
                            selected = prioridade == p,
                            onClick = { prioridade = p },
                            label = { Text(p, fontSize = 10.sp) }
                        )
                    }
                }
            }
        }
    )
}
