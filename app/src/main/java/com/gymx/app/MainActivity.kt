
package com.gymx.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Background = Color(0xFF101114)
private val CardColor = Color(0xFF1D2026)
private val Accent = Color(0xFFFF8A35)
private val White = Color(0xFFF5F5F5)
private val Muted = Color(0xFF9A9DA5)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            GymxApp()
        }
    }
}

@Composable
fun GymxApp() {
    var selectedTab by remember { mutableIntStateOf(0) }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Accent,
            background = Background,
            surface = CardColor
        )
    ) {
        Scaffold(
            containerColor = Background,
            bottomBar = {
                NavigationBar(
                    containerColor = CardColor
                ) {
                    val tabs = listOf(
                        "Home", "Workout", "Academy",
                        "Progress", "Nutrition"
                    )
                    val symbols = listOf("⌂", "◆", "▣", "↗", "✚")

                    tabs.forEachIndexed { index, name ->
                        NavigationBarItem(
                            selected = selectedTab == index,
                            onClick = { selectedTab = index },
                            icon = {
                                Text(symbols[index], fontSize = 18.sp)
                            },
                            label = { Text(name, fontSize = 9.sp) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = Accent,
                                selectedTextColor = Accent,
                                indicatorColor = Color(0xFF38302A),
                                unselectedTextColor = Muted
                            )
                        )
                    }
                }
            }
        ) { padding ->

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .verticalScroll(rememberScrollState())
                    .padding(20.dp)
            ) {
                when (selectedTab) {
                    0 -> HomeScreen()
                    1 -> SimpleScreen(
                        "Workout Tracker",
                        "Record exercises, sets and repetitions."
                    )
                    2 -> SimpleScreen(
                        "Exercise Academy",
                        "Learn exercises through videos, animations and instructions."
                    )
                    3 -> SimpleScreen(
                        "Your Progress",
                        "Explore your workout history and achievements."
                    )
                    4 -> SimpleScreen(
                        "Nutrition Academy",
                        "Explore vegetarian and non-vegetarian food options."
                    )
                }
            }
        }
    }
}

@Composable
fun HomeScreen() {
    Text(
        text = "GYMX",
        color = Accent,
        fontSize = 30.sp,
        fontWeight = FontWeight.ExtraBold
    )

    Text(
        text = "YOUR FITNESS COMPANION",
        color = Muted,
        fontSize = 10.sp,
        letterSpacing = 2.sp
    )

    Spacer(modifier = Modifier.height(28.dp))

    Text(
        text = "Welcome to GYMX!",
        color = White,
        fontSize = 25.sp,
        fontWeight = FontWeight.Bold
    )

    Text(
        text = "Learn. Train. Improve.",
        color = Muted,
        fontSize = 14.sp
    )

    Spacer(modifier = Modifier.height(25.dp))

    SectionCard(
        "TODAY'S WORKOUT",
        "Your fitness journey starts here.",
        "Explore Workouts"
    )

    Spacer(modifier = Modifier.height(16.dp))

    SectionCard(
        "EXERCISE ACADEMY",
        "Learn correct exercise techniques with videos and animations.",
        "Explore Exercises"
    )

    Spacer(modifier = Modifier.height(16.dp))

    SectionCard(
        "NUTRITION ACADEMY",
        "Discover balanced vegetarian and non-vegetarian meals.",
        "Explore Nutrition"
    )

    Spacer(modifier = Modifier.height(16.dp))

    SectionCard(
        "AI GYM ASSISTANT",
        "Get explanations about exercises and fitness concepts.",
        "Coming Soon"
    )

    Spacer(modifier = Modifier.height(16.dp))

    SectionCard(
        "REST TIMER",
        "Take appropriate breaks between your workout sets.",
        "Coming Soon"
    )
}

@Composable
fun SectionCard(
    title: String,
    description: String,
    buttonText: String
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = CardColor
        )
    ) {
        Column(
            modifier = Modifier.padding(18.dp)
        ) {
            Text(
                text = title,
                color = Accent,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = description,
                color = White,
                fontSize = 15.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = buttonText,
                color = Accent,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun SimpleScreen(title: String, description: String) {
    Text(
        text = title,
        color = Accent,
        fontSize = 27.sp,
        fontWeight = FontWeight.Bold
    )

    Spacer(modifier = Modifier.height(12.dp))

    Text(
        text = description,
        color = White,
        fontSize = 15.sp
    )

    Spacer(modifier = Modifier.height(20.dp))

    Text(
        text = "More features will be added in upcoming development steps.",
        color = Muted,
        fontSize = 13.sp
    )
}
