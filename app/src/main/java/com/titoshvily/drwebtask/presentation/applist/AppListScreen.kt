package com.titoshvily.drwebtask.presentation.applist

import androidx.compose.animation.core.animateDp
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.updateTransition
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.unit.dp
import com.titoshvily.drwebtask.domain.model.AppInfo
import com.titoshvily.drwebtask.presentation.common.ErrorScreen
import com.titoshvily.drwebtask.presentation.common.LoadingScreen
import com.titoshvily.drwebtask.presentation.common.UiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppListScreen(
    viewModel: AppListViewModel,
    onAppClick: (String) -> Unit
) {
    val appsState by viewModel.appsState.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Installed Apps") },
                actions = {
                    // Поиск теперь в actions (справа)
                    SearchBar(
                        query = searchQuery,
                        onQueryChange = viewModel::setSearchQuery,
                        modifier = Modifier
                            .width(280.dp)
                            .padding(end = 8.dp)
                    )
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            when (val state = appsState) {
                is UiState.Loading -> {
                    LoadingScreen(
                        modifier = Modifier.fillMaxSize()
                    )
                }
                is UiState.Success -> {
                    if (state.data.isEmpty() && searchQuery.isNotEmpty()) {
                        EmptySearchState(
                            searchQuery = searchQuery,
                            modifier = Modifier.fillMaxSize()
                        )
                    } else {
                        AppListContent(
                            apps = state.data,
                            onAppClick = onAppClick,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
                is UiState.Error -> {
                    ErrorScreen(
                        message = state.message,
                        onRetry = { viewModel.refresh() }
                    )
                }
            }
        }
    }
}

@Composable
fun AppListContent(
    apps: List<AppInfo>,
    onAppClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(modifier = modifier) {
        items(apps) { app ->
            AppListItem(
                app = app,
                onClick = { onAppClick(app.packageName) }
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var isExpanded by remember { mutableStateOf(false) }


    val transition = updateTransition(targetState = isExpanded, label = "search_transition")


    val width by transition.animateDp(
        transitionSpec = { spring(dampingRatio = 0.85f, stiffness = 300f) },
        label = "width_animation"
    ) { expanded ->
        if (expanded) 280.dp else 48.dp
    }


    val height by transition.animateDp(
        transitionSpec = { spring(dampingRatio = 0.85f, stiffness = 300f) },
        label = "height_animation"
    ) { expanded ->
        if (expanded) 56.dp else 48.dp
    }


    val cornerRadius by transition.animateDp(
        transitionSpec = { spring(dampingRatio = 0.85f, stiffness = 300f) },
        label = "corner_animation"
    ) { expanded ->
        if (expanded) 16.dp else 24.dp
    }


    val elevation by transition.animateDp(
        transitionSpec = { spring(dampingRatio = 0.85f, stiffness = 300f) },
        label = "elevation_animation"
    ) { expanded ->
        if (expanded) 8.dp else 2.dp
    }

    Box(
        modifier = modifier,
    ) {
        Card(
            onClick = {
                if (!isExpanded) {
                    isExpanded = true
                }
            },
            modifier = Modifier
                .width(width)
                .height(height),
            shape = RoundedCornerShape(cornerRadius),
            elevation = CardDefaults.cardElevation(defaultElevation = elevation),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant
            )
        ) {
            if (isExpanded) {
                ExpandedSearchContent(
                    query = query,
                    onQueryChange = onQueryChange,
                    onClose = {
                        isExpanded = false
                        onQueryChange("")
                    },
                    modifier = Modifier.fillMaxSize()
                )
            } else {
                CollapsedSearchContent(
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    }
}

@Composable
fun CollapsedSearchContent(
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        Icon(
            Icons.Default.Search,
            contentDescription = "Search",
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(24.dp)
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExpandedSearchContent(
    query: String,
    onQueryChange: (String) -> Unit,
    onClose: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        BasicTextField(
            value = query,
            onValueChange = onQueryChange,
            modifier = Modifier
                .weight(1f)
                .padding(vertical = 16.dp),
            textStyle = MaterialTheme.typography.bodyMedium.copy(
                color = MaterialTheme.colorScheme.onSurface
            ),
            cursorBrush = SolidColor(MaterialTheme.colorScheme.primary),
            decorationBox = { innerTextField ->
                if (query.isEmpty()) {
                    Text(
                        text = "Search apps...",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                innerTextField()
            }
        )


        IconButton(
            onClick = onClose,
            modifier = Modifier.size(24.dp)
        ) {
            Icon(
                Icons.Default.Close,
                contentDescription = "Close search",
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(18.dp)
            )
        }
    }
}