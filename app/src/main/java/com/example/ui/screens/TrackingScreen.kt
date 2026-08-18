package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.UgurPrimary
import com.example.ui.theme.UgurSecondary
import com.example.ui.theme.UgurAccentGreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TrackingScreen() {
    var isTrackingActive by remember { mutableStateOf(true) }
    var selectedStudent by remember { mutableStateOf("Elmir Məmmədov (11-ci sinif)") }

    val trackingLogs = listOf(
        Triple("08:30", "Mərkəzə daxil oldu (Giriş kartı oxundu)", Icons.Default.CheckCircle),
        Triple("09:00", "Riyaziyyat dərsində iştirak edir", Icons.Default.School),
        Triple("10:45", "Fizika sınaq imtahanı tamamlandı (Nəticə: 92 bal)", Icons.Default.EmojiEvents),
        Triple("12:30", "Nahar fasiləsi / Mərkəzdə", Icons.Default.Restaurant),
        Triple("14:00", "İngilis dili danışıq dərsi başladı", Icons.Default.RecordVoiceOver)
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Onlayn Şagird İzləmə Sistemi", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = UgurPrimary,
                    titleContentColor = Color.White
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(MaterialTheme.colorScheme.background)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Status Card with Switch
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(12.dp)
                                    .clip(CircleShape)
                                    .background(if (isTrackingActive) UgurAccentGreen else Color.Gray)
                            ) {
                                if (isTrackingActive) {
                                    // Pulse indicator effect
                                }
                            }
                            Text(
                                text = if (isTrackingActive) "Canlı İzləmə Aktivdir" else "Canlı İzləmə Dayandırılıb",
                                fontWeight = FontWeight.Bold,
                                color = if (isTrackingActive) UgurAccentGreen else Color.Gray
                            )
                        }
                        Switch(
                            checked = isTrackingActive,
                            onCheckedChange = { isTrackingActive = it },
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = UgurSecondary,
                                checkedTrackColor = UgurPrimary
                            )
                        )
                    }

                    Divider(color = MaterialTheme.colorScheme.outlineVariant)

                    Text(
                        text = "Şagird: $selectedStudent",
                        fontWeight = FontWeight.Medium,
                        fontSize = 15.sp
                    )

                    Text(
                        text = "Real vaxt rejimində davamiyyət, dərs iştirakı və sınaq nəticələri avtomatik olaraq izlənilir və valideynə ötürülür.",
                        fontSize = 13.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Quick Stats Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Card(
                    modifier = Modifier.weight(1f),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(Icons.Default.Timer, contentDescription = null, tint = UgurPrimary)
                        Text(text = "Dərs Saatı", fontSize = 12.sp, color = MaterialTheme.colorScheme.onPrimaryContainer)
                        Text(text = "28 Saat / Həftə", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = UgurPrimary)
                    }
                }

                Card(
                    modifier = Modifier.weight(1f),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(Icons.Default.CheckCircle, contentDescription = null, tint = UgurSecondary)
                        Text(text = "Davamiyyət", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSecondaryContainer)
                        Text(text = "98%", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = UgurSecondary)
                    }
                }
            }

            // Timeline / Activity Logs
            Text(
                text = "Günün Canlı Fəaliyyət Jurnalı",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                color = MaterialTheme.colorScheme.onBackground
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    trackingLogs.forEach { (time, description, icon) ->
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(36.dp)
                                    .clip(CircleShape)
                                    .background(MaterialTheme.colorScheme.primaryContainer),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = icon,
                                    contentDescription = null,
                                    tint = UgurPrimary,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = time,
                                    fontSize = 11.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    fontWeight = FontWeight.SemiBold
                                )
                                Text(
                                    text = description,
                                    fontSize = 14.sp,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    fontWeight = FontWeight.Medium
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
