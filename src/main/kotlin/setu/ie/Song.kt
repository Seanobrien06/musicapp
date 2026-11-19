package setu.ie



data class Song(
    val id: Int,
    var title: String,
    var artist: String,
    var album: String,
    var year: Int,
    var lengthSeconds: Int,
    var genre: String
)