package com.murattarslan.core.ui

object NavigationRoutes {
    const val HOME_GRAPH = "home"
    const val PRODUCT_DETAIL = "home_detail/{itemId}"

    // Yardımcı fonksiyon ile route oluşturma
    fun createProductDetailRoute(id: String) = "home_detail/$id"
}