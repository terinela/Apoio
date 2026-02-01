package com.example.apoio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.apoio.View.TelaPrincipal
import com.example.apoio.model.TarefaCepViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            val navController = rememberNavController()
            val tarefaCepViewModel: TarefaCepViewModel = viewModel()

            NavHost(navController = navController, startDestination = "telaprincipal") {

                // Tela Principal com ViewModel da API
                composable("telaprincipal") {
                    TelaPrincipal(navController = navController, viewModel = tarefaCepViewModel)
                }

                // Exemplos de outras telas
                composable("cadastro") { /* TelaCadastroVoluntario(navController) */ }
                composable("cadastroTarefa") { /* TelaCadastroTarefa(navController) */ }
                composable("busca") { /* TelaBuscaTarefas(navController) */ }
            }
        }
    }
}
