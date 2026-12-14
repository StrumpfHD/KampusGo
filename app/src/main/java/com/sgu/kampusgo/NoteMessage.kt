package com.sgu.kampusgo

// A blank title becomes "Saved a note". Spaces around a title are dropped, the words stay.
fun savedNoteTitle(title: String): String {
    val trimmed = title.trim()
    return if (trimmed.isEmpty()) "Saved a note" else "Saved: $trimmed"
}
