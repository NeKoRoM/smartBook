package com.smartbook.rs

import com.smartbook.rs.ui.formatReadingDuration
import org.junit.Assert.assertEquals
import org.junit.Test

class SettingsAndStatsTest {
    @Test
    fun buildsOnlyNonBlankByokConfigs() {
        val settings = AppSettings(
            sourceLang = "en",
            targetLang = "uk",
            deeplKey = "  dl-secret  ",
            openaiKey = "",
            claudeKey = "cl-secret",
            claudeModel = "claude-3-5-haiku-latest",
            openrouterKey = "   ",
        )
        val configs = buildFfiByokConfigs(settings)
        assertEquals(2, configs.size)
        assertEquals("deepl", configs[0].provider)
        assertEquals("dl-secret", configs[0].apiKey)
        assertEquals("claude", configs[1].provider)
        assertEquals("claude-3-5-haiku-latest", configs[1].model)
    }

    @Test
    fun formatsReadingDurationHumanReadably() {
        assertEquals("45s", formatReadingDuration(45))
        assertEquals("12m 5s", formatReadingDuration(725))
        assertEquals("2h 3m", formatReadingDuration(7384))
    }
}
