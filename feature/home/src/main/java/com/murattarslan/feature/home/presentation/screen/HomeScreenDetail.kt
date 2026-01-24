package com.murattarslan.feature.home.presentation.screen

import android.net.Uri
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.murattarslan.core.ui.CameraScreen
import com.murattarslan.core.ui.getImageRequest
import com.murattarslan.feature.home.presentation.viewmodel.HomeViewModel

/**
 * HomeScreen: ViewModel'den gelen Health Check durumunu ve kamera akışını yönetir.
 */
@Composable
fun HomeScreenDetail(
    viewModel: HomeViewModel,
    navController: NavController
) {
    // UI State'leri
    var isCameraVisible by remember { mutableStateOf(false) }
    var capturedPhotoPath by remember { mutableStateOf<Uri?>(null) }

    LaunchedEffect(1) {
        isCameraVisible = true
    }

    // Performans için callback'leri memoize ediyoruz (Unstable lambda önleyici)
    val onImageCaptured: (Uri) -> Unit = remember {
        { path ->
            capturedPhotoPath = path
            isCameraVisible = false
        }
    }

    val onCameraDismiss: () -> Unit = remember {
        { isCameraVisible = false }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        // --- ANA EKRAN İÇERİĞİ ---
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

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
                    model = getImageRequest(capturedPhotoPath!!, LocalContext.current),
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

            TextButton(onClick = navController::popBackStack) {
                Text("Geri git")
            }
        }

        // --- KAMERA EKRANI (OVERLAY) ---
        AnimatedVisibility(
            visible = isCameraVisible,
            enter = fadeIn(),
            exit = fadeOut()
        ) {
            CameraScreen(
                onImageCaptured = onImageCaptured,
                onBack = onCameraDismiss
            )
        }
    }
}