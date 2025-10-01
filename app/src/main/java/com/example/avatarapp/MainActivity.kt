package com.example.avatarapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.avatarapp.ui.theme.AvatarAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AvatarAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AvatarScreen()
                }
            }
        }
    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AvatarScreen() {
    var showBrows by remember { mutableStateOf(true) }
    var showEyes by remember { mutableStateOf(true) }
    var showNose by remember { mutableStateOf(true) }
    var showMouth by remember { mutableStateOf(true) }
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("AvatarApp", color = Color.White) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF8FBC8F)
                )
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .background(Color(0xFFE6F2E6))
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier.size(300.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.face),
                        contentDescription = "Face Base",
                        modifier = Modifier
                            .scale(1.3f)
                    )

                    if (showBrows) {
                        Image(
                            painter = painterResource(id = R.drawable.eyebrows),
                            contentDescription = "Eyebrows",
                            modifier = Modifier
                                .scale(0.83f)
                                .offset(y = (-30).dp)
                        )
                    }

                    if (showEyes) {
                        Image(
                            painter = painterResource(id = R.drawable.eyes),
                            contentDescription = "Eyes",
                            modifier = Modifier
                                .scale(0.75f)
                                .offset(y = (5).dp)
                        )
                    }

                    if (showNose) {
                        Image(
                            painter = painterResource(id = R.drawable.nose),
                            contentDescription = "Nose",
                            modifier = Modifier
                                .scale(0.6f)
                                .offset(y = 70.dp)
                        )
                    }

                    if (showMouth) {
                        Image(
                            painter = painterResource(id = R.drawable.mouth),
                            contentDescription = "Mouth",
                            modifier = Modifier
                                .scale(0.85f)
                                .offset(y = 95.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(60.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    CheckboxWithLabel("Brows", showBrows) { newState -> showBrows = newState }
                    CheckboxWithLabel("Eyes", showEyes) { newState -> showEyes = newState }
                    CheckboxWithLabel("Nose", showNose) { newState -> showNose = newState }
                    CheckboxWithLabel("Mouth", showMouth) { newState -> showMouth = newState }
                }
            }
        }
    }
}
@Composable
fun CheckboxWithLabel(label: String, isChecked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Checkbox(
            checked = isChecked,
            onCheckedChange = onCheckedChange,
            colors = CheckboxDefaults.colors(
                checkedColor = Color(0xFF388E3C),
                uncheckedColor = Color(0xFFD32F2F)
            )
        )
        Text(text = label, fontSize = 14.sp)
    }
}
@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    AvatarAppTheme {
        AvatarScreen()
    }
}