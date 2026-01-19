package com.example.apoio.View

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.apoio.data.entity.TarefaEntity
import com.example.apoio.model.TarefaViewModelBusca

@Composable
fun TelaBuscaTarefas(navController: NavController? = null, viewModel: TarefaViewModelBusca) {

    var textoBusca by remember { mutableStateOf("") }
    val tarefas by viewModel.tarefas.collectAsState()

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {

        Text("Buscar Tarefas", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = textoBusca,
            onValueChange = {
                textoBusca = it
                viewModel.pesquisar(it)
            },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Pesquisar por título ou área") }
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(onClick = { navController?.navigate("buscaAvancada") }) {
            Text("Pesquisa Avançada")
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {
            items(tarefas) { tarefa ->
                CardTarefaBusca(tarefa)
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

@Composable
fun CardTarefaBusca(tarefa: TarefaEntity) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(tarefa.titulo)
            Text("Área: ${tarefa.area}")
            Spacer(modifier = Modifier.height(6.dp))
            Text(tarefa.descricao)
            Spacer(modifier = Modifier.height(8.dp))
            Text("📍 ${tarefa.local} | 📅 ${tarefa.data}")
        }
    }
}
