package com.murattarslan.core.network.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.map
import kotlinx.serialization.json.Json
import javax.inject.Inject
import javax.inject.Singleton

// DataStore örneğini oluşturuyoruz
val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings_pref")

/**
 * LocalClient: Veri saklama işlemlerini soyutlayan jenerik manager.
 * Sadece Get, Put ve Contains metodlarını barındırır.
 */
@Singleton
class LocalClient @Inject constructor(
    @param:ApplicationContext val context: Context
) {
    // JSON konfigürasyonu
    val json = Json {
        ignoreUnknownKeys = true
        encodeDefaults = true
    }

    /**
     * Verilen key ile T tipindeki veriyi getirir.
     * Kullanım: get<User>("user_key")
     */
    suspend inline fun <reified T> get(key: String): T? {
        val prefKey = stringPreferencesKey(key)
        val jsonString = context.dataStore.data.map { it[prefKey] }.firstOrNull()

        return jsonString?.let {
            try {
                json.decodeFromString<T>(it)
            } catch (e: Exception) {
                null
            }
        }
    }

    /**
     * T tipindeki veriyi JSON'a çevirip kaydeder.
     * Kullanım: put("user_key", userObject)
     */
    suspend inline fun <reified T> put(key: String, value: T) {
        val prefKey = stringPreferencesKey(key)
        val jsonString = json.encodeToString(value)
        context.dataStore.edit { it[prefKey] = jsonString }
    }

    /**
     * Verilen key'in mevcut olup olmadığını kontrol eder.
     */
    suspend fun contains(key: String): Boolean {
        val prefKey = stringPreferencesKey(key)
        return context.dataStore.data.map { it.contains(prefKey) }.firstOrNull() ?: false
    }

    /**
     * Verilen key'deki veriyi siler.
     */
    suspend fun remove(key: String) {
        val prefKey = stringPreferencesKey(key)
        context.dataStore.edit { it.remove(prefKey) }
    }

    /**
     * Tüm verileri temizler.
     */
    suspend fun clearAll() {
        context.dataStore.edit { it.clear() }
    }
}