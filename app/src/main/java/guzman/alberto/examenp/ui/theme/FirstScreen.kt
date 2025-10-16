package guzman.alberto.examenp.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun OnionScreen() {
    Box(
        modifier = Modifier.fillMaxSize().background(Color(0xFFFFFFFF))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp)
                .padding(bottom = 60.dp)
        ) {
            Spacer(modifier = Modifier.height(24.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Onion Math",
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 18.sp,
                    color = Color(0xFF7D7D7D)
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(CircleShape)
                            .background(Color(0xFFF9C8C8)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            Icons.Default.Person,
                            contentDescription = "Avatar",
                            tint = Color(0xFFFF6B81),
                            modifier = Modifier.size(30.dp)
                        )
                    }
                    Spacer(Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "Alberto Guzman",
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF7D7D7D),
                            fontSize = 16.sp
                        )
                        Text(text = "Grade 4", color = Color(0xFF7D7D7D), fontSize = 14.sp)
                    }
                }
                OutlinedButton(
                    onClick = {},
                    shape = RoundedCornerShape(20.dp),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp)
                ) {
                    Icon(
                        Icons.Filled.Settings,
                        contentDescription = "Grade",
                        modifier = Modifier.size(16.dp),
                        tint = Color(0xFF7D7D7D)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = "Grade", fontSize = 14.sp, color = Color(0xFF7D7D7D))
                }
            }
            Spacer(modifier = Modifier.height(24.dp))
            ContentStart()
        }
        Column(
            modifier = Modifier.align(Alignment.BottomCenter)
        ) {
            Divider(color = Color(0xFF7D7D7D).copy(alpha = 0.3f), thickness = 1.dp)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp)
                    .background(Color(0xFFFFFFFF))
                    .padding(horizontal = 24.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        Icons.Filled.List,
                        contentDescription = "Course",
                        tint = Color(0xFF7D7D7D),
                        modifier = Modifier.size(24.dp)
                    )
                    Text(text = "Course", fontSize = 12.sp, color = Color(0xFF7D7D7D))
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        Icons.Filled.Person,
                        contentDescription = "Me",
                        tint = Color(0xFF7D7D7D),
                        modifier = Modifier.size(24.dp)
                    )
                    Text(text = "Me", fontSize = 12.sp, color = Color(0xFF7D7D7D))
                }
            }
        }
    }
}

@Composable
fun ContentStart() {
    Column {
        Text(
            text = "Start",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF7D7D7D),
            modifier = Modifier.padding(bottom = 8.dp)
        )
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF4CAF50)),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Numbers",
                        fontSize = 26.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White
                    )
                    Text(
                        text = "Hello cuddly numbers!",
                        fontSize = 14.sp,
                        color = Color.White.copy(alpha = 0.8f)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(
                        onClick = {},
                        shape = RoundedCornerShape(20.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.White,
                            contentColor = Color(0xFF4CAF50)
                        )
                    ) {
                        Icon(
                            Icons.Filled.PlayArrow,
                            contentDescription = "Start",
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Start", fontWeight = FontWeight.SemiBold)
                    }
                }
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.2f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Filled.List,
                        contentDescription = "Icono Contenido",
                        tint = Color.White,
                        modifier = Modifier.size(40.dp)
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            text = "Courses",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF7D7D7D),
            modifier = Modifier.padding(bottom = 8.dp)
        )
        Column {
            CourseItem(
                title = "Try for 7 Days",
                subtitle = "Start on Aug. 1st",
                price = "¥ 9.9",
                oldPrice = "¥ 98",
                color = Color(0xFFADD8E6)
            )
            Spacer(modifier = Modifier.height(12.dp))
            CourseItem(
                title = "Autumn Term",
                subtitle = "Start on Sep. 1st",
                price = "¥ 398",
                oldPrice = "¥ 1288",
                color = Color(0xFFDDA0DD)
            )
        }
    }
}

@Composable
fun CourseItem(title: String, subtitle: String, price: String, oldPrice: String, color: Color) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(color),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Filled.Star, contentDescription = "Course Icon", tint = Color(0xFFFFFFFF))
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text(text = title, fontWeight = FontWeight.SemiBold, color = Color(0xFF1E1E1E))
                    Text(text = subtitle, fontSize = 13.sp, color = Color(0xFF7D7D7D))
                }
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(text = price, fontWeight = FontWeight.Bold, color = Color(0xFFFF6B81))
                Text(
                    text = oldPrice,
                    fontSize = 12.sp,
                    color = Color(0xFF7D7D7D).copy(alpha = 0.7f),
                    style = LocalTextStyle.current.copy(textDecoration = TextDecoration.LineThrough)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewOnionScreen() {
    OnionScreen()
}
