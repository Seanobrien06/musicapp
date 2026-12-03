package setu.ie.model

data class Playlist(
    var id: Int = 0,
    var name: String = "",
    var description: String = "",
) {
    override fun toString(): String = "($id) $name - $description"
}
