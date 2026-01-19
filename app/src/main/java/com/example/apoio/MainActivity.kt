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
            val db = ApoioDatabase.getDatabase(context)
            val usuarioDao = db.usuarioDao()
            val tarefaDao = db.tarefaDao()
            val tarefaViewModelBusca: TarefaViewModelBusca = viewModel(
                factory = TarefaViewModelFactory(tarefaDao)
            )

            NavHost(navController = navController, startDestination = "telainicial") {

                composable("telainicial") { TelaInicial(navController) }
                composable("splash") { SplashScreen(navController) }
                composable("splash2") { Splash(navController) }

                composable("login") { Login(navController, usuarioDao) }
                composable("cadastro") { CadastroVoluntario(navController, usuarioDao) }

                composable("telaprincipal") { TelaPrincipal(navController) }

                composable("busca") { TelaBuscaTarefas(navController, tarefaViewModelBusca) }

                composable("tarefasVoluntario") {
                    TelaTarefasVoluntario(navController)
                }

            }
        }
    }
}
