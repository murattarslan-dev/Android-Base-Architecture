package com.murattarslan.feature.login.data.mapper

import com.google.common.truth.Truth.assertThat
import org.junit.Test

/**
 * SENIOR DEVELOPER NOTU:
 * DTO'dan Entity'ye yapılan mapping işlemleri (toLoginEntity)
 * iş mantığının ilk basamağıdır. Null değerlerin güvenli bir şekilde
 * boş stringlere dönüştüğünden emin olmak için bu testler şarttır.
 */
class LoginResponseTest {

    @Test
    fun `toLoginEntity should correctly map all fields when data is full`() {
        // GIVEN: Tüm alanları dolu bir response
        val response = LoginResponse(
            token = "jwt_token",
            user = LoginResponse.User(
                id = "123",
                username = "murat",
                email = "murat@mail.com",
                role = "admin"
            )
        )

        // WHEN: Mapping fonksiyonu çağrıldığında
        val entity = response.toLoginEntity()

        // THEN: Entity alanları response ile birebir eşleşmeli
        assertThat(entity.token).isEqualTo("jwt_token")
        assertThat(entity.userId).isEqualTo("123")
        assertThat(entity.username).isEqualTo("murat")
        assertThat(entity.email).isEqualTo("murat@mail.com")
        assertThat(entity.role).isEqualTo("admin")
    }

    @Test
    fun `toLoginEntity should return empty strings when fields are null`() {
        // GIVEN: Alanları null olan bir response
        val response = LoginResponse(token = null, user = null)

        // WHEN: Mapping fonksiyonu çağrıldığında
        val entity = response.toLoginEntity()

        // THEN: orEmpty() sayesinde tüm alanlar boş string olmalı (Crash olmamalı)
        assertThat(entity.token).isEmpty()
        assertThat(entity.userId).isEmpty()
        assertThat(entity.username).isEmpty()
        assertThat(entity.email).isEmpty()
        assertThat(entity.role).isEmpty()
    }

    @Test
    fun `toLoginEntity should handle partially null user data`() {
        // GIVEN: User objesi var ama içindeki alanlar null
        val response = LoginResponse(
            token = "token",
            user = LoginResponse.User(id = null, username = null, email = null, role = null)
        )

        // WHEN: Mapping yapıldığında
        val entity = response.toLoginEntity()

        // THEN: Sadece token dolu, diğerleri boş string olmalı
        assertThat(entity.token).isEqualTo("token")
        assertThat(entity.userId).isEmpty()
        assertThat(entity.username).isEmpty()
    }
}