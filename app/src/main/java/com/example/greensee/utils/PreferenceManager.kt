package com.example.greensee.utils

import android.content.Context
import android.content.SharedPreferences
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Preference manager for app settings
 * Handles SharedPreferences operations
 */
@Singleton
class PreferenceManager @Inject constructor(
    @ApplicationContext private val context: Context
) {
    
    private val prefs: SharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    
    companion object {
        private const val PREFS_NAME = "greensee_prefs"
        private const val KEY_FIRST_LAUNCH = "first_launch"
        private const val KEY_SELECTED_YEAR = "selected_year"
    }
    
    fun isFirstLaunch(): Boolean {
        return prefs.getBoolean(KEY_FIRST_LAUNCH, true)
    }
    
    fun setFirstLaunchCompleted() {
        prefs.edit().putBoolean(KEY_FIRST_LAUNCH, false).apply()
    }
    
    fun getSelectedYear(): Int {
        return prefs.getInt(KEY_SELECTED_YEAR, 2023)
    }
    
    fun setSelectedYear(year: Int) {
        prefs.edit().putInt(KEY_SELECTED_YEAR, year).apply()
    }
}




