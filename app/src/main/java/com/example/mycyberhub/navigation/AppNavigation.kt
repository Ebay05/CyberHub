package com.example.mycyberhub.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.mycyberhub.components.BottomNav
import com.example.mycyberhub.components.CyberHubLogo
import com.example.mycyberhub.screens.dashboard.DashboardScreen
import com.example.mycyberhub.screens.detail.DetailScreen
import com.example.mycyberhub.screens.intro.IntroScreen
import com.example.mycyberhub.screens.manual.ManualScreen
import com.example.mycyberhub.screens.manual.ManualDetailScreen
import com.example.mycyberhub.screens.manual.ManualListScreen
import com.example.mycyberhub.screens.messages.MessagesSection
import com.example.mycyberhub.screens.messages.NewsDetailScreen
import com.example.mycyberhub.screens.CVEListScreen
import com.example.mycyberhub.screens.vuln.VulnScreen
import com.example.mycyberhub.screens.vuln.VulnerabilitiesScreen

private val tabs = listOf("dashboard", "vulns", "aktualnosci", "manual")

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    Scaffold(
        modifier = Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding(),
        topBar = {
            if (currentRoute in setOf("dashboard", "vulns", "aktualnosci", "manual")) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    CyberHubLogo()
                }
            }
        },
        bottomBar = {
            if (currentRoute in setOf("dashboard", "vulns", "aktualnosci", "manual")) {
            BottomNav(
                selectedTab = when {
                    currentRoute == "dashboard" -> 0
                    currentRoute in listOf("vulns", "vulnerabilities", "cve") || currentRoute?.startsWith("cve/") == true -> 1
                    currentRoute == "aktualnosci" -> 2
                    currentRoute == "manual" -> 3
                    else -> 1
                },
                onTabSelected = { index -> navController.navigateTab(tabs[index]) }
            )
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "dashboard",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("dashboard") {
                DashboardScreen(onCveClick = { navController.navigate("cve/$it") })
            }
            composable("vulns") {
                VulnScreen(
                    onVulnerabilitiesClick = { navController.navigate("vulnerabilities") },
                    onCveClick = { navController.navigate("cve") }
                )
            }
            composable("vulnerabilities") {
                VulnerabilitiesScreen(onCveClick = { navController.navigate("cve/$it") })
            }
            composable("cve") { CVEListScreen(navController = navController) }
            composable(
                "cve/{cveId}",
                arguments = listOf(navArgument("cveId") { type = NavType.StringType })
            ) { backStackEntry ->
                DetailScreen(onBack = { navController.popBackStack() })
            }
            composable("aktualnosci") { MessagesSection(onOpen = { navController.navigate("aktualnosci/$it") }) }
            composable("aktualnosci/{id}") { backStackEntry ->
                val id = backStackEntry.arguments?.getString("id").orEmpty()
                NewsDetailScreen(id = id, onBack = { navController.popBackStack() })
            }
            composable("manual") {
                ManualScreen(onOpen = { title ->
                    val encoded = title.replace(" ", "%20")
                    val route = if (title == "Jak korzystać z aplikacji") "manual/detail/$encoded" else "manual/list/$encoded"
                    navController.navigate(route)
                })
            }
            composable("manual/list/{category}") { backStackEntry ->
                val category = backStackEntry.arguments?.getString("category")?.replace("%20", " ").orEmpty()
                ManualListScreen(
                    category = category,
                    onOpenItem = { name -> navController.navigate("manual/item/${name.replace(" ", "%20")}") },
                    onBack = { navController.popBackStack() }
                )
            }
            composable("manual/detail/{title}") { backStackEntry ->
                val title = backStackEntry.arguments?.getString("title")?.replace("%20", " ").orEmpty()
                ManualDetailScreen(title = title, onBack = { navController.popBackStack() })
            }
            composable("manual/item/{name}") { backStackEntry ->
                val name = backStackEntry.arguments?.getString("name")?.replace("%20", " ").orEmpty()
                ManualDetailScreen(title = name, onBack = { navController.popBackStack() })
            }
            composable("intro") { IntroScreen() }
        }
    }
}

private fun NavHostController.navigateTab(route: String) {
    navigate(route) {
        popUpTo(graph.findStartDestination().id) { saveState = true }
        launchSingleTop = true
        restoreState = true
    }
}
