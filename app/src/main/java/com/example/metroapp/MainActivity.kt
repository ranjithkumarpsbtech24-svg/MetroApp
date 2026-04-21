package com.example.metroapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ConfirmationNumber
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.QrCode
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.SupportAgent
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MetroApp()
        }
    }
}

@Composable
fun MetroApp() {

    var currentPage by remember { mutableStateOf("home") }
    var pageTitle by remember { mutableStateOf("") }

    var isLoggedIn by remember { mutableStateOf(false) }
    var username by remember { mutableStateOf("Ranjith Kumar") }

    when (currentPage) {

        "home" -> MetroHomeUI(
            isLoggedIn = isLoggedIn,
            username = username,
            onLoginClick = {
                currentPage = "login"
            },
            onNavigate = {
                pageTitle = it
                currentPage = "pending"
            }
        )

        "login" -> LoginPage(
            onBack = { currentPage = "home" },
            onLoginSuccess = {
                isLoggedIn = true
                currentPage = "home"
            }
        )

        "pending" -> PendingPage(
            title = pageTitle,
            onBack = { currentPage = "home" }
        )
    }
}

@Composable
fun MetroHomeUI(
    isLoggedIn: Boolean,
    username: String,
    onLoginClick: () -> Unit,
    onNavigate: (String) -> Unit
) {

    val purple = Color(0xFF6A007A)
    val bgGray = Color(0xFFF1F1F1)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(bgGray)
    ) {

        Column {

            // TOP HEADER
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
                    .background(
                        purple,
                        shape = RoundedCornerShape(
                            bottomStart = 28.dp,
                            bottomEnd = 28.dp
                        )
                    )
                    .padding(20.dp)
            ) {

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 40.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Row(verticalAlignment = Alignment.CenterVertically) {

                        Box(
                            modifier = Modifier
                                .size(60.dp)
                                .clip(CircleShape)
                                .background(Color.White),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "U",
                                color = purple,
                                fontSize = 28.sp
                            )
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        if (isLoggedIn) {
                            Text(
                                text = username,
                                color = Color.White,
                                fontSize = 22.sp
                            )
                        } else {
                            Text(
                                text = "Login / Sign Up",
                                color = Color.White,
                                fontSize = 20.sp,
                                modifier = Modifier.clickable {
                                    onLoginClick()
                                }
                            )
                        }
                    }

                    Icon(
                        imageVector = Icons.Default.Language,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(32.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // MAIN CARD
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp),
                shape = RoundedCornerShape(22.dp)
            ) {

                Column(
                    modifier = Modifier.background(Color.White)
                ) {

                    Text(
                        text = "Travel",
                        fontSize = 24.sp,
                        modifier = Modifier.padding(18.dp)
                    )

                    HorizontalDivider()

                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceAround
                        ) {

                            MenuItem("Top Up", Icons.Default.AccountCircle, purple, onNavigate)
                            MenuItem("QR Tickets", Icons.Default.ConfirmationNumber, purple, onNavigate)
                            MenuItem("QR Pass", Icons.Default.QrCode, purple, onNavigate)
                            MenuItem("Time Table", Icons.Default.Schedule, purple, onNavigate)
                        }

                        Spacer(modifier = Modifier.height(20.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceAround
                        ) {

                            MenuItem("Map", Icons.Default.Map, purple, onNavigate)
                            MenuItem("Fare Info", Icons.Default.Info, purple, onNavigate)
                            MenuItem("Support", Icons.Default.SupportAgent, purple, onNavigate)

                            Spacer(modifier = Modifier.width(40.dp))
                        }
                    }
                }
            }
        }

        // BOTTOM BAR
        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(18.dp)
                .fillMaxWidth()
                .height(90.dp)
                .clip(RoundedCornerShape(50.dp))
                .background(purple),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {

            BottomItem(
                "Active Tickets",
                Icons.Default.ConfirmationNumber,
                onNavigate
            )

            BottomItem(
                "Purchase",
                Icons.Default.QrCode,
                onNavigate
            )
        }
    }
}

@Composable
fun MenuItem(
    title: String,
    iconData: ImageVector,
    color: Color,
    onNavigate: (String) -> Unit
) {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clickable {
            onNavigate(title)
        }
    ) {

        Icon(
            imageVector = iconData,
            contentDescription = null,
            tint = color,
            modifier = Modifier.size(34.dp)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = title,
            fontSize = 14.sp
        )
    }
}

@Composable
fun BottomItem(
    title: String,
    iconData: ImageVector,
    onNavigate: (String) -> Unit
) {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clickable {
            onNavigate(title)
        }
    ) {

        Box(
            modifier = Modifier
                .size(42.dp)
                .clip(CircleShape)
                .background(Color.White),
            contentAlignment = Alignment.Center
        ) {

            Icon(
                imageVector = iconData,
                contentDescription = null,
                tint = Color(0xFF6A007A)
            )
        }

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = title,
            color = Color.White,
            fontSize = 12.sp
        )
    }
}

@Composable
fun LoginPage(
    onBack: () -> Unit,
    onLoginSuccess: () -> Unit
) {

    val purple = Color(0xFF6A007A)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(purple)
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Icon(
                Icons.Default.ArrowBack,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier
                    .size(28.dp)
                    .clickable { onBack() }
            )

            Spacer(modifier = Modifier.width(14.dp))

            Text(
                text = "Login",
                color = Color.White,
                fontSize = 24.sp
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(30.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Text(
                text = "Login / Sign Up",
                fontSize = 28.sp
            )

            Spacer(modifier = Modifier.height(30.dp))

            Button(
                onClick = {
                    onLoginSuccess()
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = purple
                )
            ) {
                Text("Login")
            }
        }
    }
}

@Composable
fun PendingPage(
    title: String,
    onBack: () -> Unit
) {

    val purple = Color(0xFF6A007A)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(purple)
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Icon(
                Icons.Default.ArrowBack,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier
                    .size(28.dp)
                    .clickable { onBack() }
            )

            Spacer(modifier = Modifier.width(14.dp))

            Text(
                text = title,
                color = Color.White,
                fontSize = 24.sp
            )
        }

        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {

            Text(
                text = "Pending",
                fontSize = 34.sp,
                color = Color.Gray
            )
        }
    }
}