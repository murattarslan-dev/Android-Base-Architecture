package com.murattarslan.feature.home.presentation.screen

import android.net.Uri
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.murattarslan.core.common.UiState
import com.murattarslan.core.ui.CameraScreen
import com.murattarslan.feature.home.domain.entity.HealthCheckEntity
import com.murattarslan.feature.home.presentation.viewmodel.HomeViewModel
import kotlinx.coroutines.Dispatchers

/**
 * HomeScreen: ViewModel'den gelen Health Check durumunu ve kamera akışını yönetir.
 */
@Composable
fun HomeScreen(viewModel: HomeViewModel) {
    // UI State'leri
    var isCameraVisible by remember { mutableStateOf(false) }
    var capturedPhotoPath by remember { mutableStateOf<Uri?>(null) }

    // API State'ini ViewModel'den alıyoruz
    val healthState by viewModel.uiState.collectAsStateWithLifecycle()

    Box(modifier = Modifier.fillMaxSize()) {
        // --- ANA EKRAN İÇERİĞİ ---
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Health Check Durumu Göstergesi
            HealthStatusView(healthState.healthStatus)

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Ana Ekran",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Çekilen fotoğrafı gösteren alan
            if (capturedPhotoPath != null) {
                AsyncImage(
                    model = ImageRequest.Builder(LocalContext.current)
                        .data(capturedPhotoPath)
                        .crossfade(true)
                        .dispatcher(Dispatchers.IO)
                        .build(),
                    contentDescription = "Çekilen Fotoğraf",
                    modifier = Modifier
                        .size(300.dp)
                        .clip(RoundedCornerShape(16.dp)),
                    contentScale = ContentScale.Crop
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Dosya Kaydedildi:\n${capturedPhotoPath?.toString()?.split("/")?.last()}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.secondary
                )
            } else {
                Surface(
                    modifier = Modifier.size(200.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text("Henüz fotoğraf çekilmedi")
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = { isCameraVisible = true },
                modifier = Modifier.fillMaxWidth(0.8f),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(text = if (capturedPhotoPath == null) "Fotoğraf Çek" else "Fotoğrafı Değiştir")
            }

            // Manuel Yenileme Butonu
            TextButton(onClick = { viewModel.checkServerHealth() }) {
                Text("Servis Durumunu Güncelle")
            }
        }

        // --- KAMERA EKRANI (OVERLAY) ---
        AnimatedVisibility(
            visible = isCameraVisible,
            enter = fadeIn(),
            exit = fadeOut()
        ) {
            CameraScreen(
                onImageCaptured = { path ->
                    capturedPhotoPath = path
                    isCameraVisible = false
                },
                onBack = {
                    isCameraVisible = false
                }
            )
        }
    }
}

@Composable
fun HealthStatusView(state: UiState<HealthCheckEntity>) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = when (state) {
                is UiState.Success -> MaterialTheme.colorScheme.primaryContainer
                is UiState.Error -> MaterialTheme.colorScheme.errorContainer
                else -> MaterialTheme.colorScheme.surfaceVariant
            }
        )
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            when (state) {
                is UiState.Loading -> CircularProgressIndicator(modifier = Modifier.size(16.dp))
                is UiState.Success -> Text("Sunucu Durumu: ${state.data}", style = MaterialTheme.typography.labelMedium)
                is UiState.Error -> Text("Hata: ${state.message}", style = MaterialTheme.typography.labelMedium)
                else -> Text("Servis kontrol ediliyor...")
            }
        }
    }
}