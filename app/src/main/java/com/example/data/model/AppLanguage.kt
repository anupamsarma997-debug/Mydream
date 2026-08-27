package com.example.data.model

import java.util.Locale

enum class AppLanguage(
    val code: String,
    val displayName: String,
    val nativeName: String,
    val flagEmoji: String,
    val locale: Locale
) {
    ENGLISH(
        code = "en",
        displayName = "English",
        nativeName = "English",
        flagEmoji = "🇺🇸",
        locale = Locale.US
    ),
    HINDI(
        code = "hi",
        displayName = "Hindi",
        nativeName = "हिन्दी",
        flagEmoji = "🇮🇳",
        locale = Locale("hi", "IN")
    ),
    ASSAMESE(
        code = "as",
        displayName = "Assamese",
        nativeName = "অসমীয়া",
        flagEmoji = "🇮🇳",
        locale = Locale("as", "IN")
    ),
    BENGALI(
        code = "bn",
        displayName = "Bengali",
        nativeName = "বাংলা",
        flagEmoji = "🇮🇳",
        locale = Locale("bn", "IN")
    ),
    SPANISH(
        code = "es",
        displayName = "Spanish",
        nativeName = "Español",
        flagEmoji = "🇪🇸",
        locale = Locale("es", "ES")
    ),
    GERMAN(
        code = "de",
        displayName = "German",
        nativeName = "Deutsch",
        flagEmoji = "🇩🇪",
        locale = Locale.GERMAN
    ),
    FRENCH(
        code = "fr",
        displayName = "French",
        nativeName = "Français",
        flagEmoji = "🇫🇷",
        locale = Locale.FRENCH
    ),
    JAPANESE(
        code = "ja",
        displayName = "Japanese",
        nativeName = "日本語",
        flagEmoji = "🇯🇵",
        locale = Locale.JAPANESE
    );

    companion object {
        fun fromCode(code: String): AppLanguage {
            return entries.find { it.code.equals(code, ignoreCase = true) } ?: ENGLISH
        }
    }
}
