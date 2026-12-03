package setu.ie.service

import setu.ie.model.Playlist

class PlaylistService {
    private var playlists = ArrayList<Playlist>()
    private var lastId = 0

    private fun getId(): Int = ++lastId

    fun addPlaylist(playlist: Playlist) {
        playlist.id = getId()
        playlists.add(playlist)
    }

    fun getPlaylists(): List<Playlist> = playlists

    fun findPlaylistById(id: Int): Playlist? = playlists.find { it.id == id }

    fun updatePlaylist(
        id: Int,
        updated: Playlist,
    ): Boolean {
        val index = playlists.indexOfFirst { it.id == id }
        if (index == -1) return false
        updated.id = id
        playlists[index] = updated
        return true
    }

    fun deletePlaylist(id: Int): Boolean = playlists.removeIf { it.id == id }

    fun numberOfPlaylists() = playlists.size
}
