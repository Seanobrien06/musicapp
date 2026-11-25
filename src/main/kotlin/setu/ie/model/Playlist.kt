package setu.ie.model



data class Playlist(
    val id: Int,
    var name: String,
    var description: String,
    val songIds: MutableList<Int> = mutableListOf()
)