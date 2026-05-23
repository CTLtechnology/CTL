package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import coil.compose.AsyncImage
import com.example.data.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoryListScreen(
    categoryId: String,
    onNavigateBack: () -> Unit,
    onNavigateToArticle: (String) -> Unit, // passes itemId
    modifier: Modifier = Modifier
) {
    val categoryInfo = remember(categoryId) {
        HistoryRepo.categories.find { it.id == categoryId }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = categoryInfo?.title ?: "Chronicles",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            fontFamily = FontFamily.Serif
                        )
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Return to Home"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        modifier = modifier.testTag("category_list_screen")
    ) { innerPadding ->
        
        if (categoryInfo == null) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                Text("Archive category not found.")
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background)
                    .padding(innerPadding)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Category Description Header
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.05f)
                        ),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = "HISTORICAL SECTOR",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 1.5.sp
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = categoryInfo.description,
                                style = MaterialTheme.typography.bodyMedium.copy(lineHeight = 20.sp),
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                // Sub-items based on categoryId
                when (categoryId) {
                    "origins" -> {
                        items(HistoryRepo.originsArticles) { article ->
                            ArticleRowCard(
                                title = article.title,
                                label = article.period,
                                subtitle = article.description,
                                imageResId = article.imageResId,
                                onClick = { onNavigateToArticle(article.id) }
                            )
                        }
                    }
                    "culture" -> {
                        items(HistoryRepo.culturalTraditions) { tradition ->
                            ArticleRowCard(
                                title = tradition.title,
                                label = tradition.traditionType,
                                subtitle = tradition.summary,
                                imageResId = tradition.imageResId,
                                onClick = { onNavigateToArticle(tradition.id) }
                            )
                        }
                    }
                    "landmarks" -> {
                        items(HistoryRepo.landmarks) { landmark ->
                            ArticleRowCard(
                                title = landmark.name,
                                label = "Established: ${landmark.yearEstablished}",
                                subtitle = landmark.description,
                                imageResId = landmark.imageResId,
                                onClick = { onNavigateToArticle(landmark.id) }
                            )
                        }
                    }
                    "figures" -> {
                        items(HistoryRepo.famousFigures) { figure ->
                            ArticleRowCard(
                                title = figure.name,
                                label = figure.lifeSpan,
                                subtitle = figure.role,
                                imageResId = figure.imageResId,
                                onClick = { onNavigateToArticle(figure.id) }
                            )
                        }
                    }
                }

                item { Spacer(modifier = Modifier.height(24.dp)) }
            }
        }
    }
}

