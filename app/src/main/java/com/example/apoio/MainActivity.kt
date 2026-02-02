package com.example.apoio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.apoio.View.*
import com.example.apoio.model.TarefaCepViewModel
import com.example.apoio.model.TarefaViewModelBusca
import com.example.apoio.model.TarefaViewModelFactory
import com.example.apoio.repository.ApoioDatabase

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            val navController = rememberNavController()
            val context = LocalContext.current

            // Database Room
            val db = ApoioDatabase.getDatabase(context)
            val usuarioDao = db.usuarioDao()
            val tarefaDao = db.tarefaDao()

            // ViewModels
            val tarefaViewModelBusca: TarefaViewModelBusca = viewModel(
                factory = TarefaViewModelFactory(tarefaDao)
            )
            val tarefaCepViewModel: TarefaCepViewModel = viewModel()

            NavHost(navController = navController, startDestination = "telainicial") {

                // Tela Inicial (primeira tela)
                composable("telainicial") { TelaInicial(navController) }

                // Splash Screens
                composable("splash") { SplashScreen(navController) }
                composable("splash2") { Splash(navController) }

                // Login e Cadastro
                composable("login") { Login(navController, usuarioDao) }
                composable("cadastro") { CadastroVoluntario(navController, usuarioDao) }

                // Tela Principal (API)
                composable("telaprincipal") {
                    TelaPrincipal(navController, tarefaCepViewModel)
                }

                // Busca por bairro (API)
                composable("busca") {
                    TelaBuscaTarefas(navController, tarefaCepViewModel)
                }

                composable("tarefasVoluntario") {
                    TelaTarefasVoluntario(navController, tarefaCepViewModel)
                }


                composable("cadastroTarefa") {
                    TelaTarefasVoluntario(navController, tarefaCepViewModel)
                }


            }
        }
    }
}
