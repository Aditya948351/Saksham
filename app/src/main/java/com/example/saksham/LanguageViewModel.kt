package com.example.saksham

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import java.util.Locale

class LanguageViewModel : ViewModel() {

    private val _locale = MutableStateFlow(Locale.ENGLISH)
    val locale: StateFlow<Locale> = _locale

    fun onLanguageChange(locale: Locale) {
        _locale.value = locale
    }
}
