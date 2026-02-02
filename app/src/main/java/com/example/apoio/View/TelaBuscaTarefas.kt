package com.example.apoio.View

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.apoio.model.TarefaCepViewModel
import com.example.apoio.model.AddressResponse

@Composable
fun TelaBuscaTarefas(navController: NavController, viewModel: TarefaCepViewModel) {

    var textoBusca by remember { mutableStateOf("") }

    val tarefas = viewModel.tarefas

    // 🔍 FILTRO LOCAL (SEM API)
    val tarefasFiltradas = remember(textoBusca, tarefas) {
        if (textoBusca.isBlank()) {
            tarefas
        } else {
            tarefas.filter {
                it.bairro?.contains(textoBusca, ignoreCase = true) == true
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(Color(0xFF43A047), Color(0xFF66BB6A))
                )
            )
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(40.dp))


        Button(
            onClick = { navController.popBackStack() },
            colors = ButtonDefaults.buttonColors(containerColor = Color.White),
            modifier = Modifier
                .width(120.dp)
                .align(Alignment.Start)
        ) {
            Text("← Voltar", color = Color(0xFF2E7D32))
        }

        Spacer(modifier = Modifier.height(24.dp))


        Text(
            "Buscar Tarefas por Bairro",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )

        Spacer(modifier = Modifier.height(16.dp))


        OutlinedTextField(
            value = textoBusca,
            onValueChange = { textoBusca = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Digite o bairro") }
        )

        Spacer(modifier = Modifier.height(20.dp))


        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {


            if (tarefasFiltradas.isEmpty() && textoBusca.isNotBlank()) {
                item {
                    Text(
                        text = "Nenhum resultado encontrado",
                        color = Color.White,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }


            items(tarefasFiltradas) { tarefa ->
                CardTarefaBusca(tarefa)
            }
        }
    }
}

@Composable
fun CardTarefaBusca(tarefa: AddressResponse) {
    Card(
        modifier = Modifier
            .fillMaxWidth(0.95f)
            .wrapContentHeight()
            .padding(vertical = 6.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF388E3C)),
        elevation = CardDefaults.cardElevation(8.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.Start
        ) {
            Text(
                tarefa.logradouro ?: "-",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                color = Color.White
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                "${tarefa.bairro} - ${tarefa.localidade} - ${tarefa.uf}",
                fontWeight = FontWeight.Medium,
                fontSize = 14.sp,
                color = Color.White.copy(alpha = 0.9f)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                "CEP: ${tarefa.cep}",
                fontSize = 14.sp,
                color = Color.White.copy(alpha = 0.85f)
            )
        }
    }
}
