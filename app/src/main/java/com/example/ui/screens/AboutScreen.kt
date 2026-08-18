package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.UgurPrimary
import com.example.ui.theme.UgurSecondary

@Composable
fun AboutScreen() {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "Haqqımızda",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "Uğur Hazırlıq Mərkəzi haqqında ətraflı məlumat",
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
                )
            }
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(Icons.Default.Info, contentDescription = null, tint = UgurPrimary, modifier = Modifier.size(28.dp))
                        Text(text = "Bizimlə Uğura Doğru", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = MaterialTheme.colorScheme.onSurface)
                    }
                    Divider(color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f))
                    Text(
                        text = "Uğur Hazırlıq Mərkəzi 2011-ci ildən etibarən Azərbaycan Respublikasında abituriyent və şagird hazırlığı sahəsində ən nüfuzlu təhsil müəssisələrindən biri olmuşdur. Məqsədimiz hər bir şagirdin potensialını maksimum səviyyədə açmaq, onları ölkəmizin aparıcı universitetlərinə hazırlamaq və keyfiyyətli təhsil təmin etməkdir.",
                        fontSize = 14.sp,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.85f),
                        lineHeight = 22.sp
                    )
                    Text(
                        text = "Müasir dərsliklər, fərdi yanaşma, həftəlik sınaq imtahanları və peşəkar psixoloji dəstək ilə şagirdlərimizin uğurunu təmin edirik.",
                        fontSize = 14.sp,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.85f),
                        lineHeight = 22.sp
                    )
                }
            }
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = UgurPrimary)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(text = "Bizim Üstünlüklərimiz", color = UgurSecondary, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Text(text = "• Peşəkar və təcrübəli müəllim kollektivi\n• Həftəlik Dövlət İmtahan Mərkəzi (DİM) standartlarına uyğun sınaqlar\n• İntensiv təkrar və dərsdənkənar məşğələlər\n• Valideynlərlə daimi əlaqə və hesabat sistemi", color = androidx.compose.ui.graphics.Color.White, fontSize = 14.sp, lineHeight = 22.sp)
                }
            }
        }
    }
}
