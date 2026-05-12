@file:OptIn(ExperimentalLayoutApi::class, ExperimentalMaterial3Api::class)

package com.mindmatrix.togalugombe.presentation.screens.artistconnect

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material.icons.outlined.Star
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.mindmatrix.togalugombe.R
import com.mindmatrix.togalugombe.domain.model.Booking
import com.mindmatrix.togalugombe.domain.model.Product
import com.mindmatrix.togalugombe.domain.model.ProductType
import com.mindmatrix.togalugombe.presentation.components.AppTopBar
import com.mindmatrix.togalugombe.presentation.screens.settings.SettingsViewModel
import com.mindmatrix.togalugombe.presentation.theme.*
import com.mindmatrix.togalugombe.util.AppLanguage
import com.mindmatrix.togalugombe.util.ImageUtils
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun ArtistConnectScreen(
    onBack: () -> Unit,
    vm: ArtistConnectViewModel = hiltViewModel(),
    settingsVm: SettingsViewModel = hiltViewModel()
) {
    val workshops by vm.workshops.collectAsState()
    val miniatures by vm.miniatures.collectAsState()
    val bookings by vm.bookings.collectAsState()
    val activeProduct by vm.activeProduct.collectAsState()
    val toast by vm.toast.collectAsState()
    val lang by settingsVm.language.collectAsState()
    val snackbar = remember { SnackbarHostState() }
    val context = LocalContext.current

    LaunchedEffect(toast) {
        toast?.let { event ->
            val msg = when (event) {
                is ToastEvent.Success -> context.getString(event.messageRes)
                is ToastEvent.Error -> if (event.messageRes > 0) context.getString(event.messageRes) else event.fallback
            }
            snackbar.showSnackbar(msg)
            vm.consumeToast()
        }
    }

    Scaffold(
        topBar = { AppTopBar(stringResource(R.string.artist_connect_title), onBack) },
        snackbarHost = { SnackbarHost(snackbar) },
        containerColor = BgDeepNavy
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(bottom = 32.dp)
        ) {
            // Section 1: Workshops
            item {
                SectionHeader(
                    title = "Workshops",
                    subtitle = "Learn the art of puppet making from masters",
                    icon = Icons.Default.CalendarMonth
                )
                WorkshopSection(workshops, lang, vm::openBookingFor)
            }

            // Section 2: Shop Puppets
            item {
                SectionHeader(
                    title = "Shop Puppets",
                    subtitle = "Support artisans and bring traditional art home",
                    icon = Icons.Default.ShoppingBag
                )
                ShopSection(miniatures, lang, vm::openBookingFor)
            }

            // Section 3: My Activity
            if (bookings.isNotEmpty()) {
                item {
                    SectionHeader(
                        title = "My Activity",
                        subtitle = "History of your cultural interactions",
                        icon = Icons.Default.History
                    )
                }
                items(bookings) { booking ->
                    val product = (workshops + miniatures).find { it.id == booking.productId }
                    ActivityCard(booking, product, lang)
                }
            }
        }
    }

    if (activeProduct != null) {
        ModalBottomSheet(
            onDismissRequest = vm::closeBookingSheet,
            sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
            containerColor = CardNavy,
            scrimColor = Color.Black.copy(alpha = 0.8f)
        ) {
            BookingForm(
                product = activeProduct!!,
                lang = lang,
                onCancel = vm::closeBookingSheet,
                onConfirm = { name, phone, qty -> vm.submitBooking(name, phone, qty) }
            )
        }
    }
}

@Composable
private fun SectionHeader(title: String, subtitle: String, icon: androidx.compose.ui.graphics.vector.ImageVector) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 20.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = OrangeAccent,
                modifier = Modifier.size(20.dp)
            )
            Spacer(Modifier.width(10.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                color = OrangeAccent,
                fontWeight = FontWeight.Bold
            )
        }
        Text(
            text = subtitle,
            style = MaterialTheme.typography.bodySmall,
            color = Color.Gray,
            modifier = Modifier.padding(top = 4.dp)
        )
    }
}

