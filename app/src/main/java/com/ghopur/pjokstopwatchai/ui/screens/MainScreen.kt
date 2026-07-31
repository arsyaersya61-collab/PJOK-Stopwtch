package com.ghopur.pjokstopwatchai.ui.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String, val title: String, val icon: ImageVector) {
    object Dashboard : Screen("dashboard", "Dashboard", Icons.Default.Dashboard)
    object Stopwatch : Screen("stopwatch", "Stopwatch", Icons.Default.Timer)
    object PosTes : Screen("postes", "Pos Tes", Icons.Default.FitnessCenter)
    object Riwayat : Screen("riwayat", "Riwayat", Icons.Default.History)
    object Rekap : Screen("rekap", "Rekap", Icons.Default.Assessment)
    object Siswa : Screen("siswa", "Data Siswa", Icons.Default.People)
    object Absensi : Screen("absensi", "Absensi", Icons.Default.CheckCircle)
    object KameraAI : Screen("kamera", "Kamera AI", Icons.Default.CameraAlt)
    object Settings : Screen("settings", "Pengaturan", Icons.Default.Settings)
}

@Composable
fun MainScreen() {
    var currentScreen by remember { mutableStateOf<Screen>(Screen.Dashboard) }

    val bottomNavItems = listOf(
        Screen.Dashboard,
        Screen.Stopwatch,
        Screen.PosTes,
        Screen.Riwayat,
        Screen.Rekap
    )

    Scaffold(
        bottomBar = {
            NavigationBar {
                bottomNavItems.forEach { screen ->
                    NavigationBarItem(
                        icon = { Icon(screen.icon, contentDescription = screen.title) },
                        label = { Text(screen.title) },
                        selected = currentScreen == screen,
                        onClick = { currentScreen = screen }
                    )
                }
            }
        }
    ) { innerPadding ->
        Surface(modifier = Modifier.padding(innerPadding)) {
            when (currentScreen) {
                Screen.Dashboard -> DashboardScreen(onNavigate = { currentScreen = it })
                Screen.Stopwatch -> StopwatchScreen()
                Screen.PosTes -> FitnessTestScreen()
                Screen.Riwayat -> HistoryScreen()
                Screen.Rekap -> RecapScreen()
                Screen.Siswa -> StudentsScreen()
                Screen.Absensi -> AbsensiScreen()
                Screen.KameraAI -> AICameraScreen()
                Screen.Settings -> SettingsScreen()
            }
        }
    }
}

@Composable
fun DashboardScreen(onNavigate: (Screen) -> Unit) {
    // UI Dashboard Native Kotlin Compose
    Text(text = "Dashboard PJOK Stopwatch AI - SD Negeri Padasari 02 (2026/2027)")
}

@Composable
fun StopwatchScreen() {
    Text(text = "Stopwatch Multi-Channel Precision Timer")
}

@Composable
fun FitnessTestScreen() {
    Text(text = "Pos Tes Kebugaran Jasmani Indonesia (TKJI/TKPN)")
}

@Composable
fun HistoryScreen() {
    Text(text = "Riwayat Penilaian Tes Siswa")
}

@Composable
fun RecapScreen() {
    Text(text = "Rekapitulasi Nilai & Kategori Kebugaran Jasmani")
}

@Composable
fun StudentsScreen() {
    Text(text = "Manajemen Data Siswa")
}

@Composable
fun AbsensiScreen() {
    Text(text = "Absensi Kehadiran Siswa Lapangan")
}

@Composable
fun AICameraScreen() {
    Text(text = "Deteksi AI Kamera Gerak Tes PJOK")
}

@Composable
fun SettingsScreen() {
    Text(text = "Pengaturan Sekolah & Norma Nilai (TP 2026/2027)")
}
