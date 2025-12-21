package com.example.travelupa

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.Surface
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.travelupa.navigation.AppNavigation
import com.google.firebase.FirebaseApp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.example.travelupa.ui.theme.TravelupaTheme

//class MainActivity : ComponentActivity() {
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        FirebaseApp.initializeApp(this)
//
//        setContent {
//            TravelupaTheme {
//                Surface {
//                    AppNavigation()
//                }
//            }
//        }
//    }
//}
//
//@Composable
//fun AppNavigation() {
//    val navController = rememberNavController()
//
//    NavHost(
//        navController = navController,
//        startDestination = Screen.Login.route
//    ) {
//        composable(Screen.Login.route) {
//            LoginScreen(
//                onLoginSuccess = {
//                    navController.navigate(Screen.RekomendasiTempat.route) {
//                        popUpTo(Screen.Login.route) { inclusive = true }
//                    }
//                }
//            )
//        }
//
//        composable(Screen.RekomendasiTempat.route) {
//            RekomendasiTempatScreen()
//        }
//    }
//}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        FirebaseAuth.getInstance().signOut()

        FirebaseApp.initializeApp(this)

        val currentUser: FirebaseUser? =
            FirebaseAuth.getInstance().currentUser

        setContent {
            TravelupaTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color.White
                ) {
                    AppNavigation(currentUser)
                }
            }
        }
    }
}