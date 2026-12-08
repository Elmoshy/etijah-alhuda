package com.etijah.alhuda

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF0A0A10)
private val SurfaceDark = Color(0xFF171720)
private val Gold = Color(0xFFC9A84C)
private val Muted = Color(0xFFAAA8B4)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { EtijahApp() }
    }
}

private data class Destination(val id: String, val title: String, val icon: androidx.compose.ui.graphics.vector.ImageVector)
private val destinations = listOf(
    Destination("home", "الرئيسية", Icons.Default.Home),
    Destination("quran", "القرآن", Icons.Default.MenuBook),
    Destination("adhkar", "الأذكار", Icons.Default.AutoAwesome),
    Destination("qibla", "القبلة", Icons.Default.Explore),
    Destination("tasbih", "السبحة", Icons.Default.Fingerprint),
    Destination("calendar", "التقويم", Icons.Default.CalendarMonth),
    Destination("settings", "الإعدادات", Icons.Default.Settings)
)

@Composable
private fun EtijahApp() {
    var selected by remember { mutableStateOf("home") }
    var dark by remember { mutableStateOf(true) }
    val bg = if (dark) Ink else Color(0xFFF7F4EC)
    val fg = if (dark) Color.White else Color(0xFF24212A)
    MaterialTheme(colorScheme = if (dark) darkColorScheme(primary = Gold, background = bg, surface = SurfaceDark) else lightColorScheme(primary = Gold, background = bg)) {
        Scaffold(
            containerColor = bg,
            topBar = {
                Row(Modifier.fillMaxWidth().background(bg).padding(horizontal = 18.dp, vertical = 14.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text("ETIJAH ALHUDA", color = Gold, fontSize = 12.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                        Text("اتجاه الهدى", color = fg, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    }
                    IconButton(onClick = { dark = !dark }) { Icon(Icons.Default.Contrast, "تغيير المظهر", tint = Gold) }
                }
            },
            bottomBar = {
                NavigationBar(containerColor = SurfaceDark) {
                    destinations.take(5).forEach { item ->
                        NavigationBarItem(selected = selected == item.id, onClick = { selected = item.id }, icon = { Icon(item.icon, item.title) }, label = { Text(item.title, fontSize = 10.sp) })
                    }
                }
            }
        ) { padding ->
            LazyColumn(Modifier.fillMaxSize().padding(padding).padding(horizontal = 16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                item { when (selected) {
                    "home" -> HomeScreen(fg)
                    "quran" -> FeatureScreen("القرآن الكريم", "المصحف • السور • الأجزاء • القراء", fg)
                    "adhkar" -> FeatureScreen("الأذكار والأدعية", "أذكار الصباح والمساء والنوم وبعد الصلاة", fg)
                    "qibla" -> FeatureScreen("اتجاه القبلة", "تحديد الاتجاه باستخدام الموقع وبوصلة الجهاز", fg)
                    "tasbih" -> TasbihScreen(fg)
                    "calendar" -> FeatureScreen("التقويم", "التقويم الميلادي والهجري والمناسبات الإسلامية", fg)
                    "settings" -> FeatureScreen("الإعدادات", "المظهر • ضبط التاريخ الهجري • مواقيت الصلاة والتنبيهات", fg)
                } }
                item {
                    destinations.drop(5).forEach { item ->
                        OutlinedButton(onClick = { selected = item.id }, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.outlinedButtonColors(contentColor = Gold)) {
                            Icon(item.icon, null); Spacer(Modifier.width(8.dp)); Text(item.title)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun HomeScreen(fg: Color) {
    val time = remember { java.text.SimpleDateFormat("hh:mm a", java.util.Locale("ar")).format(java.util.Date()) }
    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Column(Modifier.fillMaxWidth().background(SurfaceDark, RoundedCornerShape(24.dp)).padding(22.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text("السلام عليكم", color = Muted)
            Spacer(Modifier.height(8.dp))
            Text(time, color = Gold, fontSize = 42.sp, fontWeight = FontWeight.Bold)
            Text("اختر الدولة والمدينة لعرض مواقيت الصلاة", color = Muted, fontSize = 13.sp)
        }
        Text("مواقيت الصلاة", color = fg, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        listOf("الفجر", "الشروق", "الظهر", "العصر", "المغرب", "العشاء").forEach { name ->
            Row(Modifier.fillMaxWidth().background(SurfaceDark, RoundedCornerShape(14.dp)).padding(16.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(name, color = fg); Text("—:—", color = Gold, fontWeight = FontWeight.Bold)
            }
        }
        Text("ذكر اليوم", color = Gold, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Text("سبحان الله وبحمده سبحان الله العظيم", color = fg, fontSize = 20.sp)
    }
}

@Composable
private fun FeatureScreen(title: String, description: String, fg: Color) {
    Column(Modifier.fillMaxWidth().background(SurfaceDark, RoundedCornerShape(22.dp)).padding(22.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(title, color = Gold, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Text(description, color = fg, fontSize = 15.sp)
        Text("يجري نقل الوظائف والبيانات الأصلية من موقع اتجاه الهدى إلى هذه الشاشة", color = Muted, fontSize = 12.sp)
    }
}

@Composable
private fun TasbihScreen(fg: Color) {
    var count by remember { mutableIntStateOf(0) }
    var target by remember { mutableIntStateOf(33) }
    Column(Modifier.fillMaxWidth().padding(vertical = 24.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(18.dp)) {
        Text("السبحة الرقمية", color = Gold, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Box(Modifier.size(230.dp).background(SurfaceDark, RoundedCornerShape(120.dp)).clickable { count = if (count + 1 >= target) 0 else count + 1 }, contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(count.toString(), color = fg, fontSize = 56.sp, fontWeight = FontWeight.Bold)
                Text("من $target", color = Gold)
            }
        }
        Text("سبحان الله", color = fg, fontSize = 20.sp)
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            OutlinedButton(onClick = { count = 0 }) { Text("إعادة") }
            OutlinedButton(onClick = { if (count > 0) count-- }) { Text("تراجع") }
            OutlinedButton(onClick = { target = if (target == 33) 100 else 33; count = 0 }) { Text("العدد: $target") }
        }
    }
}
