package com.murattarslan.feature.login.data.datasource

import com.murattarslan.core.network.local.LocalClient
import com.murattarslan.core.network.local.LocalProvider
import com.google.common.truth.Truth.assertThat
import com.murattarslan.feature.login.data.mapper.LoginResponse
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test

/**
 * SENIOR DEVELOPER NOTU:
 * LocalDataSource, LocalProvider (SharedPreferences/DataStore wrapper) ile etkileşime girer.
 * Bu testte 'localProvider'ın setter metodlarının doğru tetiklendiğini
 * ve 'getUser' çağrıldığında doğru nesnenin inşa edildiğini doğrularız.
 */
class LocalDataSourceTest {

    private lateinit var localDataSource: LocalDataSource
    private val clientEngine = mockk<LocalClient>(relaxed = true)
    private val localProvider = mockk<LocalProvider>(relaxed = true)

    @Before
    fun setup() {
        localDataSource = LocalDataSource(clientEngine, localProvider)
    }

    @Test
    fun `getUser should construct LoginResponse from localProvider values`() = runTest {
        // GIVEN: LocalProvider içinde kayıtlı veriler var
        every { localProvider.token } returns "mock_token"
        every { localProvider.id } returns "123"
        every { localProvider.name } returns "Murat"
        every { localProvider.email } returns "murat@mail.com"
        every { localProvider.role } returns "admin"

        // WHEN: Kullanıcı bilgileri istendiğinde
        val result = localDataSource.getUser()

        // THEN: Dönen LoginResponse objesi provider'daki verilerle eşleşmeli
        assertThat(result.token).isEqualTo("mock_token")
        assertThat(result.user?.id).isEqualTo("123")
        assertThat(result.user?.username).isEqualTo("Murat")
        assertThat(result.user?.email).isEqualTo("murat@mail.com")
        assertThat(result.user?.role).isEqualTo("admin")
    }

    @Test
    fun `setUser should update all properties in localProvider`() = runTest {
        // GIVEN: Kaydedilecek bir response objesi
        val loginResponse = LoginResponse(
            token = "new_token",
            user = LoginResponse.User(
                id = "456",
                username = "Arslan",
                email = "arslan@mail.com",
                role = "user"
            )
        )

        // WHEN: setUser çağrıldığında
        localDataSource.setUser(loginResponse)

        // THEN: LocalProvider'ın tüm setter'larının çağrıldığı doğrulanır
        verify { localProvider.token = "new_token" }
        verify { localProvider.id = "456" }
        verify { localProvider.name = "Arslan" }
        verify { localProvider.email = "arslan@mail.com" }
        verify { localProvider.role = "user" }
    }

    @Test
    fun `setUser should handle null user data gracefully`() = runTest {
        // GIVEN: User bilgisi null olan bir response
        val emptyResponse = LoginResponse(token = "only_token", user = null)

        // WHEN: setUser çağrıldığında
        localDataSource.setUser(emptyResponse)

        // THEN: Diğer alanlar boş string (orEmpty) olarak set edilmeli, çökme olmamalı
        verify { localProvider.token = "only_token" }
        verify { localProvider.id = "" }
        verify { localProvider.name = "" }
    }
}