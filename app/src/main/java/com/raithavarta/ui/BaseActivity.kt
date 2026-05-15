package com.raithavarta.ui

import android.content.Context
import androidx.appcompat.app.AppCompatActivity
import com.raithavarta.utils.LocaleHelper
import com.raithavarta.utils.PreferenceManager
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
abstract class BaseActivity : AppCompatActivity() {
    @Inject lateinit var preferenceManager: PreferenceManager

    override fun attachBaseContext(newBase: Context) {
        // We can't use @Inject here easily because attachBaseContext is called before Hilt injection.
        // But we can access SharedPreferences directly.
        val lang = newBase.getSharedPreferences("raitha_varta_prefs", Context.MODE_PRIVATE)
            .getString("language", "kn") ?: "kn"
        super.attachBaseContext(LocaleHelper.applyLocale(newBase, lang))
    }
}
