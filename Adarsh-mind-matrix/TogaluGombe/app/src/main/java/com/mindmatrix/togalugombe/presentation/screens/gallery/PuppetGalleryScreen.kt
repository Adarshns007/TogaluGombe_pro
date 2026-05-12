@file:OptIn(ExperimentalLayoutApi::class)

package com.mindmatrix.togalugombe.presentation.screens.gallery

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.mindmatrix.togalugombe.R
import com.mindmatrix.togalugombe.domain.model.Puppet
import com.mindmatrix.togalugombe.presentation.components.AppTopBar
import com.mindmatrix.togalugombe.presentation.screens.settings.SettingsViewModel
import com.mindmatrix.togalugombe.presentation.theme.*
import com.mindmatrix.togalugombe.util.AppLanguage
import com.mindmatrix.togalugombe.util.ImageUtils

@Composable
fun PuppetGalleryScreen(
    onBack: () -> Unit,
    onPuppetClick: (Long) -> Unit,
    vm: PuppetGalleryViewModel = hiltViewModel(),
    settingsVm: SettingsViewModel = hiltViewModel()
) {
    val puppets by vm.puppets.collectAsState()
    val lang by settingsVm.language.collectAsState()
    var selectedPuppet by remember { mutableStateOf<Puppet?>(null) }

    Scaffold(
        topBar = { AppTopBar(stringResource(R.string.gallery_title), onBack) },
        containerColor = BgDeepNavy
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding)) {
            Column(
                Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.AutoAwesome,
                        contentDescription = null,
                        tint = GoldPremium,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = stringResource(R.string.gallery_title),
                        style = MaterialTheme.typography.headlineSmall,
                        color = GoldPremium,
                        fontWeight = FontWeight.Bold
                    )
                }
                Text(
                    text = "Interactive Mythology Museum",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray,
                    modifier = Modifier.padding(top = 4.dp, bottom = 16.dp)
                )
                
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(puppets) { puppet ->
                        GalleryCard(puppet, lang) { selectedPuppet = puppet }
                    }
                }
            }

            if (selectedPuppet != null) {
                PuppetDetailDialog(
                    puppet = selectedPuppet!!,
                    lang = lang,
                    onDismiss = { selectedPuppet = null }
                )
            }
        }
    }
}

@Composable
private fun GalleryCard(puppet: Puppet, lang: AppLanguage, onClick: () -> Unit) {
    val imageModel = ImageUtils.rememberImageModel(puppet.imageUrl)

    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(if (isPressed) 0.95f else 1f, label = "scale")

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(220.dp)
            .clip(RoundedCornerShape(20.dp))
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick
            )
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            },
        colors = CardDefaults.cardColors(containerColor = CardNavy),
        shape = RoundedCornerShape(20.dp)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            AsyncImage(
                model = imageModel,
                contentDescription = puppet.nameEn,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize(),
                error = painterResource(R.drawable.puppet_placeholder),
                placeholder = painterResource(R.drawable.puppet_placeholder)
            )
            
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(Color.Transparent, Color.Black.copy(0.8f))
                        )
                    )
            )

            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .height(4.dp)
                    .background(GoldPremium.copy(alpha = 0.5f))
            )

            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(12.dp)
            ) {
                Text(
                    text = if (lang == AppLanguage.KANNADA) puppet.nameKn else puppet.nameEn,
                    style = MaterialTheme.typography.titleMedium,
                    color = GoldPremium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = if (lang == AppLanguage.KANNADA) puppet.symbolismKn else puppet.symbolismEn,
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.White.copy(alpha = 0.7f),
                    maxLines = 1
                )
            }
            
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = null,
                tint = Color.White.copy(alpha = 0.5f),
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(8.dp)
                    .size(20.dp)
            )
        }
    }
}

@Composable
private fun PuppetDetailDialog(puppet: Puppet, lang: AppLanguage, onDismiss: () -> Unit) {
    val imageModel = ImageUtils.rememberImageModel(puppet.imageUrl)

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.7f))
                .clickable { onDismiss() },
            contentAlignment = Alignment.Center
        ) {
            Card(
                modifier = Modifier
                    .fillMaxWidth(0.9f)
                    .fillMaxHeight(0.8f)
                    .clickable(enabled = false) { }
                    .clip(RoundedCornerShape(32.dp)),
                colors = CardDefaults.cardColors(containerColor = BgDeepNavy),
                shape = RoundedCornerShape(32.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 16.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                ) {
                    Box(modifier = Modifier.fillMaxWidth().height(300.dp)) {
                        AsyncImage(
                            model = imageModel,
                            contentDescription = puppet.nameEn,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize(),
                            error = painterResource(R.drawable.puppet_placeholder)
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
                        IconButton(
                            onClick = onDismiss,
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .padding(16.dp)
                                .background(Color.Black.copy(0.3f), CircleShape)
                        ) {
                            Icon(Icons.Default.Close, null, tint = Color.White)
                        }
                    }

                    Column(modifier = Modifier.padding(24.dp)) {
                        Text(
                            text = if (lang == AppLanguage.KANNADA) puppet.nameKn else puppet.nameEn,
                            style = MaterialTheme.typography.headlineMedium,
                            color = GoldPremium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (lang == AppLanguage.KANNADA) puppet.symbolismKn else puppet.symbolismEn,
                            style = MaterialTheme.typography.titleMedium,
                            color = OrangeAccent
                        )
                        
                        Spacer(modifier = Modifier.height(24.dp))
                        
                        Text(
                            text = "Symbolism",
                            style = MaterialTheme.typography.labelLarge,
                            color = GoldPremium
                        )
                        Text(
                            text = if (lang == AppLanguage.KANNADA) puppet.symbolismKn else puppet.symbolismEn,
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.White.copy(alpha = 0.8f)
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            text = "Mythology",
                            style = MaterialTheme.typography.labelLarge,
                            color = GoldPremium
                        )
                        Text(
                            text = if (lang == AppLanguage.KANNADA) puppet.descriptionKn else puppet.descriptionEn,
                            style = MaterialTheme.typography.bodyLarge,
                            lineHeight = 24.sp,
                            color = Color.White
                        )

                        Spacer(modifier = Modifier.height(24.dp))

                        Text(
                            text = "Powers & Abilities",
                            style = MaterialTheme.typography.labelLarge,
                            color = GoldPremium
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        
                        val powers = (if (lang == AppLanguage.KANNADA) puppet.powersKn else puppet.powersEn)
                            .split(",")
                            .map { it.trim() }
                        
                        FlowRow(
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
                        
                        Spacer(modifier = Modifier.height(32.dp))
                    }
                }
            }
        }
    }
}

@Composable
private fun FlowRow(
    modifier: Modifier = Modifier,
    content: @Composable FlowRowScope.() -> Unit
) {
    androidx.compose.foundation.layout.FlowRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.Start,
        verticalArrangement = Arrangement.Top,
        content = content
    )
}
