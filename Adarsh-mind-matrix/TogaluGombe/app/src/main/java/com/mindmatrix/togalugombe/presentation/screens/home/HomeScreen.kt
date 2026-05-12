package com.mindmatrix.togalugombe.presentation.screens.home

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.mindmatrix.togalugombe.R
import com.mindmatrix.togalugombe.presentation.theme.*

@Composable
fun HomeScreen(
    onLiveAssist: () -> Unit,
    onGallery: () -> Unit,
    onArtistConnect: () -> Unit,
    onHistory: () -> Unit,
    onSettings: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(BgDeepNavy, Color(0xFF0F172A))
                )
            )
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            HeroBanner(onSettings = onSettings)
            
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 20.dp)
            ) {
                Spacer(Modifier.height(24.dp))
                
                Text(
                    text = "Explore the Epics",
                    style = MaterialTheme.typography.headlineSmall.copy(
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 0.5.sp
                    ),
                    color = Color.White
                )
                Text(
                    text = "Journey through traditional shadow puppetry",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray
                )
                
                Spacer(Modifier.height(24.dp))

                val menuItems = listOf(
                    HomeMenuItem(
                        title = stringResource(R.string.menu_live_assist),
                        subtitle = stringResource(R.string.menu_live_assist_sub),
                        icon = Icons.Default.TheaterComedy,
                        onClick = onLiveAssist,
                        accentColor = GoldPremium
                    ),
                    HomeMenuItem(
                        title = stringResource(R.string.menu_puppet_gallery),
                        subtitle = stringResource(R.string.menu_puppet_gallery_sub),
                        icon = Icons.Default.Collections,
                        onClick = onGallery,
                        accentColor = OrangeAccent
                    ),
                    HomeMenuItem(
                        title = stringResource(R.string.menu_artist_connect),
                        subtitle = stringResource(R.string.menu_artist_connect_sub),
                        icon = Icons.Default.Handyman,
                        onClick = onArtistConnect,
                        accentColor = Color(0xFF38BDF8)
                    ),
                    HomeMenuItem(
                        title = stringResource(R.string.menu_history_feed),
                        subtitle = stringResource(R.string.menu_history_feed_sub),
                        icon = Icons.Default.AutoStories,
                        onClick = onHistory,
                        accentColor = Color(0xFF4ADE80)
                    )
                )

                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    contentPadding = PaddingValues(bottom = 32.dp)
                ) {
                    items(menuItems) { item ->
                        PremiumHomeCard(item)
                    }
                }
            }
        }
    }
}

@Composable
private fun HeroBanner(onSettings: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(260.dp)
    ) {
        AsyncImage(
            model = "https://images.unsplash.com/photo-1582555172866-f73bb12a2ab3?auto=format&fit=crop&q=80&w=1000",
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
        
        // Gradient overlay for readability and depth
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.Transparent,
                            BgDeepNavy.copy(alpha = 0.5f),
                            BgDeepNavy
                        )
                    )
                )
        )

        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(20.dp)
        ) {
            Text(
                text = "Togalu Gombe",
                style = MaterialTheme.typography.displaySmall.copy(
                    fontWeight = FontWeight.Black,
                    letterSpacing = (-1).sp
                ),
                color = GoldPremium
            )
            Text(
                text = "Digital Shadow Theatre",
                style = MaterialTheme.typography.titleMedium,
                color = Color.White.copy(alpha = 0.8f)
            )
        }

        IconButton(
            onClick = onSettings,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(12.dp)
                .background(Color.Black.copy(0.3f), RoundedCornerShape(12.dp))
        ) {
            Icon(Icons.Default.Settings, null, tint = Color.White)
        }
    }
}

private data class HomeMenuItem(
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    val onClick: () -> Unit,
    val accentColor: Color
)

@Composable
private fun PremiumHomeCard(item: HomeMenuItem) {
    var isPressed by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(if (isPressed) 0.96f else 1f, label = "scale")
    
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(180.dp)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .clickable { 
                isPressed = true
                item.onClick() 
            }
            .shadow(
                elevation = 8.dp,
                shape = RoundedCornerShape(24.dp),
                spotColor = item.accentColor.copy(alpha = 0.25f)
            ),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = CardNavy)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .drawBehind {
                    // Subtle glow effect
                    drawCircle(
                        color = item.accentColor.copy(alpha = 0.05f),
                        radius = size.maxDimension / 2f,
                        center = center
                    )
                }
                .padding(20.dp)
        ) {
            Column(modifier = Modifier.align(Alignment.BottomStart)) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .background(item.accentColor.copy(alpha = 0.1f), RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = item.icon,
                        contentDescription = null,
                        tint = item.accentColor,
                        modifier = Modifier.size(24.dp)
                    )
                }
                
                Spacer(Modifier.height(16.dp))
                
                Text(
                    text = item.title,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = Color.White
                )
                Text(
                    text = item.subtitle,
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.Gray
                )
            }
        }
    }
}
