package ni.edu.uam.registrocarrera

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.*
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import ni.edu.uam.registrocarrera.data.model.Carrera
import ni.edu.uam.registrocarrera.ui.CarreraScreen
import ni.edu.uam.registrocarrera.ui.RegistroScreen
import ni.edu.uam.registrocarrera.ui.screens.CarreraDetailScreen
import ni.edu.uam.registrocarrera.ui.theme.PrimaryBlue
import ni.edu.uam.registrocarrera.ui.theme.RegistroCarreraTheme
import ni.edu.uam.registrocarrera.viewmodel.CarreraViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RegistroCarreraTheme {
                MainContainer()
            }
        }
    }
}

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun MainContainer() {
    val viewModel: CarreraViewModel = viewModel()
    var currentScreen by remember { mutableStateOf<Screen>(Screen.List) }
    var selectedCarrera by remember { mutableStateOf<Carrera?>(null) }

    Scaffold(
        bottomBar = {
            if (currentScreen != Screen.Register && currentScreen != Screen.Detail) {
                NavigationBar(
                    containerColor = Color.White,
                    tonalElevation = 8.dp
                ) {
                    NavigationBarItem(
                        selected = currentScreen == Screen.List,
                        onClick = { currentScreen = Screen.List },
                        icon = { Icon(Icons.Default.School, contentDescription = null) },
                        label = { Text("Carreras") },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = PrimaryBlue,
                            selectedTextColor = PrimaryBlue,
                            indicatorColor = PrimaryBlue.copy(alpha = 0.1f)
                        )
                    )
                    NavigationBarItem(
                        selected = currentScreen == Screen.Register,
                        onClick = { currentScreen = Screen.Register },
                        icon = { Icon(Icons.Default.Add, contentDescription = null) },
                        label = { Text("Registrar") },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = PrimaryBlue,
                            selectedTextColor = PrimaryBlue,
                            indicatorColor = PrimaryBlue.copy(alpha = 0.1f)
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            AnimatedContent(
                targetState = currentScreen,
                transitionSpec = {
                    fadeIn().togetherWith(fadeOut())
                },
                label = "ScreenTransition"
            ) { screen ->
                when (screen) {
                    Screen.List -> {
                        CarreraScreen(
                            viewModel = viewModel,
                            onItemClick = { carrera ->
                                selectedCarrera = carrera
                                currentScreen = Screen.Detail
                            }
                        )
                    }
                    Screen.Register -> {
                        RegistroScreen(
                            viewModel = viewModel,
                            onBack = { currentScreen = Screen.List }
                        )
                    }
                    Screen.Detail -> {
                        selectedCarrera?.let {
                            CarreraDetailScreen(
                                carrera = it,
                                onBack = { currentScreen = Screen.List }
                            )
                        }
                    }
                }
            }
        }
    }
}

sealed class Screen {
    object List : Screen()
    object Detail : Screen()
    object Register : Screen()
}
