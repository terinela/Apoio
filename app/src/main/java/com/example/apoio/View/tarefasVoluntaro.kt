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
fun TelaTarefasVoluntario(
    navController: NavController,
    viewModel: TarefaCepViewModel
) {

    val tarefas = viewModel.tarefas
    val carregando = viewModel.carregando
    val erro = viewModel.erro

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        Color(0xFF1B5E20),
                        Color(0xFF43A047),
                        Color(0xFF81C784)
                    )
                )
            )
            .padding(horizontal = 16.dp)
    ) {

        // ⬇️ desce tudo um pouco
        Spacer(modifier = Modifier.height(40.dp))

        // 🔙 BOTÃO VOLTAR (mais pequeno + mais abaixo)
        Button(
            onClick = { navController.popBackStack() },
            modifier = Modifier
                .width(95.dp)
                .height(38.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color.White),
            contentPadding = PaddingValues(0.dp)
        ) {
            Text("← Voltar", color = Color(0xFF1B5E20), fontSize = 13.sp)
        }

        Spacer(modifier = Modifier.height(20.dp))

        // 🧑‍🤝‍🧑 Título
        Text(
            text = "Tarefas do Voluntário",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )

        Spacer(modifier = Modifier.height(16.dp))

        // 🔍 BOTÃO PESQUISAR (AGORA MAIS ACIMA)
        Button(
            onClick = { navController.navigate("busca") },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32)),
            shape = RoundedCornerShape(14.dp)
        ) {
            Text(
                "Pesquisar Tarefas",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        // 📋 Lista de tarefas
        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            if (carregando) {
                item {
                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(color = Color.White)
                    }
                }
            }

            if (erro != null) {
                item {
                    Text(
                        text = erro,
                        color = Color.Red,
                        modifier = Modifier.padding(8.dp)
                    )
                }
            }

            items(tarefas) { tarefa ->
                CardTarefaVoluntario(tarefa)
            }
        }
    }
}

@Composable
fun CardTarefaVoluntario(tarefa: AddressResponse) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF388E3C)),
        elevation = CardDefaults.cardElevation(8.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            Text(
                tarefa.logradouro ?: "-",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                "${tarefa.bairro ?: "-"} • ${tarefa.localidade ?: "-"} • ${tarefa.uf ?: "-"}",
                color = Color.White.copy(alpha = 0.9f),
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                "CEP: ${tarefa.cep}",
                color = Color.White.copy(alpha = 0.85f),
                fontSize = 13.sp
            )
        }
    }
}
