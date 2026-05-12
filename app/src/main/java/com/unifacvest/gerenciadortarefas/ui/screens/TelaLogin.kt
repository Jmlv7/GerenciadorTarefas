package com.unifacvest.gerenciadortarefas.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.unifacvest.gerenciadortarefas.ui.theme.AzulCeleste
import com.unifacvest.gerenciadortarefas.ui.theme.PretoFundo
import com.unifacvest.gerenciadortarefas.ui.theme.RosaChiclete

@Composable
fun TelaLogin(aoSucesso: () -> Unit) {
    var usuario by remember { mutableStateOf("") }
    var senha by remember { mutableStateOf("") }
    var erro by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "Bem-vindo(a)!",
            fontSize = 32.sp,
            fontWeight = FontWeight.ExtraBold,
            color = RosaChiclete
        )
        Text(
            "Entre para gerenciar suas tarefas",
            fontSize = 14.sp,
            color = Color.Gray,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        OutlinedTextField(
            value = usuario,
            onValueChange = { usuario = it; erro = false },
            label = { Text("Usuário") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = RosaChiclete,
                unfocusedBorderColor = AzulCeleste
            )
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = senha,
            onValueChange = { senha = it; erro = false },
            label = { Text("Senha") },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = RosaChiclete,
                unfocusedBorderColor = AzulCeleste
            )
        )

        if (erro) {
            Text(
                "Dados inválidos!",
                color = Color.Red,
                fontSize = 12.sp,
                modifier = Modifier.padding(top = 8.dp)
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = {
                if (usuario == "admin" && senha == "root") aoSucesso()
                else erro = true
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = PretoFundo)
        ) {
            Text("ENTRAR", fontWeight = FontWeight.Bold, color = Color.White)
        }
    }
}
