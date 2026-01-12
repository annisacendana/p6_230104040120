package id.antasari.p6_230104040120.data

import androidx.compose.runtime.mutableStateListOf

object DiaryStore {

    private var nextId = 3

    val diaries = mutableStateListOf(
        Diary(1, "Catatan 1", "Isi catatan pertama"),
        Diary(2, "Catatan 2", "Isi catatan kedua")
    )

    fun add(title: String, content: String) {
        diaries.add(Diary(nextId++, title, content))
    }

    fun update(id: Int, title: String, content: String) {
        val index = diaries.indexOfFirst { it.id == id }
        if (index != -1) {
            diaries[index] = diaries[index].copy(
                title = title,
                content = content
            )
        }
    }

    fun delete(id: Int) {
        diaries.removeAll { it.id == id }
    }

    fun getById(id: Int): Diary? =
        diaries.find { it.id == id }
}
