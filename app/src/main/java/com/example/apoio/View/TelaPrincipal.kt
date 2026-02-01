package com.example.apoio.View

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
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
import com.example.apoio.model.AddressResponse
import com.example.apoio.model.TarefaCepViewModel
import com.example.apoio.ui.theme.GreenPrimary
import com.example.apoio.ui.theme.GreenLight
import com.example.apoio.ui.theme.GreenDark

@Composable
fun TelaPrincipal(navController: NavController? = null, viewModel: TarefaCepViewModel) {

    val ceps = listOf("01001000", "01310930", "20040002")

    LaunchedEffect(Unit) {
        viewModel.buscarTarefas(ceps)
    }

    val tarefas = viewModel.tarefas
    val erro = viewModel.erro
    val carregando = viewModel.carregando

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(GreenDark, GreenLight, GreenPrimary)
                )
            )
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        item {
            Spacer(modifier = Modifier.height(30.dp))

            Text(
                "Apoio Comunitário",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
            Text(
                "Juntos fazemos a diferença",
                fontSize = 16.sp,
                color = Color.White.copy(alpha = 0.9f)
            )

            Spacer(modifier = Modifier.height(40.dp))
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                BlocoAcaoModerno("Cadastrar Usuário", "Novo Voluntário") {
                    navController?.navigate("cadastro")
                }
                BlocoAcaoModerno("Cadastrar Tarefa", "Nova Tarefa") {
                    navController?.navigate("cadastroTarefa")
                }
                BlocoAcaoModerno("Lista de Tarefas", "Ver Tarefas") {
                    navController?.navigate("busca")
                }
            }

            Spacer(modifier = Modifier.height(50.dp))
        }

        item {
            Text(
                "🌱 Participe das ações e transforme sua comunidade!",
                fontSize = 14.sp,
                color = Color.White.copy(alpha = 0.9f),
                fontWeight = FontWeight.Medium
            )
            Spacer(modifier = Modifier.height(20.dp))
        }

        item {
            if (carregando) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = Color.White)
                }
            } else if (erro != null) {
                Text(
                    text = erro,
                    color = Color.Red,
                    modifier = Modifier.padding(16.dp)
                )
            }
        }

        items(tarefas) { tarefa ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("CEP: ${tarefa.cep}")
                    Text("Logradouro: ${tarefa.logradouro ?: "N/A"}")
                    Text("Complemento: ${tarefa.complemento ?: "N/A"}")
                    Text("Bairro: ${tarefa.bairro ?: "N/A"}")
                    Text("Cidade: ${tarefa.localidade ?: "N/A"}")
                    Text("Estado: ${tarefa.uf ?: "N/A"}")
                    Text("DDD: ${tarefa.ddd ?: "N/A"}")
                }
            }
        }

        item { Spacer(modifier = Modifier.height(50.dp)) }
    }
}

@Composable
fun BlocoAcaoModerno(titulo: String, descricao: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .width(160.dp)
            .height(140.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = GreenPrimary),
        elevation = CardDefaults.cardElevation(10.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(Color.White.copy(alpha = 0.3f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text("★", color = Color.White, fontSize = 20.sp)
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = titulo,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )
                Text(
                    text = descricao,
                    color = Color.White.copy(alpha = 0.85f),
                    fontSize = 12.sp
                )
            }
        }
    }
}
