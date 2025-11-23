package com.example.di_ej_app_emociones

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.di_ej_app_emociones.ui.theme.DI_ej_app_emocionesTheme
import com.example.di_ej_app_emociones.ui.theme.Emotion
import com.example.di_ej_app_emociones.ui.theme.EmotionTheme
import com.example.di_ej_app_emociones.ui.theme.ventanas.AlegriaScreen
import com.example.di_ej_app_emociones.ui.theme.ventanas.IraScreen
import com.example.di_ej_app_emociones.ui.theme.ventanas.SplashScreen
import com.example.di_ej_app_emociones.ui.theme.ventanas.TristezaScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DI_ej_app_emocionesTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    //Greeting(
                    //    name = "Android",
                    //    modifier = Modifier.padding(innerPadding)
                    //)
                    AppNavHost()
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    DI_ej_app_emocionesTheme {
        Greeting("Android")
    }
}

@Composable
fun AppNavHost(){
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = "splash"
    ){
        composable("splash"){
            SplashScreen(onTimeout = {
                navController.navigate("alegria"){
                    popUpTo("splash"){inclusive = true }// para que no vuelva al splash con back
                }
            })
        }

        composable("alegria"){
            EmotionTheme(Emotion.Alegria) {
                AlegriaScreen { route -> navController.navigate(route) }
            }
        }

        composable("tristeza"){
            EmotionTheme(Emotion.Tristeza) {
                TristezaScreen { route -> navController.navigate(route) }
            }
        }
        composable("ira"){
            EmotionTheme(Emotion.Ira){
                IraScreen { route -> navController.navigate(route)}
            }

        }
    }

}