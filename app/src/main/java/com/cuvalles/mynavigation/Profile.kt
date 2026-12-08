package com.cuvalles.mynavigation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cuvalles.mynavigation.ui.theme.MyNavigationTheme

@Composable
fun Profile(
    userId: String,
    userName: String,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Perfil de Usuario",
            fontSize = 28.sp
        )
        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "ID: $userId",
            fontSize = 20.sp
        )
        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Nombre: $userName",
            fontSize = 20.sp
        )
        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Regresar")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ProfilePreview() {
    MyNavigationTheme {
        Profile(
            userId = "123",
            userName = "Juan Pérez",
            onBack = {}
        )
    }
}
