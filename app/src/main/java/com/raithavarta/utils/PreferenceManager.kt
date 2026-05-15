package com.raithavarta.utils

import android.content.Context
import android.content.SharedPreferences
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PreferenceManager @Inject constructor(@ApplicationContext context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("raitha_varta_prefs", Context.MODE_PRIVATE)

    companion object {
        private const val KEY_LANGUAGE = "language"
        private const val KEY_DISTRICT = "district"
        private const val KEY_NOTIFICATION_TIME = "notification_time"
        private const val KEY_IS_LOGGED_IN = "is_logged_in"
        private const val KEY_USER_NAME = "user_name"
        private const val KEY_USER_PHONE = "user_phone"
        private const val KEY_USER_PHOTO = "user_photo"
        private const val KEY_VILLAGE = "village"
        private const val KEY_LAND_SIZE = "land_size"
        private const val KEY_PRIMARY_CROP = "primary_crop"
        private const val KEY_EXPERIENCE = "experience"
        const val LANG_EN = "en"
        const val LANG_KN = "kn"
    }

    fun clearUserData() {
        prefs.edit()
            .remove(KEY_USER_NAME)
            .remove(KEY_USER_PHONE)
            .remove(KEY_USER_PHOTO)
            .remove(KEY_IS_LOGGED_IN)
            .remove(KEY_VILLAGE)
            .remove(KEY_LAND_SIZE)
            .remove(KEY_PRIMARY_CROP)
            .remove(KEY_EXPERIENCE)
            .apply()
    }

    var village: String
        get() = prefs.getString(KEY_VILLAGE, "") ?: ""
        set(value) = prefs.edit().putString(KEY_VILLAGE, value).apply()

    var landSize: String
        get() = prefs.getString(KEY_LAND_SIZE, "") ?: ""
        set(value) = prefs.edit().putString(KEY_LAND_SIZE, value).apply()

    var primaryCrop: String
        get() = prefs.getString(KEY_PRIMARY_CROP, "") ?: ""
        set(value) = prefs.edit().putString(KEY_PRIMARY_CROP, value).apply()

    var experience: String
        get() = prefs.getString(KEY_EXPERIENCE, "") ?: ""
        set(value) = prefs.edit().putString(KEY_EXPERIENCE, value).apply()

    var userPhoto: String?
        get() = prefs.getString(KEY_USER_PHOTO, null)
        set(value) = prefs.edit().putString(KEY_USER_PHOTO, value).apply()

    var userName: String
        get() = prefs.getString(KEY_USER_NAME, "Farmer") ?: "Farmer"
        set(value) = prefs.edit().putString(KEY_USER_NAME, value).apply()

    var userPhone: String
        get() = prefs.getString(KEY_USER_PHONE, "") ?: ""
        set(value) = prefs.edit().putString(KEY_USER_PHONE, value).apply()

    var isLoggedIn: Boolean
        get() = prefs.getBoolean(KEY_IS_LOGGED_IN, false)
        set(value) = prefs.edit().putBoolean(KEY_IS_LOGGED_IN, value).apply()

    var language: String
        get() = prefs.getString(KEY_LANGUAGE, LANG_KN) ?: LANG_KN
        set(value) = prefs.edit().putString(KEY_LANGUAGE, value).apply()

    var district: String
        get() = prefs.getString(KEY_DISTRICT, "Mandya") ?: "Mandya"
        set(value) = prefs.edit().putString(KEY_DISTRICT, value).apply()

    var notificationTime: String
        get() = prefs.getString(KEY_NOTIFICATION_TIME, "06:30 AM") ?: "06:30 AM"
        set(value) = prefs.edit().putString(KEY_NOTIFICATION_TIME, value).apply()
}
