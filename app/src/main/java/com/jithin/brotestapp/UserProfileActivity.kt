package com.jithin.brotestapp

import android.os.Bundle
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Mail
import androidx.compose.material.icons.filled.MailOutline
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import com.jithin.brotestapp.ui.theme.BTAColorSecondaryText
import com.jithin.brotestapp.ui.theme.BroTestAppTheme
import com.jithin.brotestapp.ui.theme.Purple40
import kotlinx.coroutines.launch

class UserProfileActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BroTestAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                    ) {
//                        UserProfileScreenView()
                        MyViewTest()
                    }
                }
            }
        }
    }
}

@Composable
fun UserProfileScreenView() {

    val scope = rememberCoroutineScope()

    // Side effects

    LaunchedEffect(Unit) {
        scope.launch {
            // API call here
            BroLogger.printLog("LaunchedEffect executed")
        }
    }

    SideEffect {
        // For every composition
        BroLogger.printLog("SideEffect executed")
    }

    DisposableEffect(Unit) {
        BroLogger.printLog("DisposableEffect executed")
        onDispose {
            BroLogger.printLog("onDispose executed")
        }
    }

    var fullName by remember { mutableStateOf("") }

    var profession by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "My Profile",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            )
        Spacer(modifier = Modifier.height(16.dp))

        CircularProfileIcon()

        Spacer(modifier = Modifier.height(16.dp))
        Text("Alex Thomas")
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            "Android Developer",
            color = BTAColorSecondaryText
            )
        Spacer(modifier = Modifier.height(16.dp))
        Card() {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    "Profile Information",
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(
                        imageVector = Icons.Default.MailOutline,
                        contentDescription = "Email"
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        "alex@example.com",
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Row(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(
                        imageVector = Icons.Default.LocationOn,
                        contentDescription = "Location"
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        "Kerala, India",
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Row(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(
                        imageVector = Icons.Default.ShoppingBag,
                        contentDescription = "Experience"
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        "6 years of experience",
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                "Edit Profile",
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
            )
        }
        Spacer(modifier = Modifier.height(4.dp))
        ProfileTextField(
            value = fullName,
            onValueChange = { newValue ->
                fullName = newValue
            },
            label = "Full Name"
        )
        ProfileTextField(
            value = profession,
            onValueChange = { newValue ->
                profession = newValue
            },
            label = "Profession"
        )
        Spacer(modifier = Modifier.weight(1f))
        Row() {
            OutlinedButton(
                onClick = {
                    BroLogger.printLog("Cancel button Clicked")
                },
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = Purple40
                )
            ) {
                Text("Cancel")
            }
            Spacer(modifier = Modifier.width(8.dp))
            Button(
                onClick = {
                    BroLogger.printLog("Cancel button Clicked")
                },
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Purple40,
                    contentColor = Color.White
                )
            ) {
                Text("Save Profile")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun UserProfileScreenViewPreview() {
    BroTestAppTheme {
        UserProfileScreenView()
    }
}

@Composable
fun MyViewTest(k: Int = 0) {
    var count = remember(k) { mutableStateListOf(1, 2, 3) }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Gray)
    ) {

        Text("Count: ${count.joinToString { e -> "$e, " }}")

        Button(onClick = {
            count.add(count.last() + 1)
            BroLogger.printLog("My count: ${count.joinToString { e -> "$e, " }}")
        }) {
            Text("Increment")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MyViewTestPreview() {
    BroTestAppTheme {
        MyViewTest()
    }
}

@Composable
fun ProfileTextField(value: String, label: String, onValueChange: (String) -> Unit = {}) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = {
            Text(label)
        },
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
fun RoundedButton(text: String, onClick: () -> Unit = {}, modifier: Modifier) {
    Box(
        modifier = modifier
            .clip(shape = RoundedCornerShape(30.dp))
            .background(color = BTAColorSecondaryText)
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text,
            modifier = Modifier.padding(10.dp)
            )
    }
}

@Composable
fun CircularProfileIcon() {
    Box(
        modifier = Modifier
            .size(70.dp)
            .clip(shape = CircleShape)
            .background(color = BTAColorSecondaryText),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = Icons.Outlined.AccountCircle,
            tint = Color.Blue,
            contentDescription = "Profile Photo",
            modifier = Modifier.size(48.dp)
            )
    }
}

// SLOT API
@Composable
fun MyComposeFun1(content: @Composable () -> Unit) {
    Column() {
        content()
        content()
        AndroidView(
            factory = { context ->
                TextView(context).apply {
                    text = "Hello"
                }
            }
        )
    }
}