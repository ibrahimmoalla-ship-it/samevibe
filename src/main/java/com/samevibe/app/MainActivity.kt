package com.samevibe.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SameVibeTheme {
                val nav = rememberNavController()
                NavHost(nav, startDestination = "splash") {
                    composable("splash") { SplashScreen({ nav.navigate("interests") }, { nav.navigate("home") }) }
                    composable("interests") { InterestsScreen { nav.navigate("home") } }
                    composable("home") { DiscoveryScreen({ nav.navigate("detail/$it") }, { nav.navigate("chat") }) }
                    composable("detail/{id}", listOf(navArgument("id") { type = NavType.IntType })) {
                        DetailScreen(it.arguments!!.getInt("id"), { nav.popBackStack() }, { nav.navigate("chat") })
                    }
                    composable("chat") { ChatScreen { nav.popBackStack() } }
                }
            }
        }
    }
}
