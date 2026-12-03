package setu.ie.model

data class Song(
    var id: Int = 0,
    var title: String = "",
    var artist: String = "",
    var album: String = "",
    var year: Int = 0,
    var lengthSeconds: Int = 0,
    var genre: String = "",
) {
    override fun toString(): String =
        "($id) $title - $artist | Album: $album | $year | $genre | ${lengthSeconds / 60}:${"%02d".format(lengthSeconds % 60)}"
}
