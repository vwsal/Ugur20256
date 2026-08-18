package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.navigation.Screen
import com.example.ui.theme.UgurPrimary
import com.example.ui.theme.UgurSecondary
import androidx.compose.foundation.Image
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import com.example.R

@Composable
fun HomeScreen(onNavigate: (String) -> Unit) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Hero Banner
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = UgurPrimary)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.linearGradient(
                                colors = listOf(UgurPrimary, Color(0xFF283593))
                            )
                        )
                        .padding(24.dp)
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(60.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(UgurSecondary),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.School,
                                    contentDescription = "Uğur Logo",
                                    tint = UgurPrimary,
                                    modifier = Modifier.size(36.dp)
                                )
                            }
                            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                Text(
                                    text = "UĞUR HAZIRLIQ",
                                    color = UgurSecondary,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 18.sp
                                )
                                Text(
                                    text = "Tədris Mərkəzi",
                                    color = Color.White,
                                    fontSize = 13.sp
                                )
                            }
                        }
                        Text(
                            text = "Gələcəyinizi bizimlə qurun!",
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 24.sp
                        )
                        Text(
                            text = "Peşəkar müəllim heyəti, qabaqcıl sınaq sistemləri və yüksək qəbul göstəriciləri ilə xidmətinizdəyik.",
                            color = Color.White.copy(alpha = 0.85f),
                            fontSize = 14.sp
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Button(
                            onClick = { onNavigate(Screen.OnlineExam.route) },
                            colors = ButtonDefaults.buttonColors(containerColor = UgurSecondary),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.testTag("start_exam_button")
                        ) {
                            Icon(Icons.Default.PlayArrow, contentDescription = null, tint = UgurPrimary)
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(text = "Online Sınağa Başla", color = UgurPrimary, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }

        // Stats Row
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StatCard(
                    modifier = Modifier.weight(1f),
                    title = "Qəbul Faizi",
                    value = "98%",
                    icon = Icons.Default.TrendingUp
                )
                StatCard(
                    modifier = Modifier.weight(1f),
                    title = "Məzun Sayı",
                    value = "5000+",
                    icon = Icons.Default.School
                )
                StatCard(
                    modifier = Modifier.weight(1f),
                    title = "Təcrübə",
                    value = "15 İl",
                    icon = Icons.Default.Verified
                )
            }
        }

        // Section Header
        item {
            Text(
                text = "Əsas Bölmələr",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )
        }

        // Menu Grid
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    MenuCard(
                        modifier = Modifier.weight(1f),
                        title = "Müəllim Heyəti",
                        subtitle = "Peşəkar pedaqoqlar",
                        icon = Icons.Default.People,
                        onClick = { onNavigate(Screen.Teachers.route) }
                    )
                    MenuCard(
                        modifier = Modifier.weight(1f),
                        title = "Şagirdlər",
                        subtitle = "Məzunlarımız",
                        icon = Icons.Default.School,
                        onClick = { onNavigate(Screen.Students.route) }
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    MenuCard(
                        modifier = Modifier.weight(1f),
                        title = "Sınaq Nəticələri",
                        subtitle = "Bal və yer yoxlama",
                        icon = Icons.Default.Search,
                        onClick = { onNavigate(Screen.ExamResults.route) }
                    )

                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    MenuCard(
                        modifier = Modifier.weight(1f),
                        title = "Onlayn İzləmə",
                        subtitle = "Canlı şagird izləmə",
                        icon = Icons.Default.Visibility,
                        onClick = { onNavigate(Screen.Tracking.route) }
                    )
                    MenuCard(
                        modifier = Modifier.weight(1f),
                        title = "Uğurlarımız",
                        subtitle = "600+ bal toplayanlar",
                        icon = Icons.Default.EmojiEvents,
                        onClick = { onNavigate(Screen.Achievements.route) }
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    MenuCard(
                        modifier = Modifier.weight(1f),
                        title = "Haqqımızda",
                        subtitle = "Mərkəz haqqında",
                        icon = Icons.Default.Info,
                        onClick = { onNavigate(Screen.About.route) }
                    )
                    MenuCard(
                        modifier = Modifier.weight(1f),
                        title = "Əlaqə",
                        subtitle = "Bizimlə əlaqə",
                        icon = Icons.Default.Phone,
                        onClick = { onNavigate(Screen.Contact.route) }
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    MenuCard(
                        modifier = Modifier.weight(1f),
                        title = "Ünvanlar",
                        subtitle = "Filiallar",
                        icon = Icons.Default.LocationOn,
                        onClick = { onNavigate(Screen.Address.route) }
                    )
                    // Placeholder card to balance the grid
                    Box(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
fun StatCard(modifier: Modifier = Modifier, title: String, value: String, icon: ImageVector) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(UgurSecondary.copy(alpha = 0.2f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(imageVector = icon, contentDescription = null, tint = UgurPrimary)
            }
            Text(text = value, fontWeight = FontWeight.Bold, fontSize = 18.sp, color = MaterialTheme.colorScheme.onSurface)
            Text(text = title, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
        }
    }
}

@Composable
fun MenuCard(
    modifier: Modifier = Modifier,
    title: String,
    subtitle: String,
    icon: ImageVector,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(UgurPrimary.copy(alpha = 0.1f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(imageVector = icon, contentDescription = null, tint = UgurPrimary)
            }
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(text = title, fontWeight = FontWeight.Bold, fontSize = 15.sp, color = MaterialTheme.colorScheme.onSurface)
                Text(text = subtitle, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
            }
        }
    }
}
