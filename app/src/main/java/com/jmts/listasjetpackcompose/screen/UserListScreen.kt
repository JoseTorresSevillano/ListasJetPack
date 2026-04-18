package com.jmts.listasjetpackcompose.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.jmts.listasjetpackcompose.modelo.Usuario
import com.jmts.listasjetpackcompose.service.RetrofitClient

@Composable
fun UserListScreen() {
    // Estado local para los usuarios y carga
    var users by remember { mutableStateOf<List<Usuario>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }

    // Llamada a la API al iniciar el Composable
    LaunchedEffect(Unit) {
        try {
            users = RetrofitClient.apiService.getUsers()
        } catch (e: Exception) {
            // Manejo de error simple
        } finally {
            isLoading = false
        }
    }

    Scaffold(
        topBar = { Text("Lista de Usuarios", modifier = Modifier.padding(16.dp), style = MaterialTheme.typography.headlineMedium) }
    ) { padding ->
        if (isLoading) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = androidx.compose.ui.Alignment.Center) {
                CircularProgressIndicator()
            }
        } else {
            LazyColumn(modifier = Modifier.padding(padding)) {
                items(users) { user ->
                    UserItem(user)
                }
            }
        }
    }
}

@Composable
fun UserItem(user: Usuario) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = user.name, style = MaterialTheme.typography.titleLarge)
            Text(text = user.email, style = MaterialTheme.typography.bodyMedium)
        }
    }
}