@Composable
private fun WorkshopSection(items: List<Product>, lang: AppLanguage, onClick: (Product) -> Unit) {
    LazyRow(
        contentPadding = PaddingValues(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier.padding(bottom = 12.dp)
    ) {
        items(items) { product ->
            WorkshopCard(product, lang, onClick)
        }
    }
}

@Composable
private fun WorkshopCard(product: Product, lang: AppLanguage, onClick: (Product) -> Unit) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(if (isPressed) 0.98f else 1f, label = "scale")

    val imageModel = ImageUtils.rememberImageModel(product.imageUrl)

    Card(
        modifier = Modifier
            .width(300.dp)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .clickable(interactionSource = interactionSource, indication = null) { onClick(product) },
        colors = CardDefaults.cardColors(containerColor = CardNavy),
        shape = RoundedCornerShape(8.dp),
        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.05f))
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                    AsyncImage(
                        model = imageModel,
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(40.dp)
                            .clip(RoundedCornerShape(4.dp))
                    )
                    Spacer(Modifier.width(12.dp))
                    Text(
                        text = if (lang == AppLanguage.KANNADA) product.titleKn else product.titleEn,
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Outlined.Star, null, tint = OrangeAccent, modifier = Modifier.size(16.dp))
                    Text(" 4.9", color = OrangeAccent, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                }
            }
            
            Text(
                text = if (lang == AppLanguage.KANNADA) product.descriptionKn else product.descriptionEn,
                style = MaterialTheme.typography.bodySmall,
                color = Color.Gray,
                modifier = Modifier.padding(top = 2.dp)
            )

            Spacer(Modifier.height(16.dp))

            val details = when(product.titleEn) {
                "Puppet Making Basics" -> listOf(Icons.Outlined.CalendarMonth to "May 25, 2026", Icons.Outlined.Schedule to "3 hours", Icons.Outlined.LocationOn to "Bangalore Art Centre")
                "Leather Curing & Dyeing" -> listOf(Icons.Outlined.CalendarMonth to "June 2, 2026", Icons.Outlined.Schedule to "4 hours", Icons.Outlined.LocationOn to "Traditional Arts Hub")
                "Shadow Theater Performance" -> listOf(Icons.Outlined.CalendarMonth to "June 10, 2026", Icons.Outlined.Schedule to "2 hours", Icons.Outlined.LocationOn to "Cultural Academy")
                "Traditional Storytelling" -> listOf(Icons.Outlined.CalendarMonth to "June 18, 2026", Icons.Outlined.Schedule to "2.5 hours", Icons.Outlined.LocationOn to "Folk Museum")
                else -> listOf(Icons.Outlined.CalendarMonth to "TBD", Icons.Outlined.Schedule to "TBD", Icons.Outlined.LocationOn to "TBD")
            }

            details.forEach { (icon, text) ->
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(vertical = 4.dp)) {
                    Icon(icon, null, tint = Color.Gray, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(10.dp))
                    Text(text, color = Color.Gray, style = MaterialTheme.typography.bodySmall)
                }
            }

            Spacer(Modifier.height(20.dp))

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Column {
                    Text(
                        text = "₹${product.priceInr}",
                        color = OrangeAccent,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "5 spots left",
                        color = Color.Gray,
                        style = MaterialTheme.typography.labelSmall
                    )
                }
                Button(
                    onClick = { onClick(product) },
                    colors = ButtonDefaults.buttonColors(containerColor = OrangeAccent),
                    shape = RoundedCornerShape(4.dp),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
                ) {
                    Text("BOOK NOW", fontWeight = FontWeight.Bold, color = Color.Black, style = MaterialTheme.typography.labelMedium)
                }
            }
        }
    }
}

@Composable
private fun ShopSection(items: List<Product>, lang: AppLanguage, onClick: (Product) -> Unit) {
    Column(modifier = Modifier.padding(horizontal = 16.dp)) {
        items.chunked(2).forEach { rowItems ->
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                rowItems.forEach { product ->
                    ShopCard(product, lang, onClick, modifier = Modifier.weight(1f))
                }
                if (rowItems.size == 1) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
private fun ShopCard(product: Product, lang: AppLanguage, onClick: (Product) -> Unit, modifier: Modifier = Modifier) {
    val imageModel = ImageUtils.rememberImageModel(product.imageUrl)

    Card(
        modifier = modifier
            .clip(RoundedCornerShape(4.dp))
            .clickable { onClick(product) },
        colors = CardDefaults.cardColors(containerColor = CardNavy),
        shape = RoundedCornerShape(4.dp),
        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.05f))
    ) {
        Column {
            AsyncImage(
                model = imageModel,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f)
                    .clip(RoundedCornerShape(topStart = 4.dp, topEnd = 4.dp))
            )
            Column(Modifier.padding(12.dp)) {
                Text(
                    text = if (lang == AppLanguage.KANNADA) product.titleKn else product.titleEn,
                    style = MaterialTheme.typography.labelLarge,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = if (lang == AppLanguage.KANNADA) product.descriptionKn else product.descriptionEn,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray,
                    maxLines = 2,
                    modifier = Modifier.height(32.dp).padding(top = 4.dp),
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(12.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "₹${product.priceInr}",
                        color = OrangeAccent,
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.titleMedium
                    )
                    OutlinedButton(
                        onClick = { onClick(product) },
                        modifier = Modifier.height(30.dp),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = OrangeAccent),
                        border = BorderStroke(1.dp, OrangeAccent),
                        shape = RoundedCornerShape(4.dp),
                        contentPadding = PaddingValues(horizontal = 12.dp)
                    ) {
                        Text("BUY", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.labelSmall)
                    }
                }
            }
        }
    }
}

