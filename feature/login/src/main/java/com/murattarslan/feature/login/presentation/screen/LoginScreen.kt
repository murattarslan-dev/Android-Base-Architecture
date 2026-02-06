package com.murattarslan.feature.login.presentation.screen

import android.content.res.Configuration
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredWidthIn
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.Wallpapers
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.murattarslan.core.common.base.UiState
import com.murattarslan.core.ui.BaseTheme
import com.murattarslan.core.ui.NavigationRoutes
import com.murattarslan.feature.login.LocalRoutes
import com.murattarslan.feature.login.R
import com.murattarslan.feature.login.presentation.view.FooterContent
import com.murattarslan.feature.login.presentation.view.FormContent
import com.murattarslan.feature.login.presentation.view.HeaderContent
import com.murattarslan.feature.login.presentation.viewmodel.LoginState
import com.murattarslan.feature.login.presentation.viewmodel.LoginViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(
    viewModel: LoginViewModel = hiltViewModel(),
    navController: NavController? = null,
) {

    val loginState by viewModel.uiState.collectAsStateWithLifecycle()

    LoginContent(
        loginState = loginState,
        onLoginClick = { email, password ->
            viewModel.login(email, password)
        },
        onForgotPasswordClick = {
            viewModel.forgotPassword()
        },
        onGoogleLoginClick = {
            viewModel.googleLogin()
        },
        onRegisterClick = {
            navController?.navigate(LocalRoutes.REGISTER_MAIN)
        },
        onGuestLoginClick = {
            viewModel.guestLogin()
        },
        onHomeNavigate = {
            navController?.navigate(NavigationRoutes.HOME_GRAPH) {
                popUpTo(NavigationRoutes.LOGIN_GRAPH) { inclusive = true }
            }
        }
    )
}

@Composable
fun LoginContent(
    onLoginClick: (String, String) -> Unit = { _, _ -> },
    onForgotPasswordClick: () -> Unit = {},
    onGoogleLoginClick: () -> Unit = {},
    onRegisterClick: () -> Unit = {},
    onGuestLoginClick: () -> Unit = {},
    onHomeNavigate: () -> Unit = {},
    onNavigate: (String) -> Unit = {},
    loginState: LoginState = LoginState()
) {
    val gradientBrush = Brush.verticalGradient(
        colors = listOf(
            MaterialTheme.colorScheme.primary,
            MaterialTheme.colorScheme.primary
        )
    )

    Scaffold { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(gradientBrush)
                .padding(paddingValues)
                .padding(top = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Uygulama Logosu ve Adı
            HeaderContent() // Kendi logonuzu buraya koyun

            Column(
                modifier = Modifier
                    .background(
                        color = MaterialTheme.colorScheme.surface,
                        shape = RoundedCornerShape(topStart = 40.dp, topEnd = 40.dp)
                    )
                    .padding(top = 48.dp, start = 32.dp, end = 32.dp, bottom = 8.dp)
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            )
            {

                FormContent(
                    onLoginClick = onLoginClick,
                    onForgotPasswordClick = onForgotPasswordClick,
                    errorMessageEmail = loginState.emailError,
                    errorMessagePassword = loginState.passwordError,
                    isLoading = loginState.loginStatus is UiState.Loading,
                    isButtonEnabled = loginState.isButtonEnabled
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth().requiredWidthIn(max = 400.dp)
                        .padding(vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    HorizontalDivider(modifier = Modifier.weight(1f))
                    Text(
                        stringResource(R.string.or),
                        modifier = Modifier.padding(horizontal = 8.dp),
                        color = Color.Gray
                    )
                    HorizontalDivider(modifier = Modifier.weight(1f))
                }

                // Google ile Giriş Butonu
                OutlinedButton(
                    onClick = { onGoogleLoginClick() },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                        .requiredWidthIn(max = 300.dp),
                    enabled = loginState.isButtonEnabled,
                    shape = RoundedCornerShape(12.dp)
                ) {
                    if (loginState.googleLoginStatus is UiState.Loading) {
                        CircularProgressIndicator(
                            Modifier.size(24.dp),
                            color = MaterialTheme.colorScheme.primary
                        )
                    } else {
                        Image(
                            painter = painterResource(id = R.drawable.google),
                            contentDescription = stringResource(R.string.sing_in_with_google),
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            stringResource(R.string.sing_in_with_google),
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Medium,
                            color = if (loginState.isButtonEnabled) MaterialTheme.colorScheme.onSurface else Color.Gray
                        )
                    }
                }

                TextButton(
                    enabled = loginState.isButtonEnabled,
                    onClick = { onRegisterClick() }) {
                    Text(stringResource(R.string.register), fontWeight = FontWeight.SemiBold)
                }

                HorizontalDivider(modifier = Modifier.size(180.dp, 1.dp))

                TextButton(
                    enabled = loginState.isButtonEnabled,
                    onClick = { onGuestLoginClick() }
                ) {
                    Text(
                        stringResource(R.string.sing_in_with_guest),
                        fontWeight = FontWeight.SemiBold,
                        style = MaterialTheme.typography.bodySmall,
                    )
                }

                Spacer(modifier = Modifier.weight(1f))
                FooterContent(onNavigate = onNavigate)

                LaunchedEffect(loginState.loginStatus) {
                    if (loginState.googleLoginStatus is UiState.Success) {
                        onHomeNavigate()
                    } else if (loginState.loginStatus is UiState.Success) {
                        onHomeNavigate()
                    }
                }
            }
        }
    }
}

@Preview(
    showBackground = true, showSystemUi = false, name = "Login Screen",
    wallpaper = Wallpapers.BLUE_DOMINATED_EXAMPLE,
    uiMode = Configuration.UI_MODE_NIGHT_NO or Configuration.UI_MODE_TYPE_NORMAL
)
@Composable
fun PreviewLoginScreen() {
    BaseTheme {
        LoginContent()
    }
}

@Preview(
    showBackground = true, showSystemUi = false, name = "Login Screen Dark",
    wallpaper = Wallpapers.BLUE_DOMINATED_EXAMPLE,
    uiMode = Configuration.UI_MODE_NIGHT_YES or Configuration.UI_MODE_TYPE_NORMAL
)
@Composable
fun PreviewDarkLoginScreen() {
    BaseTheme {
        LoginContent()
    }
}

@Preview(
    showBackground = true, showSystemUi = false, name = "Login Screen Desk",
    wallpaper = Wallpapers.BLUE_DOMINATED_EXAMPLE,
    uiMode = Configuration.UI_MODE_TYPE_DESK, device = "spec:width=1280dp,height=800dp,dpi=240"
)
@Composable
fun PreviewLoginScreenDesktop() {
    BaseTheme {
        LoginContent()
    }
}

@Preview(
    showBackground = true, showSystemUi = false, name = "Login Screen Desk Portrait",
    wallpaper = Wallpapers.BLUE_DOMINATED_EXAMPLE,
    uiMode = Configuration.UI_MODE_TYPE_DESK,
    device = "spec:width=1280dp,height=800dp,dpi=240,orientation=portrait"
)
@Composable
fun PreviewLoginScreenDesktopPortrait() {
    BaseTheme {
        LoginContent()
    }
}