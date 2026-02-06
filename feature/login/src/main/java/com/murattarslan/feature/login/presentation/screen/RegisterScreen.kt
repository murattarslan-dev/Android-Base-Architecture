package com.murattarslan.feature.login.presentation.screen

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import com.murattarslan.core.ui.BaseTheme
import com.murattarslan.core.ui.NavigationRoutes
import com.murattarslan.feature.login.R
import com.murattarslan.feature.login.presentation.view.FooterContent
import com.murattarslan.feature.login.presentation.view.RegisterFormContent
import com.murattarslan.feature.login.presentation.viewmodel.RegisterState
import com.murattarslan.feature.login.presentation.viewmodel.RegisterViewModel

/**
 * SENIOR DEVELOPER NOTU:
 * Bu ekran 'Stateless' ve 'Stateful' olarak ikiye ayrılmıştır.
 * inviteCode parametresi hem normal navigasyondan hem de Deeplink'ten gelebilir.
 */

@Composable
fun RegisterScreen(
    navController: NavController? = null,
    viewModel: RegisterViewModel = hiltViewModel(), // Hilt tarafından sağlanacak
    inviteCode: String? = null
) {
    val uiState by viewModel.uiState.collectAsState()

    // Navigasyon Side-Effect'leri burada yönetilir
    LaunchedEffect(uiState.isRegisterSuccess) {
        if (uiState.isRegisterSuccess) {
            navController?.navigate(NavigationRoutes.HOME_GRAPH) {
                popUpTo(NavigationRoutes.LOGIN_GRAPH) { inclusive = true }
            }
        }
    }

    RegisterContent(
        state = uiState,
        inviteCode = inviteCode,
        onRegisterClick = { email, name, lastname, username, password, passwordAgain ->
            viewModel.register(email, name, lastname, username, password, passwordAgain, inviteCode)
        },
        onUsernameCheck = { username ->
            viewModel.usernameCheck(username)
        },
        onBackToLogin = { navController?.popBackStack() }
    )
}

@Composable
fun RegisterContent(
    state: RegisterState,
    inviteCode: String?,
    onRegisterClick: (String, String, String, String, String, String) -> Unit = { _, _, _, _, _, _ -> },
    onUsernameCheck: (String) -> Unit = {},
    onBackToLogin: () -> Unit = {}
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .background(MaterialTheme.colorScheme.primary),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Header
        Column(
            modifier = Modifier
                .padding(top = 64.dp, bottom = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Hesap Oluştur",
                color = MaterialTheme.colorScheme.onPrimary,
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Avantajlı dünyaya adım atın",
                color = MaterialTheme.colorScheme.onPrimary,
                fontSize = 14.sp
            )

            // Deep Link Davet Kodu Görselleştirmesi
            if (!inviteCode.isNullOrEmpty()) {
                Surface(
                    modifier = Modifier.padding(top = 16.dp),
                    color = MaterialTheme.colorScheme.secondary,
                    shape = RoundedCornerShape(24.dp)
                ) {
                    Text(
                        text = "🎁 Davet Kodu: $inviteCode",
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                        color = MaterialTheme.colorScheme.onSecondary,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp
                    )
                }
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    color = MaterialTheme.colorScheme.surface,
                    shape = RoundedCornerShape(topStart = 40.dp, topEnd = 40.dp)
                ),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            RegisterFormContent(
                modifier = Modifier.padding(32.dp),
                onRegisterClick = onRegisterClick,
                onUsernameCheck = onUsernameCheck,
                errorMessageName = state.nameError,
                errorMessageLastname = state.lastnameError,
                errorMessageUsername = state.usernameError,
                errorMessageEmail = state.emailError,
                errorMessagePassword = state.passwordError,
                errorMessagePasswordAgain = state.passwordAgainError,
                isLoading = state.isLoading,
                isChecking = state.isChecking,
                isUsernameValid = state.isUsernameValid
            )

            TextButton(onClick = onBackToLogin) {
                Text(
                    text = stringResource(R.string.has_already_account_sign_in),
                    color = Color.Gray,
                    textAlign = TextAlign.Center
                )
            }

            Spacer(modifier = Modifier.weight(1f))
            FooterContent(modifier = Modifier.padding(32.dp))
        }
    }
}


@Preview(showBackground = true, name = "Varsayılan Kayıt Ekranı")
@Composable
fun PreviewRegisterInitial() {
    BaseTheme {
        RegisterContent(
            state = RegisterState(),
            inviteCode = null,
            onBackToLogin = {}
        )
    }
}

@Preview(
    showBackground = true, name = "Davet Kodu ile Kayıt",
    uiMode = Configuration.UI_MODE_NIGHT_YES or Configuration.UI_MODE_TYPE_NORMAL
)
@Composable
fun PreviewRegisterWithInviteCode() {
    BaseTheme {
        RegisterContent(
            state = RegisterState(),
            inviteCode = "KAMPANYA2024"
        )
    }
}


@Preview(showBackground = true, name = "Yükleme Durumu")
@Composable
fun PreviewRegisterLoading() {
    BaseTheme {
        RegisterContent(
            state = RegisterState(isLoading = true, isChecking = true),
            inviteCode = "DAVET123"
        )
    }
}

@Preview(
    showBackground = true, name = "Hata Durumu",
    device = "spec:width=1080px,height=1640px,dpi=440"
)
@Composable
fun PreviewRegisterError() {
    BaseTheme {
        RegisterContent(
            state = RegisterState(
                emailError = "Bu e-posta adresi zaten kullanımda",
                passwordError = "Şifre çok zayıf"
            ),
            inviteCode = null
        )
    }
}