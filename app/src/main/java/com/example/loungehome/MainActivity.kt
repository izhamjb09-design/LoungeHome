package com.example.loungehome

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(
                colorScheme = darkColorScheme(
                    primary = Color(0xFFF2A93B),
                    background = Color(0xFF0B0D10),
                    surface = Color(0xFF13171E),
                    onBackground = Color(0xFFEDEBE6),
                    onSurface = Color(0xFFEDEBE6)
                )
            ) {
                HomeScreen()
            }
        }
    }
}

@Composable
fun HomeScreen() {
    Column(
        Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
    ) {
        Hero()
        LazyColumn(Modifier.weight(1f)) {
            items(Catalog.rows) { row -> MediaRowView(row) }
        }
        Dock()
    }
}

@Composable
fun Hero() {
    Box(
        Modifier
            .padding(20.dp)
            .fillMaxWidth()
            .height(260.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(Brush.linearGradient(listOf(Color(0xFF2A2236), Color(0xFF0F151C))))
            .padding(24.dp),
        contentAlignment = Alignment.BottomStart
    ) {
        Column {
            Text("Sambung semula dari tadi", color = Color(0xFF9AA3B2), fontSize = 14.sp)
            Text(
                "Malam ini, cerita baharu",
                color = Color(0xFFEDEBE6),
                fontSize = 34.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(16.dp))
            Button(onClick = { }) { Text("Tonton sekarang") }
        }
    }
}

@Composable
fun MediaRowView(row: MediaRow) {
    Column(Modifier.padding(top = 20.dp)) {
        Text(
            row.title,
            fontSize = 17.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(horizontal = 20.dp)
        )
        Spacer(Modifier.height(10.dp))
        LazyRow(
            contentPadding = PaddingValues(horizontal = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            items(row.items) { title -> TitleCard(title) }
        }
    }
}

@Composable
fun TitleCard(t: Title) {
    Column(Modifier.width(220.dp)) {
        Box(
            Modifier
                .fillMaxWidth()
                .aspectRatio(16f / 9f)
                .clip(RoundedCornerShape(16.dp))
                .background(Brush.linearGradient(listOf(Color(t.colors.first), Color(t.colors.second))))
        )
        Spacer(Modifier.height(8.dp))
        Text(t.name, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
        Text(t.sub, color = Color(0xFF9AA3B2), fontSize = 12.sp)
    }
}

@Composable
fun Dock() {
    Row(
        Modifier
            .fillMaxWidth()
            .padding(20.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(Color(0xFF13171E))
            .padding(12.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        Catalog.dock.forEach { app ->
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(
                    Modifier
                        .size(52.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color(app.color)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(app.code, color = Color(0xFF111111), fontWeight = FontWeight.Bold)
                }
                Text(app.name, fontSize = 11.sp, color = Color(0xFF9AA3B2))
            }
        }
    }
}
