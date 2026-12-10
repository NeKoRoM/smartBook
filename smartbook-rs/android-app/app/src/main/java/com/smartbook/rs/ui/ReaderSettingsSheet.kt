package com.smartbook.rs.ui

import android.app.Activity
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlin.math.roundToInt

/** Bottom sheet for reader theme, font family, typography, and scroll/page mode settings. */
@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun ReaderSettingsSheet(
    preferences: ReaderPreferences,
    showParallel: Boolean,
    onPreferencesChange: (ReaderPreferences) -> Unit,
    onShowParallelChange: (Boolean) -> Unit,
    onDismiss: () -> Unit,
) {
    ModalBottomSheet(onDismissRequest = onDismiss) {
        val activity = LocalContext.current as? Activity
        var brightness by remember {
            mutableFloatStateOf(activity?.window?.attributes?.screenBrightness ?: -1f)
        }
        fun applyBrightness(value: Float) {
            brightness = value
            val win = activity?.window ?: return
            val lp = win.attributes
            lp.screenBrightness = value
            win.attributes = lp
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text("Reader Settings", style = MaterialTheme.typography.titleLarge)

            // Mirrors fragment_brightness.xml
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text("Brightness", style = MaterialTheme.typography.labelLarge)
                TextButton(onClick = { applyBrightness(-1f) }) {
                    Text("Reset", color = SmartBookColors.BrandBlue)
                }
            }
            Slider(
                value = if (brightness < 0f) 0.5f else brightness.coerceIn(0.05f, 1f),
                onValueChange = { applyBrightness(it.coerceIn(0.05f, 1f)) },
                valueRange = 0.05f..1f,
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text("Page-flip mode (Horizontal)")
                Switch(
                    checked = preferences.isPageMode,
                    onCheckedChange = { onPreferencesChange(preferences.copy(isPageMode = it)) },
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text("Show parallel translation")
                Switch(
                    checked = showParallel,
                    onCheckedChange = onShowParallelChange,
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text("Bionic Reading (bold prefixes)")
                Switch(
                    checked = preferences.bionicReading,
                    onCheckedChange = {
                        onPreferencesChange(preferences.copy(bionicReading = it))
                    },
                )
            }

            // Visual theme swatches mirroring include_theme.xml
            Text("Theme", style = MaterialTheme.typography.labelLarge)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                ReaderThemeMode.entries.forEach { mode ->
                    val selected = preferences.theme == mode
                    Surface(
                        onClick = { onPreferencesChange(preferences.copy(theme = mode)) },
                        color = mode.background,
                        shape = RoundedCornerShape(8.dp),
                        border = BorderStroke(
                            width = if (selected) 2.dp else 1.dp,
                            color = if (selected) SmartBookColors.BrandBlue else SmartBookColors.CardBorder,
                        ),
                        modifier = Modifier.weight(1f),
                    ) {
                        Text(
                            text = mode.label,
                            color = mode.textPrimary,
                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal,
                            style = MaterialTheme.typography.labelMedium,
                            modifier = Modifier.padding(vertical = 10.dp, horizontal = 4.dp),
                            textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                        )
                    }
                }
            }

            Text("Font", style = MaterialTheme.typography.labelLarge)
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                ReaderFontFamily.entries.forEach { family ->
                    FilterChip(
                        selected = preferences.fontFamily == family,
                        onClick = { onPreferencesChange(preferences.copy(fontFamily = family)) },
                        label = { Text(family.label) },
                    )
                }
            }

            Text("Font size: ${preferences.fontSizeSp.roundToInt()} sp")
            Slider(
                value = preferences.fontSizeSp,
                onValueChange = { onPreferencesChange(preferences.copy(fontSizeSp = it)) },
                valueRange = 13f..30f,
            )

            Text("Line spacing: ${"%.2f".format(preferences.lineHeightMultiplier)}x")
            Slider(
                value = preferences.lineHeightMultiplier,
                onValueChange = {
                    onPreferencesChange(preferences.copy(lineHeightMultiplier = it))
                },
                valueRange = 1.2f..1.9f,
            )

            Text("TTS speech speed: ${"%.2f".format(preferences.ttsSpeechRate)}x")
            Slider(
                value = preferences.ttsSpeechRate,
                onValueChange = {
                    onPreferencesChange(preferences.copy(ttsSpeechRate = it))
                },
                valueRange = 0.6f..1.8f,
            )

            Spacer(Modifier.height(12.dp))
        }
    }
}
