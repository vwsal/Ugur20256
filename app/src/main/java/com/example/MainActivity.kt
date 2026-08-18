package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.ui.UgurViewModel
import com.example.ui.navigation.Screen
import com.example.ui.navigation.UgurNavGraph
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.theme.UgurPrimary
import com.example.ui.theme.UgurSecondary
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import androidx.compose.foundation.Image
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import com.example.R

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                UgurApp()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UgurApp() {
    val navController = rememberNavController()
    val viewModel: UgurViewModel = viewModel()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route ?: Screen.Home.route

    val navigationItems = listOf(
        Triple(Screen.Home, "Ana Səhifə", Icons.Default.Home),
        Triple(Screen.Teachers, "Müəllim Heyəti", Icons.Default.School),
        Triple(Screen.Students, "Şagirdlər", Icons.Default.People),
        Triple(Screen.ExamResults, "Sınaq Nəticələri", Icons.Default.Search),
        Triple(Screen.Tracking, "Onlayn İzləmə", Icons.Default.Visibility),
        Triple(Screen.Achievements, "Uğurlarımız", Icons.Default.EmojiEvents),
        Triple(Screen.About, "Haqqında", Icons.Default.Info),
        Triple(Screen.Contact, "Əlaqə", Icons.Default.Phone),
        Triple(Screen.Address, "Ünvanlar", Icons.Default.LocationOn),
    )

    val currentTitle = navigationItems.find { it.first.route == currentRoute }?.second ?: "Uğur Hazırlıq"

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerContent(
                navController = navController,
                drawerState = drawerState,
                scope = scope,
                currentRoute = currentRoute,
                navigationItems = navigationItems
            )
        }
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            text = currentTitle,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    },
                    navigationIcon = {
                        IconButton(onClick = { scope.launch { drawerState.open() } }) {
                            Icon(Icons.Default.Menu, contentDescription = "Menyu", tint = Color.White)
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = UgurPrimary)
                )
            },
            bottomBar = {
                NavigationBar(
                    containerColor = MaterialTheme.colorScheme.surface
                ) {
                    val bottomItems = listOf(
                        Triple(Screen.Home, "Ana Səhifə", Icons.Default.Home),
                        Triple(Screen.Teachers, "Müəllimlər", Icons.Default.School),
                        Triple(Screen.OnlineExam, "Sınaqlar", Icons.Default.Quiz),
                        Triple(Screen.ExamResults, "Nəticələr", Icons.Default.Search),
                        Triple(Screen.Contact, "Əlaqə", Icons.Default.Phone),
                    )
                    bottomItems.forEach { (screen, title, icon) ->
                        NavigationBarItem(
                            icon = { Icon(imageVector = icon, contentDescription = null) },
                            label = { Text(text = title, fontSize = 11.sp) },
                            selected = currentRoute == screen.route,
                            onClick = {
                                if (currentRoute != screen.route) {
                                    navController.navigate(screen.route) {
                                        popUpTo(Screen.Home.route) { saveState = true }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                }
                            },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = UgurPrimary,
                                unselectedIconColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                                selectedTextColor = UgurPrimary,
                                unselectedTextColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                            )
                        )
                    }
                }
            }
        ) { innerPadding ->
            Box(modifier = Modifier.padding(innerPadding)) {
                UgurNavGraph(navController = navController, viewModel = viewModel)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ModalDrawerContent(
    navController: NavHostController,
    drawerState: DrawerState,
    scope: CoroutineScope,
    currentRoute: String,
    navigationItems: List<Triple<Screen, String, androidx.compose.ui.graphics.vector.ImageVector>>
) {
    ModalDrawerSheet {
        Column(
            modifier = Modifier
                .fillMaxHeight()
                .verticalScroll(rememberScrollState())
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(UgurPrimary)
                    .padding(16.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(UgurSecondary),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.School,
                            contentDescription = "Uğur Logo",
                            tint = UgurPrimary,
                            modifier = Modifier.size(32.dp)
                        )
                    }
                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(
                            text = "UĞUR HAZIRLIQ",
                            color = UgurSecondary,
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        )
                        Text(
                            text = "Tədris Mərkəzi",
                            color = Color.White,
                            fontSize = 13.sp
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            navigationItems.forEach { (screen, title, icon) ->
                NavigationDrawerItem(
                    icon = { Icon(imageVector = icon, contentDescription = null) },
                    label = { Text(text = title, fontWeight = FontWeight.Medium) },
                    selected = currentRoute == screen.route,
                    onClick = {
                        scope.launch { drawerState.close() }
                        if (currentRoute != screen.route) {
                            navController.navigate(screen.route) {
                                popUpTo(Screen.Home.route) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    },
                    modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                )
            }
        }
    }
}
