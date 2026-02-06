package com.murattarslan.core.common.extension

import androidx.compose.ui.graphics.Color
import androidx.core.graphics.toColorInt

/**
 * String için null veya boşluk kontrolü.
 * Null ise boş bir string döner, böylece UI'da "null" yazısı görünmesini engeller.
 */
fun String?.orEmpty(default: String = ""): String = this ?: default

/**
 * Int için null kontrolü.
 * Null ise varsayılan olarak 0 veya sağlanan [default] değeri döner.
 */
fun Int?.orZero(default: Int = 0): Int = this ?: default

/**
 * Long için null kontrolü.
 * Null ise varsayılan olarak 0L döner.
 */
fun Long?.orZero(): Long = this ?: 0L

/**
 * Double için null kontrolü.
 * Finansal veya matematiksel hesaplamalarda crash riskini önler.
 */
fun Double?.orZero(): Double = this ?: 0.0

/**
 * Boolean için null kontrolü.
 * Özellikle API'den gelen flag değerlerinde null güvenliği sağlar.
 */
fun Boolean?.orFalse(): Boolean = this ?: false

fun Boolean?.orTrue(): Boolean = this ?: true

/**
 * Listeler için null güvenliği.
 * For döngülerinde veya adapter işlemlerinde null listelerle uğraşmayı bitirir.
 */
fun <T> List<T>?.orEmpty(): List<T> = this ?: emptyList()

/**
 * Float için null kontrolü.
 */
fun Float?.orZero(): Float = this ?: 0f

/**
 * String'i Int'e güvenli çevirme.
 * Hata durumunda uygulama çökmez, sağlanan default değeri döner.
 */
fun String?.toIntSafe(default: Int = 0): Int {
    return try {
        this?.toInt() ?: default
    } catch (e: NumberFormatException) {
        default
    }
}

fun String?.toColorSafe(default: String = "#000000"): Color {
    val colorString = this ?: default
    return try {
        val color = colorString.toColorInt()
        Color(color)
    } catch (e: NumberFormatException){
        Color.Black
    }
}