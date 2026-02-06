package com.murattarslan.feature.login.presentation.view

import android.content.res.Configuration
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.requiredWidthIn
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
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
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.Wallpapers
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.murattarslan.core.ui.BaseTheme
import com.murattarslan.feature.login.R


@Composable
fun RegisterFormContent(
    modifier: Modifier = Modifier,
    onRegisterClick: (
        email: String,
        name: String,
        lastname: String,
        username: String,
        password: String,
        passwordAgain: String,
    ) -> Unit = { _, _, _, _, _, _ -> },
    onUsernameCheck: (String) -> Unit = {},
    errorMessageEmail: String? = null,
    errorMessageName: String? = null,
    errorMessageLastname: String? = null,
    errorMessageUsername: String? = null,
    errorMessagePassword: String? = null,
    errorMessagePasswordAgain: String? = null,
    isLoading: Boolean = false,
    isChecking: Boolean = false,
    isUsernameValid: Boolean = false
) {
    var email by remember { mutableStateOf("") }
    var name by remember { mutableStateOf("") }
    var lastname by remember { mutableStateOf("") }
    var username by remember { mutableStateOf("") }

    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }

    var passwordAgain by remember { mutableStateOf("") }
    var passwordAgainVisible by remember { mutableStateOf(false) }
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // İsim Girişi
        OutlinedTextField(
            value = name,
            isError = errorMessageName != null,
            supportingText = if (errorMessageName != null) {
                { Text(errorMessageName, color = MaterialTheme.colorScheme.error) }
            } else null,
            onValueChange = { name = it },
            label = { Text(stringResource(R.string.name)) },
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Text,
                imeAction = ImeAction.Next
            ),
            enabled = isLoading.not(),
            modifier = Modifier
                .fillMaxWidth()
                .requiredWidthIn(max = 400.dp)
        )

        // Soyisim Girişi
        OutlinedTextField(
            value = lastname,
            isError = errorMessageLastname != null,
            supportingText = if (errorMessageLastname != null) {
                { Text(errorMessageLastname, color = MaterialTheme.colorScheme.error) }
            } else null,
            onValueChange = { lastname = it },
            label = { Text(stringResource(R.string.lastname)) },
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Text,
                imeAction = ImeAction.Next
            ),
            enabled = isLoading.not(),
            modifier = Modifier
                .fillMaxWidth()
                .requiredWidthIn(max = 400.dp)
        )

        // E-posta Girişi
        OutlinedTextField(
            value = email,
            isError = errorMessageEmail != null,
            supportingText = if (errorMessageEmail != null) {
                { Text(errorMessageEmail, color = MaterialTheme.colorScheme.error) }
            } else null,
            onValueChange = { email = it },
            label = { Text(stringResource(R.string.e_mail)) },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email,
                imeAction = ImeAction.Next
            ),
            singleLine = true,
            enabled = isLoading.not(),
            modifier = Modifier
                .fillMaxWidth()
                .requiredWidthIn(max = 400.dp)
        )

        // Kullanıcı Adı Girişi
        OutlinedTextField(
            value = username,
            isError = errorMessageUsername != null,
            supportingText = if (errorMessageUsername != null) {
                { Text(errorMessageUsername, color = MaterialTheme.colorScheme.error) }
            } else null,
            onValueChange = {
                username = it
                if (isChecking.not()) {
                    onUsernameCheck(it)
                }
            },
            label = { Text(stringResource(R.string.username)) },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Text,
                imeAction = ImeAction.Next
            ),
            singleLine = true,
            trailingIcon = if (isChecking) {
                {
                    CircularProgressIndicator(
                        Modifier.size(24.dp),
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            } else if (username.isNotEmpty()) {
                val image = if (isUsernameValid) Icons.Filled.Check else Icons.Filled.Close
                {
                    Icon(
                        imageVector = image,
                        contentDescription = if (passwordVisible) stringResource(R.string.hide_password) else stringResource(
                            R.string.show_password
                        ),
                        tint = if (isUsernameValid) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.error
                    )
                }
            } else {
                null
            },
            enabled = isLoading.not(),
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
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password,
                imeAction = ImeAction.Next
            ),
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
            enabled = isLoading.not(),
            modifier = Modifier
                .fillMaxWidth()
                .requiredWidthIn(max = 400.dp)
        )

        // Şifre Girişi Tekrar
        OutlinedTextField(
            value = passwordAgain,
            isError = errorMessagePasswordAgain != null,
            supportingText = if (errorMessagePasswordAgain != null) {
                { Text(errorMessagePasswordAgain, color = MaterialTheme.colorScheme.error) }
            } else null,
            onValueChange = { passwordAgain = it },
            label = { Text(stringResource(R.string.password_again)) },
            singleLine = true,
            visualTransformation = if (passwordAgainVisible) VisualTransformation.None else PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password,
                imeAction = ImeAction.Done
            ),
            keyboardActions = KeyboardActions(onDone = {
                onRegisterClick(email, name, lastname, username, password, passwordAgain)
            }),
            trailingIcon = {
                val image =
                    if (passwordAgainVisible) Icons.Filled.Visibility else Icons.Filled.VisibilityOff
                IconButton(onClick = { passwordAgainVisible = !passwordAgainVisible }) {
                    Icon(
                        imageVector = image,
                        contentDescription = if (passwordAgainVisible) stringResource(R.string.hide_password) else stringResource(
                            R.string.show_password
                        )
                    )
                }
            },
            enabled = isLoading.not(),
            modifier = Modifier
                .fillMaxWidth()
                .requiredWidthIn(max = 400.dp)
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Kayıt Ol Butonu
        Button(
            onClick = {
                onRegisterClick(email, name, lastname, username, password, passwordAgain)
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .requiredWidthIn(max = 400.dp),
            shape = RoundedCornerShape(12.dp),
            enabled = isLoading.not() && isChecking.not() && isUsernameValid
        ) {
            if (isLoading) {
                CircularProgressIndicator(
                    Modifier.size(24.dp),
                    color = MaterialTheme.colorScheme.onPrimary
                )
            } else
                Text(
                    stringResource(R.string.register),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold
                )
        }
    }
}

// Preview için temayı sağlıyoruz
@Preview(
    showBackground = true, showSystemUi = false, name = "Register Screen",
    wallpaper = Wallpapers.YELLOW_DOMINATED_EXAMPLE,
    uiMode = Configuration.UI_MODE_TYPE_NORMAL
)
@Composable
fun PreviewRegisterFormContent() {
    BaseTheme {
        RegisterFormContent(isLoading = true)
    }
}