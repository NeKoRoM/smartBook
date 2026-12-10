package com.smartbook.rs.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

private val ONBOARDING_LANGS = listOf(
    "en" to "English",
    "de" to "Deutsch",
    "fr" to "Français",
    "es" to "Español",
    "it" to "Italiano",
    "pl" to "Polski",
    "pt" to "Português",
    "uk" to "Українська",
)

/** First-launch language onboarding sheet mirroring fragment_onboarding.xml. */
@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun OnboardingSheet(
    initialSourceLang: String,
    initialTargetLang: String,
    onComplete: (sourceLang: String, targetLang: String) -> Unit,
    onSkip: () -> Unit,
) {
    var sourceLang by remember { mutableStateOf(initialSourceLang) }
    var targetLang by remember { mutableStateOf(initialTargetLang) }
    val sameLang = sourceLang == targetLang

    ModalBottomSheet(onDismissRequest = onSkip) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(
                text = "Welcome to SmartBook",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
            )
            Text(
                text = "What book language do you want to read?",
                style = MaterialTheme.typography.titleSmall,
                color = SmartBookColors.GrayText,
            )
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                ONBOARDING_LANGS.forEach { (code, name) ->
                    FilterChip(
                        selected = sourceLang == code,
                        onClick = { sourceLang = code },
                        label = { Text(name) },
                    )
                }
            }

            HorizontalDivider(thickness = 0.5.dp, color = SmartBookColors.CardBorder)

            Text(
                text = "Translation language",
                style = MaterialTheme.typography.titleSmall,
                color = SmartBookColors.GrayText,
            )
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                ONBOARDING_LANGS.forEach { (code, name) ->
                    FilterChip(
                        selected = targetLang == code,
                        onClick = { targetLang = code },
                        label = { Text(name) },
                    )
                }
            }

            if (sameLang) {
                Text(
                    text = "Book language and translation language should be different.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.error,
                )
            }

            Button(
                enabled = !sameLang,
                onClick = { onComplete(sourceLang, targetLang) },
                colors = ButtonDefaults.buttonColors(containerColor = SmartBookColors.BrandBlue),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text("Continue")
            }
            TextButton(
                onClick = onSkip,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text("Skip", color = SmartBookColors.GrayText)
            }
            Spacer(Modifier.height(8.dp))
        }
    }
}
