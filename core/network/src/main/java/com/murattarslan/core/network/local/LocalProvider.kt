package com.murattarslan.core.network.local

import android.content.Context
import androidx.core.content.edit
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LocalProvider @Inject constructor(
    @param:ApplicationContext val context: Context
) {

    var token: String
        get() = context.getSharedPreferences(AUTH_PREFERENCES_KEY, Context.MODE_PRIVATE)
            .getString(TOKEN_KEY, "") ?: ""
        set(value) {
            context.getSharedPreferences(AUTH_PREFERENCES_KEY, Context.MODE_PRIVATE)
                .edit {
                    putString(TOKEN_KEY, value)
                }
        }

    var role: String
        get() = context.getSharedPreferences(AUTH_PREFERENCES_KEY, Context.MODE_PRIVATE)
            .getString(ROLE_KEY, "") ?: ""
        set(value) {
            context.getSharedPreferences(AUTH_PREFERENCES_KEY, Context.MODE_PRIVATE)
                .edit {
                    putString(ROLE_KEY, value)
                }
        }

    var id: String
        get() = context.getSharedPreferences(AUTH_PREFERENCES_KEY, Context.MODE_PRIVATE)
            .getString(ID_KEY, "") ?: ""
        set(value) {
            context.getSharedPreferences(AUTH_PREFERENCES_KEY, Context.MODE_PRIVATE)
                .edit {
                    putString(ID_KEY, value)
                }
        }

    var name: String
        get() = context.getSharedPreferences(AUTH_PREFERENCES_KEY, Context.MODE_PRIVATE)
            .getString(NAME_KEY, "") ?: ""
        set(value) {
            context.getSharedPreferences(AUTH_PREFERENCES_KEY, Context.MODE_PRIVATE)
                .edit {
                    putString(NAME_KEY, value)
                }
        }

    var email: String
        get() = context.getSharedPreferences(AUTH_PREFERENCES_KEY, Context.MODE_PRIVATE)
            .getString(MAIL_KEY, "") ?: ""
        set(value) {
            context.getSharedPreferences(AUTH_PREFERENCES_KEY, Context.MODE_PRIVATE)
                .edit {
                    putString(MAIL_KEY, value)
                }
        }

    companion object {
        const val AUTH_PREFERENCES_KEY = "auth_preferences_key"
        const val TOKEN_KEY = "token_key"
        const val ROLE_KEY = "role_key"
        const val ID_KEY = "id_key"
        const val NAME_KEY = "name_key"
        const val MAIL_KEY = "mail_key"
    }

}