package com.example.data

import android.content.Context
import android.content.SharedPreferences
import com.example.model.AppLanguage

class AtlasPreferences(context: Context) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences("atlas_104_prefs", Context.MODE_PRIVATE)

    fun getCompletedLabs(): Set<Int> {
        val raw = prefs.getStringSet(KEY_DONE_LABS, emptySet()).orEmpty()
        return raw.mapNotNull { it.toIntOrNull() }.toSet()
    }

    fun setCompletedLabs(ids: Set<Int>) {
        prefs.edit().putStringSet(KEY_DONE_LABS, ids.map { it.toString() }.toSet()).apply()
    }

    fun getBookmarks(): Set<Int> {
        val raw = prefs.getStringSet(KEY_BOOKMARKS, emptySet()).orEmpty()
        return raw.mapNotNull { it.toIntOrNull() }.toSet()
    }

    fun setBookmarks(ids: Set<Int>) {
        prefs.edit().putStringSet(KEY_BOOKMARKS, ids.map { it.toString() }.toSet()).apply()
    }

    fun isDarkMode(): Boolean = prefs.getBoolean(KEY_DARK_MODE, false)

    fun setDarkMode(enabled: Boolean) {
        prefs.edit().putBoolean(KEY_DARK_MODE, enabled).apply()
    }

    fun getLanguage(): AppLanguage {
        val code = prefs.getString(KEY_LANGUAGE, AppLanguage.AR.code)
        return AppLanguage.entries.firstOrNull { it.code == code } ?: AppLanguage.AR
    }

    fun setLanguage(language: AppLanguage) {
        prefs.edit().putString(KEY_LANGUAGE, language.code).apply()
    }

    companion object {
        private const val KEY_DONE_LABS = "done_labs"
        private const val KEY_BOOKMARKS = "bookmarks"
        private const val KEY_DARK_MODE = "dark_mode"
        private const val KEY_LANGUAGE = "app_language"
    }
}