@Composable
fun ArticleRowCard(
    title: String,
    label: String,
    subtitle: String,
    imageResId: Int?,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .testTag("article_row_card_${title.replace(" ", "_")}"),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)),
        shape = RoundedCornerShape(20.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Option image rendering
            if (imageResId != null) {
                AsyncImage(
                    model = imageResId,
                    contentDescription = title,
                    modifier = Modifier
                        .size(64.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color.Gray),
                    contentScale = ContentScale.Crop
                )
                Spacer(modifier = Modifier.width(16.dp))
            } else {
                Box(
                    modifier = Modifier
                        .size(64.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(MaterialTheme.colorScheme.secondary.copy(alpha = 0.1f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.MenuBook,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(24.dp)
                    )
                }
                Spacer(modifier = Modifier.width(16.dp))
            }

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = label.uppercase(),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.tertiary,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.Serif
                    ),
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            Icon(
                imageVector = Icons.Default.ChevronRight,
                contentDescription = "Read",
                tint = MaterialTheme.colorScheme.outline
            )
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ArticleDetailScreen(
    categoryId: String,
    itemId: String,
    onNavigateBack: () -> Unit,
    isBookmarked: Boolean,
    onToggleBookmark: () -> Unit,
    modifier: Modifier = Modifier
) {
    // Current font size state for user readability (persisted or dynamic locally)
    var readerFontSize by remember { mutableStateOf(18f) }
    var showFontSettings by remember { mutableStateOf(false) }

    // Retrieve data
    val detailsModel = remember(categoryId, itemId) {
        getArticleDetails(categoryId, itemId)
    }

    val scrollState = rememberScrollState()
    
    // Dynamic Reading Progress
    val scrollProgress = remember {
        derivedStateOf {
            if (scrollState.maxValue > 0) {
                scrollState.value.toFloat() / scrollState.maxValue.toFloat()
            } else {
                0f
            }
        }
    }

    Scaffold(
        topBar = {
            Column {
                TopAppBar(
                    title = {
                        Text(
                            text = detailsModel?.title?.take(18)?.let { if (detailsModel.title.length > 18) "$it..." else it } ?: "Eldervale Reader",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, fontFamily = FontFamily.Serif)
                        )
                    },
                    navigationIcon = {
                        IconButton(onClick = onNavigateBack) {
                            Icon(
                                imageVector = Icons.Default.ArrowBack,
                                contentDescription = "Back to List"
                            )
                        }
                    },
                    actions = {
                        // Font controls toggle button
                        IconButton(onClick = { showFontSettings = !showFontSettings }) {
                            Icon(
                                imageVector = Icons.Default.TextFormat,
                                contentDescription = "Adjust Font Size",
                                tint = if (showFontSettings) MaterialTheme.colorScheme.primary else LocalContentColor.current
                            )
                        }
                        // Pin Bookmark button
                        IconButton(onClick = onToggleBookmark) {
                            Icon(
                                imageVector = if (isBookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                                contentDescription = if (isBookmarked) "Unbookmark" else "Bookmark Article",
                                tint = if (isBookmarked) MaterialTheme.colorScheme.tertiary else LocalContentColor.current
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                        navigationIconContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                        actionIconContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                )

                // Indication of progress
                LinearProgressIndicator(
                    progress = { scrollProgress.value },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(3.dp),
                    color = MaterialTheme.colorScheme.tertiary,
                    trackColor = Color.Transparent,
                )
            }
        },
        modifier = modifier.testTag("article_detail_screen")
    ) { innerPadding ->
        if (detailsModel == null) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                Text("Story not found in archives.")
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background)
                    .padding(innerPadding)
            ) {
                // Interactive Font Setting Drawer Panel
                if (showFontSettings) {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .shadow(2.dp)
                            .padding(bottom = 1.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                        shape = RoundedCornerShape(0.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "READING FONT ADJUSTMENT",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = "${readerFontSize.toInt()} sp",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = "A",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Normal,
                                    modifier = Modifier.padding(end = 8.dp)
                                )
                                Slider(
                                    value = readerFontSize,
                                    onValueChange = { readerFontSize = it },
                                    valueRange = 14f..28f,
                                    steps = 7,  // 14, 16, 18, 20, 22, 24, 26, 28
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("font_size_slider"),
                                    colors = SliderDefaults.colors(
                                        thumbColor = MaterialTheme.colorScheme.primary,
                                        activeTrackColor = MaterialTheme.colorScheme.primary
                                    )
                                )
                                Text(
                                    text = "A+",
                                    fontSize = 22.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(start = 8.dp)
                                )
                            }
                        }
                    }
                }

                // Detail Scroller
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(scrollState)
                        .padding(horizontal = 20.dp, vertical = 16.dp)
                ) {
                    // Category Tag
                    Text(
                        text = detailsModel.sectionTag.uppercase(),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 1.5.sp
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    // Main Article Heading
                    Text(
                        text = detailsModel.title,
                        style = MaterialTheme.typography.headlineLarge.copy(
                            fontWeight = FontWeight.Bold,
                            fontFamily = FontFamily.Serif
                        ),
                        color = MaterialTheme.colorScheme.onBackground
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    // Secondary info
                    Text(
                        text = detailsModel.meta,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.secondary,
                        fontWeight = FontWeight.SemiBold
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    // High quality Image
                    if (detailsModel.imageResId != null) {
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(220.dp)
                                .shadow(2.dp),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            AsyncImage(
                                model = detailsModel.imageResId,
                                contentDescription = detailsModel.title,
                                modifier = Modifier.fillMaxSize(),
                                contentScale = ContentScale.Crop
                            )
                        }
                        Spacer(modifier = Modifier.height(24.dp))
                    }

                    // Section Details (Like Architect Style)
                    if (detailsModel.detailBullets.isNotEmpty()) {
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 18.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                detailsModel.detailBullets.forEach { (title, detail) ->
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(vertical = 4.dp)
                                    ) {
                                        Text(
                                            text = "$title: ",
                                            style = MaterialTheme.typography.bodySmall,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                        Text(
                                            text = detail,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                }
                            }
                        }
                    }

                    // Body Paragraphs (Respecting user-controlled Font Size!)
                    detailsModel.paragraphs.forEach { paragraph ->
                        Text(
                            text = paragraph,
                            style = MaterialTheme.typography.bodyLarge.copy(
                                fontSize = readerFontSize.sp,
                                lineHeight = (readerFontSize * 1.5).sp, // Adaptive line height
                                fontFamily = FontFamily.Serif,
                                textAlign = TextAlign.Justify
                            ),
                            color = MaterialTheme.colorScheme.onBackground,
                            modifier = Modifier.padding(bottom = 18.dp)
                        )
                    }

                    // Traditional custom box notes if present
                    if (detailsModel.customCaption != null) {
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 12.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiary.copy(alpha = 0.1f)),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Eco,
                                    contentDescription = "Pippin Info",
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(24.dp)
                                )
                                Spacer(modifier = Modifier.width(12.dp))
                                Column {
                                    Text(
                                        text = "REGIONAL ADVISORY",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    Text(
                                        text = detailsModel.customCaption,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(48.dp))
                }
            }
        }
    }
}

// Helper container for reading details from various categories
data class ArticleDetailsModel(
    val title: String,
    val meta: String,
    val sectionTag: String,
    val imageResId: Int?,
    val paragraphs: List<String>,
    val detailBullets: List<Pair<String, String>> = emptyList(),
    val customCaption: String? = null
)

private fun getArticleDetails(categoryId: String, itemId: String): ArticleDetailsModel? {
    return when (categoryId) {
        "origins" -> {
            val art = HistoryRepo.originsArticles.find { it.id == itemId } ?: return null
            ArticleDetailsModel(
                title = art.title,
                meta = "Period: ${art.period}",
                sectionTag = "Origins Chronicle",
                imageResId = art.imageResId,
                paragraphs = art.paragraphs
            )
        }
        "culture" -> {
            val c = HistoryRepo.culturalTraditions.find { it.id == itemId } ?: return null
            ArticleDetailsModel(
                title = c.title,
                meta = "Traditional Calendar: ${c.timing}",
                sectionTag = "Cultural Heritage",
                imageResId = c.imageResId,
                paragraphs = c.paragraphs,
                detailBullets = listOf(
                    "Tradition Type" to c.traditionType,
                    "Seasonal Alignment" to c.timing
                ),
                customCaption = c.customInstructions
            )
        }
        "landmarks" -> {
            val l = HistoryRepo.landmarks.find { it.id == itemId } ?: return null
            ArticleDetailsModel(
                title = l.name,
                meta = "Constructed: ${l.yearEstablished} • Location: ${l.location}",
                sectionTag = "Historical Landmark",
                imageResId = l.imageResId,
                paragraphs = l.detailedHistory,
                detailBullets = listOf(
                    "Architectural Style" to l.architecturalStyle,
                    "Geographic Bounds" to l.location,
                    "Year of Lay" to l.yearEstablished
                )
            )
        }
        "figures" -> {
            val f = HistoryRepo.famousFigures.find { it.id == itemId } ?: return null
            ArticleDetailsModel(
                title = f.name,
                meta = "Lifespan: ${f.lifeSpan} • Role: ${f.role}",
                sectionTag = "Famous Biographies",
                imageResId = f.imageResId,
                paragraphs = f.biography,
                detailBullets = listOf(
                    "Eldervale Office" to f.role,
                    "Generations Active" to f.lifeSpan,
                    "Major Achievements" to f.achievements
                )
            )
        }
        else -> null
    }
}
