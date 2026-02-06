package com.example.ksafekmp

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
@Preview
fun App() {
    MaterialTheme {
        val viewModel = viewModel { SecureViewModel(createKSafe()) }

        Scaffold(
            modifier = Modifier.fillMaxSize()
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(
                    24.dp,
                    alignment = Alignment.CenterVertically
                )
            ) {
                Button(onClick = viewModel::incrementCounter) {
                    Text("Counter value: ${viewModel.counter}")
                }
                TextField(
                    value = viewModel.userProfile.email,
                    onValueChange = {
                        viewModel.updateProfile(
                            email = it,
                            password = viewModel.userProfile.password
                        )
                    },
                    modifier = Modifier.fillMaxWidth(),
                    label = {
                        Text("Email")
                    }
                )
                TextField(
                    value = viewModel.userProfile.password,
                    onValueChange = {
                        viewModel.updateProfile(
                            email = viewModel.userProfile.email,
                            password = it
                        )
                    },
                    modifier = Modifier.fillMaxWidth(),
                    label = {
                        Text("Password")
                    }
                )
            }

        }
    }
}