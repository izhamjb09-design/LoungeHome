package com.example.loungehome

data class Title(val name: String, val sub: String, val colors: Pair<Long, Long>, val isNew: Boolean = false)
data class MediaRow(val title: String, val items: List<Title>)
data class DockApp(val name: String, val code: String, val color: Long)

object Catalog {
    val rows = listOf(
        MediaRow("Filem pilihan", listOf(
            Title("Laskar Pelangi", "Drama · 2008", 0xFFE8772E to 0xFF7A2E0E),
            Title("Ola Bola", "Sukan · 2016", 0xFF3FB8AF to 0xFF14404A),
            Title("Dilan 1990", "Romantik · 2018", 0xFF7B6CF6 to 0xFF22195A, isNew = true)
        )),
        MediaRow("Lagu Melayu", listOf(
            Title("Gerimis Mengundang", "Sheila Majid", 0xFFE25A7A to 0xFF4A1630),
            Title("Cindai", "Siti Nurhaliza", 0xFFF2C14E to 0xFF5C4208),
            Title("Yolanda", "Kangen Band", 0xFF3FB8AF to 0xFF14404A, isNew = true)
        ))
    )

    val dock = listOf(
        DockApp("Utama", "UT", 0xFFF2A93B),
        DockApp("Strim 1", "S1", 0xFF3FB8AF),
        DockApp("Strim 2", "S2", 0xFFE25A7A),
        DockApp("Filem Saya", "FS", 0xFF8B7CF6),
        DockApp("Muzik", "MZ", 0xFFF2C14E),
        DockApp("Aplikasi", "AP", 0xFF8A94A6)
    )
}
