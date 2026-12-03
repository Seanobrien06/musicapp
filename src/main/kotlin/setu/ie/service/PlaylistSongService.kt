package setu.ie.service

import setu.ie.model.PlaylistSong

class PlaylistSongService {
    private var links = ArrayList<PlaylistSong>()

    fun addSongToPlaylist(
        playlistId: Int,
        songId: Int,
    ): Boolean {
        if (links.any { it.playlistId == playlistId && it.songId == songId }) {
            return false
        }
        links.add(PlaylistSong(playlistId, songId))
        return true
    }

    fun removeSongFromPlaylist(
        playlistId: Int,
        songId: Int,
    ): Boolean = links.removeIf { it.playlistId == playlistId && it.songId == songId }

    fun getSongIdsForPlaylist(playlistId: Int): List<Int> = links.filter { it.playlistId == playlistId }.map { it.songId }

    fun getPlaylistIdsForSong(songId: Int): List<Int> = links.filter { it.songId == songId }.map { it.playlistId }

    fun removeLinksForSong(songId: Int) {
        links.removeIf { it.songId == songId }
    }

    fun removeLinksForPlaylist(playlistId: Int) {
        links.removeIf { it.playlistId == playlistId }
    }
}
