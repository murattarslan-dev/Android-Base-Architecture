package com.murattarslan.feature.home.domain.entity

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.AssignmentInd
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.ContactPage
import androidx.compose.material.icons.filled.Inventory
import androidx.compose.material.icons.filled.PointOfSale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

data class QuickMenu(
    val title: String,
    val icon: ImageVector,
    val color: Color,
    val description: String
)

val quickMenus = listOf(
    QuickMenu("Ürün Yönetimi", Icons.Default.Inventory, Color(0xFF6200EE), "Stok ve fiyat takibi"),
    QuickMenu("Ekip & Görev", Icons.Default.AssignmentInd, Color(0xFF03DAC5), "Personel yönetimi"),
    QuickMenu("Müşteriler", Icons.Default.ContactPage, Color(0xFF3700B3), "Müşteri veritabanı"),
    QuickMenu("Satış Yap", Icons.Default.PointOfSale, Color(0xFF4CAF50), "Hızlı satış ekranı"),
    QuickMenu(
        "Gelir / Gider",
        Icons.Default.AccountBalanceWallet,
        Color(0xFFFF9800),
        "Finansal özetler"
    ),
    QuickMenu("Raporlar", Icons.Default.BarChart, Color(0xFFE91E63), "Performans analizi")
)