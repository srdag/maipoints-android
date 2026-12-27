package com.example.maipoints

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import com.example.maipoints.ui.theme.placeholder
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.maipoints.ui.theme.MaiPointsTheme
import androidx.compose.runtime.collectAsState


@Preview
@Composable
fun LoginScreenPreview() {
    MaiPointsTheme {
        LoginScreen(
            onLogin = {_, _ -> },
            onRegister = {},
            loginUIState = LoginUIState()
        )
    }
}

@Composable
fun LoginScreen(
    onLogin: (String, String) -> Unit,
    loginUIState: LoginUIState,
    onRegister: () -> Unit,
) {

    var mail by rememberSaveable { mutableStateOf("") }
    var password by remember { mutableStateOf("") }


    val fieldColors = OutlinedTextFieldDefaults.colors(
        focusedContainerColor = MaterialTheme.colorScheme.surface,
        unfocusedContainerColor = MaterialTheme.colorScheme.surface,

        focusedBorderColor = MaterialTheme.colorScheme.primary,
        unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,

        focusedTextColor = MaterialTheme.colorScheme.onSurface,
        unfocusedTextColor = MaterialTheme.colorScheme.onSurface,

        focusedPlaceholderColor = MaterialTheme.colorScheme.placeholder,
        unfocusedPlaceholderColor = MaterialTheme.colorScheme.placeholder,

        cursorColor = MaterialTheme.colorScheme.primary
    )

    Column(
        modifier = Modifier
            .background(MaterialTheme.colorScheme.background)
            .padding(start = 24.dp, end = 24.dp, top = 40.dp)
            .verticalScroll(rememberScrollState())
            .imePadding()
            .fillMaxSize(),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.Start,
    ) {

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(144.dp)
                .clip(RoundedCornerShape(24.dp))
                .background(MaterialTheme.colorScheme.primary)
        ) {
            Text(
                text = "Баллы МАИ",
                modifier = Modifier
                    .padding(start = 20.dp, top = 16.dp)
                    .align(Alignment.TopStart),
                fontSize = 21.sp,
                color = MaterialTheme.colorScheme.onPrimary,
                fontFamily = FontFamily.Default,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Start
            )
            Image(
                painter = painterResource(R.drawable.ic_plane),
                contentDescription = null,
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .size(144.dp)
            )
        }

        Spacer(Modifier.height(32.dp))

        Text(
            text = "Вход",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(Modifier.height(4.dp))


        Text(
            text = "Введите почту и пароль от аккаунта",
            fontSize = 15.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(Modifier.height(28.dp))

        Column {
            Text(
                color = MaterialTheme.colorScheme.onBackground,
                text = "Электронная почта",
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(
                onValueChange = { mail = it },
                shape = RoundedCornerShape(16.dp),
                singleLine = true,
                value = mail,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                placeholder = {
                    Text(
                        text = "name@example.com",
                        fontSize = 16.sp
                    )
                },
                colors = fieldColors
            )
        }



        Spacer(Modifier.height(20.dp))

        Column {
            Text(
                color = MaterialTheme.colorScheme.onBackground,
                text = "Пароль",
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(
                onValueChange = { password = it },
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                visualTransformation = PasswordVisualTransformation(),
                value = password,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                placeholder = {
                    Text(
                        text = "Введите пароль",
                        fontSize = 16.sp
                    )
                },
                trailingIcon = {
                    IconButton(onClick = {}) {
                        Icon(painterResource(R.drawable.eye), null)
                    }
                },
                colors = fieldColors
            )
        }

        Spacer(Modifier.height(32.dp))

        Button(
            onClick = {
                onLogin(mail, password)
            },
            modifier = Modifier.fillMaxWidth().height(56.dp),
            shape = RoundedCornerShape(16.dp),
            enabled = !loginUIState.isLoading
        ) {
            if (loginUIState.isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(24.dp),
                    color = MaterialTheme.colorScheme.primary,
                    strokeWidth = 2.dp
                )
            } else {
                Text(
                    text = "Войти",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }

        }

        Spacer(Modifier.height(12.dp))

        TextButton(
            onClick = onRegister,
            modifier = Modifier.fillMaxWidth().height(48.dp)
        ) {
            Text(
                text = "Создать аккаунт",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
        }

        Text(
            text = loginUIState.message ?: ""
        )

    }
}
