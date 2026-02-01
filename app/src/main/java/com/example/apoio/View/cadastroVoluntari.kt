package com.example.apoio.View

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.apoio.data.Dao.UsuarioDao
import com.example.apoio.data.entity.UsuarioEntity
import kotlinx.coroutines.launch

@Composable
fun CadastroVoluntario(navController: NavController, usuarioDao: UsuarioDao) {

    var nome by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var senha by remember { mutableStateOf("") }
    var confirmarSenha by remember { mutableStateOf("") }
    var erro by remember { mutableStateOf("") }

    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        OutlinedTextField(
            value = nome,
            onValueChange = { nome = it },
            label = { Text("Nome completo") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(12.dp))
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
        )
        Spacer(modifier = Modifier.height(12.dp))
        OutlinedTextField(
            value = senha,
            onValueChange = { senha = it },
            label = { Text("Senha") },
            modifier = Modifier.fillMaxWidth(),
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password)
        )
        Spacer(modifier = Modifier.height(12.dp))
        OutlinedTextField(
            value = confirmarSenha,
            onValueChange = { confirmarSenha = it },
            label = { Text("Confirmar senha") },
            modifier = Modifier.fillMaxWidth(),
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password)
        )
        Spacer(modifier = Modifier.height(16.dp))

        if (erro.isNotEmpty()) {
            Text(text = erro, color = MaterialTheme.colorScheme.error)
            Spacer(modifier = Modifier.height(8.dp))
        }

        Button(
            onClick = {
                erro = ""
                when {
                    nome.isBlank() || email.isBlank() || senha.isBlank() || confirmarSenha.isBlank() ->
                        erro = "Todos os campos são obrigatórios."
                    !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches() ->
                        erro = "Email inválido."
                    senha.length < 6 ->
                        erro = "Senha deve ter no mínimo 6 caracteres."
                    senha != confirmarSenha ->
                        erro = "As senhas não coincidem."
                    else -> {
                        scope.launch {
                            try {
                                usuarioDao.inserir(
                                    UsuarioEntity(nome = nome, email = email, senha = senha)
                                )
                                navController.navigate("login") {
                                    popUpTo("cadastro") { inclusive = true }
                                }
                            } catch (e: Exception) {
                                erro = "Erro ao salvar usuário: ${e.message}"
                            }
                        }
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Cadastrar")
        }
    }
}
