

package setu.ie.service

import setu.ie.model.Song

class SongService {
    private var songs = ArrayList<Song>()
    private var lastId = 0

    private fun getId(): Int = ++lastId

    fun addSong(song: Song) {
        song.id = getId()
        songs.add(song)
    }

    fun getSongs(): List<Song> = songs

    fun findSongById(id: Int): Song? = songs.find { it.id == id }

    fun updateSong(
        id: Int,
        updated: Song,
    ): Boolean {
        val index = songs.indexOfFirst { it.id == id }
        if (index == -1) return false
        updated.id = id
        songs[index] = updated
        return true
    }

    fun deleteSong(id: Int): Boolean = songs.removeIf { it.id == id }

    fun numberOfSongs() = songs.size
}
