package com.gopalpoddar.pickdeck.presentation.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.LocationCity
import androidx.compose.material.icons.outlined.HelpOutline
import androidx.compose.material.icons.outlined.Logout
import androidx.compose.material.icons.outlined.PersonOutline
import androidx.compose.material.icons.outlined.ReceiptLong
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.gopalpoddar.pickdeck.presentation.profile.components.ProfileAvatarSection
import com.gopalpoddar.pickdeck.presentation.profile.components.ProfileMenuItem
import com.gopalpoddar.pickdeck.presentation.profile.components.ProfileTopBar

@Composable
fun ProfileScreen(
    viewModel: ProfileViewModel,
    onNotificationClick: () -> Unit = {},
    onBagClick: () -> Unit = {},
    onEditProfileClick: () -> Unit = {},
    onProfileDetailsClick: () -> Unit = {},
    onOrderHistoryClick: () -> Unit = {},
    onSavedWishlistClick: () -> Unit = {},
    onHelpCenterClick: () -> Unit = {},
    onLogoutClick: () -> Unit = {}
) {

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val colorScheme = MaterialTheme.colorScheme

    LaunchedEffect(uiState.isLoggedOut) {
        if (uiState.isLoggedOut) onLogoutClick()
    }

    // Soft vertical gradient using Theme.kt colors (no hardcoded hex)
    val backgroundBrush = Brush.verticalGradient(
        colors = listOf(
            colorScheme.primaryContainer.copy(alpha = 0.55f),
            colorScheme.background,
            colorScheme.background
        )
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundBrush)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 16.dp)
        ) {
            ProfileTopBar(
                onNotificationClick = onNotificationClick,
                onBagClick = onBagClick
            )

            Spacer(modifier = Modifier.height(24.dp))

            ProfileAvatarSection(
                userName = uiState.userProfile?.name ?:"User Name",
                userEmail = uiState.userProfile?.email?:"username@email.com",
                photoUrl = uiState.userProfile?.photoUrl?:"",
                onEditClick = onEditProfileClick
            )

            Spacer(modifier = Modifier.height(28.dp))

            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                ProfileMenuItem(
                    icon = Icons.Outlined.PersonOutline,
                    title = "Profile Details",
                    onClick = onProfileDetailsClick
                )
                ProfileMenuItem(
                    icon = Icons.Outlined.ReceiptLong,
                    title = "Order History",
                    onClick = onOrderHistoryClick
                )
                ProfileMenuItem(
                    icon = Icons.Outlined.LocationCity,
                    title = "Saved Address",
                    onClick = onSavedWishlistClick
                )
                ProfileMenuItem(
                    icon = Icons.Outlined.HelpOutline,
                    title = "Help Center",
                    onClick = onHelpCenterClick
                )
                ProfileMenuItem(
                    icon = Icons.Outlined.Logout,
                    title = "Logout Option",
                    isDestructive = true,
                    onClick = {
                        viewModel.logout()
                    }
                )
            }

            Spacer(modifier = Modifier.height(96.dp))
        }
    }
}
