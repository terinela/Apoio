package com.example.apoio.View

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.apoio.ui.theme.GreenPrimary

@Composable
fun TelaTarefasVoluntario(navController: NavController) {

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        item {
            Text(
                text = "Tarefas Comunitárias",
                fontSize = 26.sp,
                color = GreenPrimary
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Escolha uma ação ou pesquise tarefas disponíveis",
                fontSize = 14.sp,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(30.dp))
        }

        item {
            Button(
                onClick = {
                    navController.navigate("busca")
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary)
            ) {
                Text("🔍 Pesquisar Tarefas", color = Color.White)
            }
        }

        item {
            Spacer(modifier = Modifier.height(40.dp))

            Text(
                text = "Em breve: lista de tarefas e voluntários",
                color = Color.Gray,
                fontSize = 13.sp
            )
        }
    }
}