@Composable
private fun ActivityCard(booking: Booking, product: Product?, lang: AppLanguage) {
    val imageModel = ImageUtils.rememberImageModel(product?.imageUrl ?: "")

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp),
        colors = CardDefaults.cardColors(containerColor = CardNavy.copy(alpha = 0.5f)),
        shape = RoundedCornerShape(8.dp),
        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.05f))
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(4.dp))
            ) {
                AsyncImage(
                    model = imageModel,
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            }
            
            Spacer(Modifier.width(16.dp))
            
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = booking.productTitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = SimpleDateFormat("d MMM yyyy", Locale.getDefault()).format(Date(booking.createdAt)),
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray
                )
            }

            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = "₹${booking.totalInr}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = OrangeAccent,
                    fontWeight = FontWeight.Bold
                )
                Surface(
                    color = if (product?.type == ProductType.WORKSHOP) Color(0xFF4CAF50).copy(0.1f) else OrangeAccent.copy(0.1f),
                    shape = RoundedCornerShape(4.dp),
                    modifier = Modifier.padding(top = 4.dp)
                ) {
                    Text(
                        text = if (product?.type == ProductType.WORKSHOP) "BOOKED" else "PURCHASED",
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                        style = MaterialTheme.typography.labelSmall,
                        color = if (product?.type == ProductType.WORKSHOP) Color(0xFF81C784) else OrangeAccent,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
private fun BookingForm(product: Product, lang: AppLanguage, onCancel: () -> Unit, onConfirm: (String, String, Int) -> Unit) {
    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var qtyStr by remember { mutableStateOf("1") }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp)
            .navigationBarsPadding()
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            val imageModel = ImageUtils.rememberImageModel(product.imageUrl)
            AsyncImage(
                model = imageModel,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(8.dp))
            )
            Spacer(Modifier.width(16.dp))
            Column {
                Text(
                    text = if (lang == AppLanguage.KANNADA) product.titleKn else product.titleEn,
                    style = MaterialTheme.typography.titleLarge,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "₹${product.priceInr}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = OrangeAccent
                )
            }
        }

        Spacer(Modifier.height(24.dp))

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Your Name") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            colors = textFieldColors(),
            shape = RoundedCornerShape(8.dp)
        )

        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = phone,
            onValueChange = { phone = it.filter(Char::isDigit).take(10) },
            label = { Text("Phone Number") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            colors = textFieldColors(),
            shape = RoundedCornerShape(8.dp)
        )

        if (product.type == ProductType.MINIATURE) {
            Spacer(Modifier.height(16.dp))
            OutlinedTextField(
                value = qtyStr,
                onValueChange = { qtyStr = it.filter(Char::isDigit).take(2).ifEmpty { "1" } },
                label = { Text("Quantity") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                colors = textFieldColors(),
                shape = RoundedCornerShape(8.dp)
            )
        }

        Spacer(Modifier.height(32.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            OutlinedButton(
                onClick = onCancel,
                modifier = Modifier.weight(1f).height(48.dp),
                shape = RoundedCornerShape(8.dp),
                border = BorderStroke(1.dp, Color.White.copy(alpha = 0.2f)),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White)
            ) {
                Text("Cancel")
            }
            Button(
                onClick = { 
                    val qty = qtyStr.toIntOrNull()?.coerceAtLeast(1) ?: 1
                    onConfirm(name, phone, qty) 
                },
                modifier = Modifier.weight(1f).height(48.dp),
                colors = ButtonDefaults.buttonColors(containerColor = OrangeAccent),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text("Confirm", color = Color.Black, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
private fun textFieldColors() = OutlinedTextFieldDefaults.colors(
    focusedBorderColor = OrangeAccent,
    unfocusedBorderColor = Color.White.copy(alpha = 0.1f),
    focusedTextColor = Color.White,
    unfocusedTextColor = Color.White,
    focusedLabelColor = OrangeAccent,
    unfocusedLabelColor = Color.Gray,
    cursorColor = OrangeAccent
)