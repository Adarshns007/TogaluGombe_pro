@file:OptIn(ExperimentalLayoutApi::class)

package com.mindmatrix.togalugombe.presentation.screens.gallery

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.mindmatrix.togalugombe.R
import com.mindmatrix.togalugombe.domain.model.Puppet
import com.mindmatrix.togalugombe.presentation.components.AppTopBar
import com.mindmatrix.togalugombe.presentation.components.LoadingIndicator
import com.mindmatrix.togalugombe.presentation.screens.settings.SettingsViewModel
import com.mindmatrix.togalugombe.presentation.theme.*
import com.mindmatrix.togalugombe.util.AppLanguage

@Composable
fun PuppetDetailScreen(
    onBack: () -> Unit,
    vm: PuppetDetailViewModel = hiltViewModel(),
    settingsVm: SettingsViewModel = hiltViewModel()
) {
    val puppet by vm.puppet.collectAsState()
    val lang by settingsVm.language.collectAsState()

    Scaffold(
        topBar = {
            AppTopBar(
                title = puppet?.let { if (lang == AppLanguage.KANNADA) it.nameKn else it.nameEn }
                    ?: stringResource(R.string.gallery_title),
                onBack = onBack
            )
        },
        containerColor = BgDeepNavy
    ) { padding ->
        val p = puppet
        if (p == null) {
            LoadingIndicator(Modifier.padding(padding))
            return@Scaffold
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
        ) {
            Box(modifier = Modifier.fillMaxWidth().height(400.dp)) {
                AsyncImage(
                    model = p.imageUrl, // Handled by coil with res: support in app
                    contentDescription = p.nameEn,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize(),
                    error = androidx.compose.ui.res.painterResource(R.drawable.puppet_placeholder)
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(Color.Transparent, BgDeepNavy)
                            )
                        )
                )
            }

            Column(modifier = Modifier.padding(24.dp)) {
                Text(
                    text = if (lang == AppLanguage.KANNADA) p.nameKn else p.nameEn,
                    style = MaterialTheme.typography.headlineLarge,
                    color = GoldPremium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = if (lang == AppLanguage.KANNADA) p.symbolismKn else p.symbolismEn,
                    style = MaterialTheme.typography.titleLarge,
                    color = OrangeAccent
                )
                
                Spacer(modifier = Modifier.height(32.dp))
                
                DetailSection(
                    title = "Symbolism",
                    content = if (lang == AppLanguage.KANNADA) p.symbolismKn else p.symbolismEn
                )

                Spacer(modifier = Modifier.height(24.dp))

                DetailSection(
                    title = "Mythology",
                    content = if (lang == AppLanguage.KANNADA) p.descriptionKn else p.descriptionEn
                )

                Spacer(modifier = Modifier.height(32.dp))

                Text(
                    text = "Powers & Abilities",
                    style = MaterialTheme.typography.labelLarge,
                    color = GoldPremium
                )
                Spacer(modifier = Modifier.height(12.dp))
                
                val powers = (if (lang == AppLanguage.KANNADA) p.powersKn else p.powersEn)
                    .split(",")
                    .map { it.trim() }
                
                FlowRowDetail(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    powers.forEach { power ->
                        SuggestionChip(
                            onClick = { },
                            label = { Text(power) },
                            colors = SuggestionChipDefaults.suggestionChipColors(
                                containerColor = OrangeAccent.copy(alpha = 0.1f),
                                labelColor = OrangeAccent
                            ),
                            border = SuggestionChipDefaults.suggestionChipBorder(
                                borderColor = OrangeAccent.copy(alpha = 0.5f),
                                enabled = true
                            ),
                            modifier = Modifier.padding(end = 8.dp, bottom = 8.dp)
                        )
                    }
                }
                
                Spacer(modifier = Modifier.height(48.dp))
            }
        }
    }
}

@Composable
private fun DetailSection(title: String, content: String) {
    Column {
        Text(
            text = title,
            style = MaterialTheme.typography.labelLarge,
            color = GoldPremium
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = content,
            style = MaterialTheme.typography.bodyLarge,
            lineHeight = 26.sp,
            color = Color.White.copy(alpha = 0.9f)
        )
    }
}

@Composable
private fun FlowRowDetail(
    modifier: Modifier = Modifier,
    content: @Composable FlowRowScope.() -> Unit
) {
    FlowRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.Start,
        verticalArrangement = Arrangement.Top,
        content = content
    )
}
