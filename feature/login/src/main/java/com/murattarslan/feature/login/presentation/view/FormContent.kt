package com.murattarslan.feature.login.presentation.view

import android.content.res.Configuration
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.requiredWidthIn
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.Wallpapers
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.murattarslan.core.ui.BaseTheme
import com.murattarslan.feature.login.R


@Composable
fun FormContent(
    onLoginClick: (String, String) -> Unit = { _, _ -> },
    onForgotPasswordClick: () -> Unit = {},
    errorMessageEmail: String? = null,
    errorMessagePassword: String? = null,
    isLoading: Boolean = false,
    isButtonEnabled: Boolean = false
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    Column(
        modifier = Modifier
            .fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // E-posta Girişi
        OutlinedTextField(
            value = email,
            isError = errorMessageEmail != null,
            supportingText = if (errorMessageEmail != null) {
                { Text(errorMessageEmail, color = MaterialTheme.colorScheme.error) }
            } else null,
            onValueChange = { email = it },
            label = { Text(stringResource(R.string.e_mail)) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .requiredWidthIn(max = 400.dp)
        )

        // Şifre Girişi
        OutlinedTextField(
            value = password,
            isError = errorMessagePassword != null,
            supportingText = if (errorMessagePassword != null) {
                { Text(errorMessagePassword, color = MaterialTheme.colorScheme.error) }
            } else null,
            onValueChange = { password = it },
            label = { Text(stringResource(R.string.password)) },
            singleLine = true,
            visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            trailingIcon = {
                val image =
                    if (passwordVisible) Icons.Filled.Visibility else Icons.Filled.VisibilityOff
                IconButton(onClick = { passwordVisible = !passwordVisible }) {
                    Icon(
                        imageVector = image,
                        contentDescription = if (passwordVisible) stringResource(R.string.hide_password) else stringResource(
                            R.string.show_password
                        )
                    )
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .requiredWidthIn(max = 400.dp)
        )

        Spacer(modifier = Modifier.height(8.dp))
        Text(
            "Şifremi mi unuttun?",
            modifier = Modifier.fillMaxWidth().requiredWidthIn(max = 400.dp),
            textAlign = TextAlign.End,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.primary,
            style = MaterialTheme.typography.bodySmall,
        )
        Spacer(modifier = Modifier.height(8.dp))

        // Giriş Yap Butonu
        Button(
            onClick = { onLoginClick(email, password) },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .requiredWidthIn(max = 400.dp),
            shape = RoundedCornerShape(12.dp),
            enabled = email.isNotBlank() && password.isNotBlank() && isButtonEnabled
        ) {
            if (isLoading) {
                CircularProgressIndicator(
                    Modifier.size(24.dp),
                    color = MaterialTheme.colorScheme.onPrimary
                )
            } else
                Text(
                    stringResource(R.string.login),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold
                )
        }
    }
}

// Preview için temayı sağlıyoruz
@Preview(
    showBackground = true, showSystemUi = false, name = "Login Screen",
    wallpaper = Wallpapers.YELLOW_DOMINATED_EXAMPLE,
    uiMode = Configuration.UI_MODE_TYPE_NORMAL
)
@Composable
fun PreviewFormContent() {
    BaseTheme {
        FormContent(isLoading = true)
    }
}