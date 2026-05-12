package com.mindmatrix.togalugombe.presentation.screens.liveassist

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.mindmatrix.togalugombe.R
import com.mindmatrix.togalugombe.domain.model.Play
import com.mindmatrix.togalugombe.domain.model.Scene
import com.mindmatrix.togalugombe.presentation.theme.*
import com.mindmatrix.togalugombe.util.AppLanguage
import com.mindmatrix.togalugombe.util.ImageUtils
import com.mindmatrix.togalugombe.presentation.screens.settings.SettingsViewModel
import kotlinx.coroutines.launch

@Composable
fun LiveAssistScreen(
    onBack: () -> Unit,
    vm: LiveAssistViewModel = hiltViewModel(),
    settingsVm: SettingsViewModel = hiltViewModel()
) {
    val plays by vm.plays.collectAsState()
    val selectedPlay by vm.selectedPlay.collectAsState()
    val scenes by vm.scenes.collectAsState()
    val lang by settingsVm.language.collectAsState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BgDeepNavy)
    ) {
        if (selectedPlay == null) {
            PlaySelection(
                plays = plays,
                lang = lang,
                onBack = onBack,
                onSelect = { vm.selectPlay(it) },
                settingsVm = settingsVm
            )
        } else {
            CinematicStorytelling(
                play = selectedPlay!!,
                scenes = scenes,
                lang = lang,
                onDeselect = { vm.deselectPlay() },
                onToggleLanguage = { 
                    settingsVm.toggleLanguage()
                }
            )
        }
    }
}

@Composable
private fun PlaySelection(
    plays: List<Play>,
    lang: AppLanguage,
    onBack: () -> Unit,
    onSelect: (Play) -> Unit,
    settingsVm: SettingsViewModel
) {
    Column(modifier = Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            IconButton(onClick = onBack, modifier = Modifier.background(Color.White.copy(0.1f), CircleShape)) {
                Icon(Icons.Default.ChevronLeft, null, tint = Color.White)
            }
            Text(
                "Choose an Epic",
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                color = GoldPremium
            )
            IconButton(onClick = { settingsVm.toggleLanguage() }, modifier = Modifier.background(Color.White.copy(0.1f), CircleShape)) {
                Icon(Icons.Default.Translate, null, tint = Color.White)
            }
        }

        LazyColumn(
            contentPadding = PaddingValues(20.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            items(plays) { play ->
                EpicCard(play, lang, onSelect)
            }
        }
    }
}

@Composable
private fun EpicCard(play: Play, lang: AppLanguage, onSelect: (Play) -> Unit) {
    val title = if (lang == AppLanguage.KANNADA) play.titleKn else play.titleEn
    val desc = if (lang == AppLanguage.KANNADA) play.descriptionKn else play.descriptionEn

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
            .clickable { onSelect(play) },
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = CardNavy)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            AsyncImage(
                model = play.coverUrl,
                contentDescription = title,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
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
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(20.dp)
            ) {
                Text(title, style = MaterialTheme.typography.headlineSmall, color = GoldPremium, fontWeight = FontWeight.Bold)
                Text(desc, style = MaterialTheme.typography.bodyMedium, color = Color.White.copy(alpha = 0.7f), maxLines = 2, overflow = TextOverflow.Ellipsis)
            }
        }
    }
}

@Composable
private fun CinematicStorytelling(
    play: Play,
    scenes: List<Scene>,
    lang: AppLanguage,
    onDeselect: () -> Unit,
    onToggleLanguage: () -> Unit
) {
    val pagerState = rememberPagerState(pageCount = { scenes.size })
    val scope = rememberCoroutineScope()

    Column(modifier = Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            IconButton(onClick = onDeselect, modifier = Modifier.background(Color.White.copy(0.1f), CircleShape)) {
                Icon(Icons.Default.ChevronLeft, null, tint = Color.White)
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    if (lang == AppLanguage.KANNADA) play.titleKn else play.titleEn,
                    style = MaterialTheme.typography.titleMedium,
                    color = GoldPremium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "Scene ${pagerState.currentPage + 1} of ${scenes.size}",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.Gray
                )
            }
            IconButton(onClick = onToggleLanguage, modifier = Modifier.background(Color.White.copy(0.1f), CircleShape)) {
                Icon(Icons.Default.Translate, null, tint = Color.White)
            }
        }

        if (scenes.isNotEmpty()) {
            HorizontalPager(
                state = pagerState,
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(horizontal = 30.dp),
                pageSpacing = 20.dp,
                verticalAlignment = Alignment.Top
            ) { page ->
                StoryPanel(scenes[page], lang)
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(30.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = { scope.launch { pagerState.animateScrollToPage(pagerState.currentPage - 1) } },
                    enabled = pagerState.currentPage > 0,
                    modifier = Modifier
                        .size(56.dp)
                        .background(if (pagerState.currentPage > 0) GoldPremium else Color.DarkGray, CircleShape)
                ) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = Color.Black)
                }

                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    repeat(scenes.size) { index ->
                        val color = if (pagerState.currentPage == index) GoldPremium else Color.Gray
                        Box(
                            modifier = Modifier
                                .size(if (pagerState.currentPage == index) 12.dp else 8.dp)
                                .background(color, CircleShape)
                        )
                    }
                }

                IconButton(
                    onClick = { scope.launch { pagerState.animateScrollToPage(pagerState.currentPage + 1) } },
                    enabled = pagerState.currentPage < scenes.size - 1,
                    modifier = Modifier
                        .size(56.dp)
                        .background(if (pagerState.currentPage < scenes.size - 1) GoldPremium else Color.DarkGray, CircleShape)
                ) {
                    Icon(Icons.AutoMirrored.Filled.ArrowForward, null, tint = Color.Black)
                }
            }
        }
    }
}

@Composable
private fun StoryPanel(scene: Scene, lang: AppLanguage) {
    val title = if (lang == AppLanguage.KANNADA) scene.titleKn else scene.titleEn
    val summary = if (lang == AppLanguage.KANNADA) scene.summaryKn else scene.summaryEn
    val imageModel = ImageUtils.rememberImageModel(scene.imageUrl)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .clip(RoundedCornerShape(32.dp))
            .background(CardNavy)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(0.6f)
        ) {
            AsyncImage(
                model = imageModel,
                contentDescription = title,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop,
                error = painterResource(R.drawable.puppet_placeholder),
                placeholder = painterResource(R.drawable.puppet_placeholder)
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(Color.Transparent, CardNavy.copy(alpha = 0.5f), CardNavy)
                        )
                    )
            )
        }

        Column(
            modifier = Modifier
                .weight(0.4f)
                .padding(24.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.headlineSmall,
                color = GoldPremium,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = summary,
                style = MaterialTheme.typography.bodyLarge,
                lineHeight = 28.sp,
                color = Color.White
            )
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
