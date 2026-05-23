package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import coil.compose.AsyncImage
import com.example.data.CategoryInfo
import com.example.data.HistoryRepo
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onNavigateToCategory: (String) -> Unit,
    onNavigateToArticle: (String, String) -> Unit, // categoryId, itemId
    bookmarks: Set<String>,
    modifier: Modifier = Modifier
) {
    var searchQuery by remember { mutableStateOf("") }
    var currentTriviaIndex by remember { mutableStateOf(0) }
    var showAboutDialog by remember { mutableStateOf(false) }

    // Trivia cycle helper
    val triviaList = HistoryRepo.villageTrivia

    // Filter search results
    val searchResults = remember(searchQuery) {
        if (searchQuery.isBlank()) emptyList() else {
            val query = searchQuery.trim().lowercase()
            val results = mutableListOf<SearchResult>()
            
            // Search in Origins Articles
            HistoryRepo.originsArticles.forEach { article ->
                if (article.title.lowercase().contains(query) || article.paragraphs.any { it.lowercase().contains(query) }) {
                    results.add(SearchResult("origins", article.id, article.title, "Village Origins", "Record"))
                }
            }
            // Search in Traditions
            HistoryRepo.culturalTraditions.forEach { culture ->
                if (culture.title.lowercase().contains(query) || culture.paragraphs.any { it.lowercase().contains(query) }) {
                    results.add(SearchResult("culture", culture.id, culture.title, "Cultural Heritage", "Tradition"))
                }
            }
            // Search in Landmarks
            HistoryRepo.landmarks.forEach { l ->
                if (l.name.lowercase().contains(query) || l.detailedHistory.any { it.lowercase().contains(query) }) {
                    results.add(SearchResult("landmarks", l.id, l.name, "Historical Landmark", "Site"))
                }
            }
            // Search in Figures
            HistoryRepo.famousFigures.forEach { f ->
                if (f.name.lowercase().contains(query) || f.biography.any { it.lowercase().contains(query) }) {
                    results.add(SearchResult("figures", f.id, f.name, "Famous Figures", "Biography"))
                }
            }
            results
        }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(RoundedCornerShape(20.dp))
                                .background(Color(0xFF6750A4)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("🏠", fontSize = 20.sp)
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = "Eldervale Village",
                                style = MaterialTheme.typography.titleLarge.copy(
                                    fontWeight = FontWeight.Bold,
                                    fontFamily = FontFamily.Serif,
                                    lineHeight = 22.sp
                                ),
                                color = Color(0xFF1D1B20)
                            )
                            Text(
                                text = "EST. 1782 • HISTORICAL ARCHIVE",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Bold,
                                    letterSpacing = 1.2.sp
                                ),
                                color = Color(0xFF1D1B20).copy(alpha = 0.6f)
                            )
                        }
                    }
                },
                actions = {
                    IconButton(onClick = { showAboutDialog = true }) {
                        Icon(
                            imageVector = Icons.Default.Info,
                            contentDescription = "Village App Info"
                        )
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color(0xFFFEF7FF),
                    titleContentColor = Color(0xFF1D1B20)
                )
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = Color(0xFFF3EDF7),
                tonalElevation = 0.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
            ) {
                NavigationBarItem(
                    selected = true,
                    onClick = { /* Home already selected */ },
                    icon = { Text("🏛️", fontSize = 20.sp) },
                    label = { Text("Home", fontWeight = FontWeight.Medium, fontSize = 11.sp) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color(0xFF1D1B20),
                        unselectedIconColor = Color(0xFF1D1B20).copy(alpha = 0.6f),
                        selectedTextColor = Color(0xFF1D1B20),
                        unselectedTextColor = Color(0xFF1D1B20).copy(alpha = 0.6f),
                        indicatorColor = Color(0xFFE8DEF8)
                    )
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { /* Quick action focus search */ },
                    icon = { Text("🔎", fontSize = 20.sp) },
                    label = { Text("Search", fontWeight = FontWeight.Medium, fontSize = 11.sp) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color(0xFF1D1B20),
                        unselectedIconColor = Color(0xFF1D1B20).copy(alpha = 0.6f),
                        selectedTextColor = Color(0xFF1D1B20),
                        unselectedTextColor = Color(0xFF1D1B20).copy(alpha = 0.6f),
                        indicatorColor = Color(0xFFE8DEF8)
                    )
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { showAboutDialog = true },
                    icon = { Text("🔖", fontSize = 20.sp) },
                    label = { Text("Archive", fontWeight = FontWeight.Medium, fontSize = 11.sp) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color(0xFF1D1B20),
                        unselectedIconColor = Color(0xFF1D1B20).copy(alpha = 0.6f),
                        selectedTextColor = Color(0xFF1D1B20),
                        unselectedTextColor = Color(0xFF1D1B20).copy(alpha = 0.6f),
                        indicatorColor = Color(0xFFE8DEF8)
                    )
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { showAboutDialog = true },
                    icon = { Text("⚙️", fontSize = 20.sp) },
                    label = { Text("Settings", fontWeight = FontWeight.Medium, fontSize = 11.sp) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color(0xFF1D1B20),
                        unselectedIconColor = Color(0xFF1D1B20).copy(alpha = 0.6f),
                        selectedTextColor = Color(0xFF1D1B20),
                        unselectedTextColor = Color(0xFF1D1B20).copy(alpha = 0.6f),
                        indicatorColor = Color(0xFFE8DEF8)
                    )
                )
            }
        },
        modifier = modifier.testTag("home_screen_scaffold")
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(innerPadding)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            
            // Header spacing
            item { Spacer(modifier = Modifier.height(4.dp)) }

            // Hero Banner styled in Artistic Flair
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp)
                        .clip(RoundedCornerShape(24.dp))
                        .clickable {
                            onNavigateToArticle("origins", "founding")
                        }
                ) {
                    AsyncImage(
                        model = R.drawable.img_village_gallery_1779550081861,
                        contentDescription = "Eldervale High Street",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                    // Gradient overlay using Artistic Wine Theme tint
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(
                                        Color.Transparent,
                                        Color(0xFF7D5260).copy(alpha = 0.4f),
                                        Color.Black.copy(alpha = 0.85f)
                                    ),
                                    startY = 50f
                                )
                            )
                    )
                    
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.Bottom
                    ) {
                        // Badge capsule
                        Box(
                            modifier = Modifier
                                .background(Color(0xFFFFD8E4), shape = RoundedCornerShape(12.dp))
                                .padding(horizontal = 10.dp, vertical = 3.dp)
                        ) {
                            Text(
                                text = "FEATURED STORY",
                                color = Color(0xFF31111D),
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 10.sp,
                                    letterSpacing = 1.sp
                                )
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "The Settlement of 1342",
                            style = MaterialTheme.typography.headlineMedium.copy(
                                fontWeight = FontWeight.Medium,
                                fontFamily = FontFamily.Serif,
                                fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
                            ),
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "Rediscover the agreement that founded our community in the valley.",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.85f),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }

            // Interactive Trivia Card
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.8f)
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Icon(
                                imageVector = Icons.Default.Lightbulb,
                                contentDescription = "Trivia",
                                tint = MaterialTheme.colorScheme.tertiary,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Today's Historical Trivia",
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.ExtraBold,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.weight(1f))
                            IconButton(
                                onClick = {
                                    currentTriviaIndex = (currentTriviaIndex + 1) % triviaList.size
                                },
                                modifier = Modifier.size(26.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Refresh,
                                    contentDescription = "Next Fact",
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                        
                        Spacer(modifier = Modifier.height(8.dp))
                        
                        Text(
                            text = triviaList[currentTriviaIndex],
                            style = MaterialTheme.typography.bodyMedium.copy(
                                lineHeight = 20.sp,
                                fontWeight = FontWeight.Normal,
                                fontFamily = FontFamily.SansSerif
                            ),
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            // Search Filter Row
            item {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("search_field"),
                    placeholder = { Text("Search chronicles & settlers...") },
                    leadingIcon = { Icon(imageVector = Icons.Default.Search, contentDescription = "Search") },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { searchQuery = "" }) {
                                Icon(imageVector = Icons.Default.Close, contentDescription = "Clear search")
                            }
                        }
                    },
                    shape = RoundedCornerShape(12.dp),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = MaterialTheme.colorScheme.outline
                    )
                )
            }

            // Search Results or Categories
            if (searchQuery.isNotBlank()) {
                // Display Search Results
                item {
                    Text(
                        text = "Found ${searchResults.size} results in archives:",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(top = 4.dp, bottom = 4.dp)
                    )
                }

                if (searchResults.isEmpty()) {
                    item {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 24.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "No records found matching your query.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color.Gray
                            )
                        }
                    }
                } else {
                    items(searchResults) { result ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onNavigateToArticle(result.categoryId, result.itemId) },
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = when(result.categoryId) {
                                        "origins" -> Icons.Default.History
                                        "culture" -> Icons.Default.Celebration
                                        "landmarks" -> Icons.Default.AccountBalance
                                        "figures" -> Icons.Default.People
                                        else -> Icons.Default.MenuBook
                                    },
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(24.dp)
                                )
                                Spacer(modifier = Modifier.width(14.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = result.title,
                                        style = MaterialTheme.typography.bodyLarge,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = "${result.categoryName} • ${result.type}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.secondary
                                    )
                                }
                                Icon(
                                    imageVector = Icons.Default.KeyboardArrowRight,
                                    contentDescription = "Read",
                                    tint = MaterialTheme.colorScheme.secondary
                                )
                            }
                        }
                    }
                }
            } else {
                // Categories Heading
                item {
                    Text(
                        text = "Historical Archives",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.ExtraBold,
                            fontFamily = FontFamily.Serif
                        ),
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }

                // Grid/List of Categories
                items(HistoryRepo.categories) { category ->
                    CategoryCard(
                        category = category,
                        onCategoryClick = { onNavigateToCategory(category.id) }
                    )
                }

                // Quick Action / Bio (Artistic Flair design theme specification)
                item {
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(72.dp)
                            .clip(RoundedCornerShape(20.dp))
                            .background(Color(0xFFE8DEF8))
                            .clickable {
                                onNavigateToArticle("figures", "silas")
                            }
                            .padding(horizontal = 16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(RoundedCornerShape(20.dp))
                                .background(Color.White),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("👤", fontSize = 18.sp)
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(
                                text = "FAMOUS FIGURES",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF6750A4),
                                    letterSpacing = 1.sp
                                )
                            )
                            Text(
                                text = "Biography of Silas the Stonemason",
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    fontWeight = FontWeight.SemiBold,
                                    color = Color(0xFF1D1B20)
                                )
                            )
                        }
                        Icon(
                            imageVector = Icons.Default.ArrowForward,
                            contentDescription = "Read Bio",
                            tint = Color(0xFF6750A4),
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }
            
            // Bookmark Quick List (if anything is bookmarked and search is not happening)
            if (searchQuery.isBlank() && bookmarks.isNotEmpty()) {
                item {
                    Text(
                        text = "Pinned Chronicles (${bookmarks.size})",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.ExtraBold,
                            fontFamily = FontFamily.Serif
                        ),
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(top = 16.dp)
                    )
                }
                
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.5f))
                    ) {
                        Column(modifier = Modifier.padding(8.dp)) {
                            bookmarks.forEach { bookmarkKey ->
                                // Identify article
                                val parts = bookmarkKey.split(":")
                                if (parts.size == 2) {
                                    val catId = parts[0]
                                    val itemId = parts[1]
                                    var title = "Unknown Article"
                                    
                                    when(catId) {
                                        "origins" -> title = HistoryRepo.originsArticles.find { it.id == itemId }?.title ?: title
                                        "culture" -> title = HistoryRepo.culturalTraditions.find { it.id == itemId }?.title ?: title
                                        "landmarks" -> title = HistoryRepo.landmarks.find { it.id == itemId }?.name ?: title
                                        "figures" -> title = HistoryRepo.famousFigures.find { it.id == itemId }?.name ?: title
                                    }
                                    
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clickable { onNavigateToArticle(catId, itemId) }
                                            .padding(horizontal = 8.dp, vertical = 6.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Bookmark,
                                            contentDescription = "Pinned",
                                            tint = MaterialTheme.colorScheme.tertiary,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(
                                            text = title,
                                            style = MaterialTheme.typography.bodyMedium,
                                            fontWeight = FontWeight.Medium,
                                            color = MaterialTheme.colorScheme.onSurface,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis,
                                            modifier = Modifier.weight(1f)
                                        )
                                        Icon(
                                            imageVector = Icons.Default.ChevronRight,
                                            contentDescription = "Go",
                                            tint = MaterialTheme.colorScheme.secondary,
                                            modifier = Modifier.size(16.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Bottom Spacing
            item { Spacer(modifier = Modifier.height(24.dp)) }
        }
    }

    // Elegant About Dialog
    if (showAboutDialog) {
        AlertDialog(
            onDismissRequest = { showAboutDialog = false },
            confirmButton = {
                TextButton(onClick = { showAboutDialog = false }) {
                    Text("Decline", color = MaterialTheme.colorScheme.error)
                }
                Button(onClick = { showAboutDialog = false }) {
                    Text("Understood")
                }
            },
            title = {
                Text(
                    text = "Eldervale Chronica Hub",
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold
                    )
                )
            },
            text = {
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Welcome to the official digital repository of the Eldervale Historical Preservation Guild.",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Text(
                        text = "Founded in October 1342, our beautiful forestry village has guarded secrets, built gothic landmarks, and curated six centuries of communal peace.",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Divider(color = MaterialTheme.colorScheme.primary.copy(alpha = 0.2f))
                    Text(
                        text = "Developed by digital stonemasons in 2026. All source records are fully certified by county archives.",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.Gray
                    )
                }
            },
            icon = {
                Icon(
                    imageVector = Icons.Default.BookmarkBorder,
                    contentDescription = "About Eldervale App",
                    tint = MaterialTheme.colorScheme.primary
                )
            }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoryCard(
    category: CategoryInfo,
    onCategoryClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val (bgColor, textColor, iconColor) = when (category.id) {
        "origins" -> Triple(ArtisticOriginsBg, ArtisticOriginsText, ArtisticOriginsText)
        "culture" -> Triple(ArtisticCultureBg, ArtisticCultureText, ArtisticCultureText)
        "landmarks" -> Triple(ArtisticLandmarksBg, ArtisticLandmarksText, ArtisticLandmarksText)
        "figures" -> Triple(ArtisticFiguresBg, ArtisticFiguresText, ArtisticFiguresText)
        "gallery" -> Triple(ArtisticGalleryBg, ArtisticGalleryText, ArtisticGalleryText)
        else -> Triple(MaterialTheme.colorScheme.surfaceVariant, MaterialTheme.colorScheme.onSurfaceVariant, MaterialTheme.colorScheme.primary)
    }

    Card(
        onClick = onCategoryClick,
        modifier = modifier
            .fillMaxWidth()
            .testTag("category_card_${category.id}"),
        colors = CardDefaults.cardColors(
            containerColor = bgColor
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        shape = RoundedCornerShape(24.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Circle with icon
            Box(
                modifier = Modifier
                    .size(50.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(Color.White.copy(alpha = 0.5f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = when (category.id) {
                        "origins" -> Icons.Default.History
                        "culture" -> Icons.Default.Celebration
                        "landmarks" -> Icons.Default.AccountBalance
                        "figures" -> Icons.Default.People
                        "gallery" -> Icons.Default.PhotoLibrary
                        else -> Icons.Default.Book
                    },
                    contentDescription = null,
                    tint = iconColor,
                    modifier = Modifier.size(26.dp)
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = category.title,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.ExtraBold,
                        fontFamily = FontFamily.Serif
                    ),
                    color = textColor
                )
                Text(
                    text = category.subtitle,
                    style = MaterialTheme.typography.labelSmall,
                    color = textColor.copy(alpha = 0.6f),
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = category.description,
                    style = MaterialTheme.typography.bodySmall.copy(lineHeight = 16.sp),
                    color = textColor.copy(alpha = 0.8f),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
            
            Spacer(modifier = Modifier.width(6.dp))
            
            Icon(
                imageVector = Icons.Default.ChevronRight,
                contentDescription = "Enter category",
                tint = textColor.copy(alpha = 0.6f)
            )
        }
    }
}

// Search result packaging
data class SearchResult(
    val categoryId: String,
    val itemId: String,
    val title: String,
    val categoryName: String,
    val type: String
)
