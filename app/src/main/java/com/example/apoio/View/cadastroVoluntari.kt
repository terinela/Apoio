package com.example.apoio.View

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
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
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // 🟢 TÍTULO
        Text(
            text = "Cadastro",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF2E7D32)
        )

        Spacer(modifier = Modifier.height(24.dp))

        // 👤 NOME
        OutlinedTextField(
            value = nome,
            onValueChange = { nome = it },
            label = { Text("Nome completo") },
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF2E7D32),
                focusedLabelColor = Color(0xFF2E7D32),
                cursorColor = Color(0xFF2E7D32)
            )
        )

        Spacer(modifier = Modifier.height(12.dp))

        // 📧 EMAIL
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF2E7D32),
                focusedLabelColor = Color(0xFF2E7D32),
                cursorColor = Color(0xFF2E7D32)
            )
        )

        Spacer(modifier = Modifier.height(12.dp))

        // 🔒 SENHA
        OutlinedTextField(
            value = senha,
            onValueChange = { senha = it },
            label = { Text("Senha") },
            modifier = Modifier.fillMaxWidth(),
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF2E7D32),
                focusedLabelColor = Color(0xFF2E7D32),
                cursorColor = Color(0xFF2E7D32)
            )
        )

        Spacer(modifier = Modifier.height(12.dp))

        // 🔁 CONFIRMAR SENHA
        OutlinedTextField(
            value = confirmarSenha,
            onValueChange = { confirmarSenha = it },
            label = { Text("Confirmar senha") },
            modifier = Modifier.fillMaxWidth(),
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF2E7D32),
                focusedLabelColor = Color(0xFF2E7D32),
                cursorColor = Color(0xFF2E7D32)
            )
        )

        Spacer(modifier = Modifier.height(16.dp))

        // ❌ ERRO
        if (erro.isNotEmpty()) {
            Text(
                text = erro,
                color = MaterialTheme.colorScheme.error,
                fontSize = 14.sp
            )
            Spacer(modifier = Modifier.height(8.dp))
        }

        // ▶️ BOTÃO CADASTRAR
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
                                    UsuarioEntity(
                                        nome = nome,
                                        email = email,
                                        senha = senha
                                    )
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
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32))
        ) {
            Text("Cadastrar", fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }
    }
}
