package com.jithin.brotestapp.features.wellness_dimensions.compose.widgets

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import com.jithin.brotestapp.features.wellness_dimensions.EDWBottomNavigationRoute

data class EDWBottomNavItem(
    val title: String,
    val icon: ImageVector,
    val route: EDWBottomNavigationRoute
)

@Composable
fun EDWBottomBar(
    items: List<EDWBottomNavItem>,
    currentRoute: EDWBottomNavigationRoute,
    onItemClick: (EDWBottomNavItem) -> Unit,
    modifier: Modifier = Modifier
) {
    NavigationBar(modifier = modifier) {
        items.forEach { item ->
            NavigationBarItem(
                selected = currentRoute == item.route,
                onClick = { onItemClick(item) },
                icon = { Icon(imageVector = item.icon, contentDescription = item.title) },
                label = { Text(text = item.title) }
            )
        }
    }
}
