package com.murattarslan.feature.home.presentation.screen

import android.annotation.SuppressLint
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.TrendingDown
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LargeTopAppBar
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.murattarslan.core.ui.NavigationRoutes
import com.murattarslan.feature.home.domain.entity.HealthCheckEntity
import com.murattarslan.feature.home.domain.entity.quickMenus
import com.murattarslan.feature.home.domain.repository.HomeRepository
import com.murattarslan.feature.home.domain.usecase.HealthCheckRefreshUseCase
import com.murattarslan.feature.home.domain.usecase.HealthCheckUseCase
import com.murattarslan.feature.home.presentation.view.MenuCard
import com.murattarslan.feature.home.presentation.viewmodel.HomeViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(viewModel: HomeViewModel, navController: NavController? = null) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    Scaffold(
        topBar = {
            LargeTopAppBar(
                title = {
                    Column {
                        Text("Yönetim Merkezi", fontWeight = FontWeight.Bold)
                        Text("Hoş geldin, Murat", style = MaterialTheme.typography.bodySmall)
                    }
                },
                actions = {
                    IconButton(onClick = {
                        navController?.navigate(NavigationRoutes.SETTINGS_GRAPH)
                    }) { Icon(Icons.Default.Settings, contentDescription = "Ayarlar") }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            // --- Üst Özet Kartı ---
            Card(
                modifier = Modifier.fillMaxWidth().clickable(onClick = { viewModel.refreshServerHealth() }),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
            ) {
                Row(
                    modifier = Modifier.padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(Modifier.weight(1f)) {
                        Text("Günlük Ortalama Bilanço", style = MaterialTheme.typography.labelLarge)
                        Text(
                            "₺4.250,00",
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                    Icon(
                        Icons.AutoMirrored.Filled.TrendingDown,
                        contentDescription = null,
                        Modifier.size(40.dp),
                        tint = Color(0xFFCC0C32)
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                "Hızlı Erişim Menüsü",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 12.dp)
            )

            // --- Hızlı Erişim Grid Menüsü ---
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(quickMenus) { menu ->
                    MenuCard(menu)
                }
            }
        }
    }
}

@SuppressLint("ViewModelConstructorInComposable")
@Preview(showBackground = true, showSystemUi = false)
@Composable
fun DashboardPreview() {
    MaterialTheme {
        val repo = object : HomeRepository {
            override suspend fun refreshHealthStatus() {}
            override suspend fun getHealthStatus(): Flow<Result<HealthCheckEntity>> {
                return flow { }
            }
        }
        val useCase = HealthCheckUseCase(repo)
        val useCase2 = HealthCheckRefreshUseCase(repo)
        val viewModel = HomeViewModel(useCase, useCase2)
        HomeScreen(viewModel)
    }
}