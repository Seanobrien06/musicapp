package setu.ie.service

import setu.ie.model.Playlist
import setu.ie.model.Song

class ReportService(
    private val songService: SongService,
    private val playlistService: PlaylistService,
    private val playlistSongService: PlaylistSongService,
) {
    fun songsNotInAnyPlaylist(): List<Song> = songService.getSongs().filter { playlistSongService.getPlaylistIdsForSong(it.id).isEmpty() }

    fun playlistsForSong(songId: Int): List<Playlist> =
        playlistSongService.getPlaylistIdsForSong(songId).mapNotNull { playlistService.findPlaylistById(it) }

    fun playlistDurationSeconds(playlistId: Int): Int =
        playlistSongService
            .getSongIdsForPlaylist(playlistId)
            .mapNotNull { songService.findSongById(it) }
            .sumOf { it.lengthSeconds }

    fun longestPlaylist(): Playlist? = playlistService.getPlaylists().maxByOrNull { playlistDurationSeconds(it.id) }
}
