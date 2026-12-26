package com.example.maipoints

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.maipoints.ui.theme.MaiPointsTheme
import com.example.maipoints.ui.theme.placeholder

@Preview(widthDp = 360, heightDp = 752)
@Composable
fun SecondRegisterPreview(
) {
    MaiPointsTheme {
        SecondRegisterScreen(email = "student@student.mai.demo")
    }
}

@Composable
fun SecondRegisterScreen(
    email: String = "",
    onBack: () -> Unit = {},
    onRegister: (code: String, fullName: String, password: String) -> Unit = { _, _, _ -> }
) {
    var code by remember { mutableStateOf("") }
    var fullName by rememberSaveable { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmation by remember { mutableStateOf("") }
    val colors = MaterialTheme.colorScheme

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.background)
            .systemBarsPadding()
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(24.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(painterResource(R.drawable.baseline_arrow_back_24), "Назад",
                    tint = colors.onBackground)
            }
            Text("Шаг 2 из 2", color = colors.primary, fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold)
        }
        Row(
            modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            repeat(2) {
                Box(Modifier.weight(1f).height(4.dp).background(colors.primary, RoundedCornerShape(2.dp)))
            }
        }

        Spacer(Modifier.height(32.dp))
        Text("Завершение регистрации", color = colors.onBackground,
            fontSize = 32.sp, lineHeight = 40.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        Text("Код отправлен на указанную почту", color = colors.onSurfaceVariant,
            fontSize = 15.sp, lineHeight = 24.sp)
        if (email.isNotBlank()) {
            Text(email, color = colors.onBackground, fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold)
        }

        Spacer(Modifier.height(24.dp))
        Column(verticalArrangement = Arrangement.spacedBy(20.dp)) {
            RegistrationField("Код подтверждения", "6 цифр", code, {
                code = it.filter { char -> char in '0'..'9' }.take(6)
            }, KeyboardType.Number)
            RegistrationField("ФИО", "Иванов Иван Иванович", fullName, { fullName = it })
            RegistrationField("Пароль", "Минимум 8 символов", password,
                { password = it }, KeyboardType.Password)
            RegistrationField("Повторите пароль", "Введите пароль ещё раз", confirmation,
                { confirmation = it }, KeyboardType.Password)
        }

        Spacer(Modifier.height(32.dp))
        Button(
            onClick = { onRegister(code, fullName.trim(), password) },
            enabled = code.length == 6 && fullName.isNotBlank() &&
                password.length >= 8 && password == confirmation,
            modifier = Modifier.fillMaxWidth().heightIn(min = 56.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                disabledContainerColor = colors.outlineVariant,
                disabledContentColor = colors.onSurfaceVariant
            )
        ) {
            Text("Зарегистрироваться", fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun RegistrationField(
    label: String,
    hint: String,
    value: String,
    onValueChange: (String) -> Unit,
    keyboardType: KeyboardType = KeyboardType.Text
) {
    val colors = MaterialTheme.colorScheme
    val isPassword = keyboardType == KeyboardType.Password
    var visible by remember { mutableStateOf(false) }

    Column {
        Text(label, color = colors.onBackground, fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold, lineHeight = 20.sp)
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth().heightIn(min = 56.dp),
            singleLine = true,
            shape = RoundedCornerShape(16.dp),
            placeholder = { Text(hint, color = colors.placeholder, fontSize = 16.sp) },
            keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
            visualTransformation = if (isPassword && !visible) {
                PasswordVisualTransformation()
            } else VisualTransformation.None,
            trailingIcon = if (isPassword) {
                {
                    IconButton(onClick = { visible = !visible }) {
                        Icon(
                            painterResource(R.drawable.eye),
                            if (visible) "Скрыть пароль" else "Показать пароль",
                            tint = if (visible) colors.primary else colors.onSurfaceVariant
                        )
                    }
                }
            } else null,
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = colors.surface,
                unfocusedContainerColor = colors.surface,
                unfocusedBorderColor = colors.outlineVariant
            )
        )
    }
}
