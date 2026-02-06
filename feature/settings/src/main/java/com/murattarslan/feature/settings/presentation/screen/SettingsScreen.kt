package com.murattarslan.feature.settings.presentation.screen

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ReceiptLong
import androidx.compose.material.icons.filled.BrightnessMedium
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Store
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LargeTopAppBar
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.material3.surfaceColorAtElevation
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.Wallpapers
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import com.murattarslan.core.common.base.UiState
import com.murattarslan.core.ui.BaseTheme
import com.murattarslan.core.ui.NavigationRoutes
import com.murattarslan.feature.settings.presentation.viewmodel.SettingsViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    settingsViewModel: SettingsViewModel = hiltViewModel(),
    navController: NavController? = null
) {
// Scroll durumunu takip eden behavior
    val scrollBehavior =
        TopAppBarDefaults.exitUntilCollapsedScrollBehavior(rememberTopAppBarState())
    val darkMode by settingsViewModel.darkMode.collectAsState()
    val notificationEnabled by settingsViewModel.notificationEnabled.collectAsState()

    val logoutState by settingsViewModel.logoutState.collectAsState()

    Scaffold(
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            // Samsung tarzı genişten dara geçen TopBar
            LargeTopAppBar(
                title = {
                    Text(
                        "Ayarlar",
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController?.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Geri")
                    }
                },
                actions = {
                    IconButton(onClick = { /* Arama vs */ }) {
                        Icon(Icons.Default.Search, contentDescription = "Ara")
                    }
                },
                // Kaydırma efektini bağladık
                scrollBehavior = scrollBehavior,
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background,
                    scrolledContainerColor = MaterialTheme.colorScheme.surfaceColorAtElevation(3.dp),
                    titleContentColor = MaterialTheme.colorScheme.onBackground
                )
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            // Profil Bölümü (One UI tarzı daha geniş bir kart içinde olabilir)
            item {
                ProfileHeaderSection(logoutState is UiState.Loading) {
                    settingsViewModel.logout()
                }
            }

            item { Spacer(modifier = Modifier.height(8.dp)) }

            // Ayar Grupları
            item { SettingSectionTitle("Kişiselleştirme") }
            item {
                SettingSwitchItem(
                    "Karanlık Mod",
                    Icons.Default.DarkMode,
                    darkMode
                ) { settingsViewModel.toggleDarkMode() }
            }
            item {
                SettingSwitchItem(
                    "Bildirimleri Yönet",
                    Icons.Default.NotificationsActive,
                    notificationEnabled
                ) { settingsViewModel.toggleNotificationEnabled() }
            }
            item {
                SettingClickableItem(
                    "Ekran Parlaklığı",
                    "Otomatik",
                    Icons.Default.BrightnessMedium
                )
            }
            item { SettingClickableItem("Dil", "Türkçe (varsayılan)", Icons.Default.Language) }

            item { SettingSectionTitle("Hesap ve Güvenlik") }
            item { SettingClickableItem("Şifre Değiştir", null, Icons.Default.Lock) }
            item {
                SettingClickableItem(
                    "İki Faktörlü Doğrulama",
                    "Aktif",
                    Icons.Default.VerifiedUser
                )
            }

            item { SettingSectionTitle("Kurumsal") }
            item { SettingClickableItem("Mağaza Bilgileri", "Merkez Şube", Icons.Default.Store) }
            item {
                SettingClickableItem(
                    "Vergi Detayları", null,
                    Icons.AutoMirrored.Filled.ReceiptLong
                )
            }

            item { SettingSectionTitle("Yasal Bilgiler") }
            item { SettingClickableItem("KVKK Aydınlatma Metni", null, Icons.Default.Gavel) }
            item { SettingClickableItem("Lisanslar", null, Icons.Default.Info) }

            // Alt boşluk (Scroll'un bitişini hissettirmek için)
            item { Spacer(modifier = Modifier.height(100.dp)) }

        }

        LaunchedEffect(logoutState) {
            when (logoutState) {
                is UiState.Success -> {
                    navController?.navigate(NavigationRoutes.LOGIN_GRAPH) {
                        popUpTo(NavigationRoutes.SETTINGS_GRAPH) { inclusive = true }
                    }
                }
                else -> {}
            }
        }
    }
}

@Composable
fun ProfileHeaderSection(isLoadings: Boolean = false, onLogout: () -> Unit) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        color = MaterialTheme.colorScheme.secondaryContainer,
        shape = MaterialTheme.shapes.extraLarge
    ) {
        Row(
            modifier = Modifier.padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primary),
                contentAlignment = Alignment.Center
            ) {
                Text("MA", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 20.sp)
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Row {
                    Text(
                        "Murat Arslan",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    if (isLoadings)
                        CircularProgressIndicator(Modifier.size(20.dp))
                    else
                        Icon(
                            Icons.Default.Edit,
                            contentDescription = null,
                            modifier = Modifier.size(20.dp).clickable(onClick = { onLogout() }),
                        )
                }
                Text("Yönetici Hesabı", style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}

// Yardımcı Alt Bileşenler (Öncekiyle aynı mantıkta ama Material 3 uyumlu)
@Composable
fun SettingSectionTitle(title: String) {
    Text(
        text = title,
        modifier = Modifier.padding(start = 24.dp, top = 24.dp, bottom = 8.dp),
        style = MaterialTheme.typography.labelMedium,
        color = MaterialTheme.colorScheme.primary
    )
}

@Composable
fun SettingClickableItem(title: String, subtitle: String?, icon: ImageVector) {
    ListItem(
        headlineContent = { Text(title) },
        supportingContent = subtitle?.let { { Text(it) } },
        leadingContent = { Icon(icon, contentDescription = null) },
        trailingContent = {
            Icon(
                Icons.Default.ChevronRight,
                contentDescription = null,
                modifier = Modifier.size(20.dp)
            )
        },
        modifier = Modifier.clickable { }
    )
}

@Composable
fun SettingSwitchItem(
    title: String,
    icon: ImageVector,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    ListItem(
        headlineContent = { Text(title) },
        leadingContent = { Icon(icon, contentDescription = null) },
        trailingContent = { Switch(checked = checked, onCheckedChange = onCheckedChange) }
    )
}

@Preview(
    showBackground = true, showSystemUi = false,
    uiMode = Configuration.UI_MODE_TYPE_NORMAL,
    wallpaper = Wallpapers.YELLOW_DOMINATED_EXAMPLE
)
@Composable
fun SettingsPreview() {
    BaseTheme {
        SettingsScreen()
    }
}