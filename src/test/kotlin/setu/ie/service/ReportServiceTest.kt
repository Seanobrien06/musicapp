package setu.ie.service

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import setu.ie.model.Playlist
import setu.ie.model.Song

class ReportServiceTest {
    private lateinit var songService: SongService
    private lateinit var playlistService: PlaylistService
    private lateinit var links: PlaylistSongService
    private lateinit var reports: ReportService

    @BeforeEach
    fun setup() {
        songService = SongService()
        playlistService = PlaylistService()
        links = PlaylistSongService()
        reports = ReportService(songService, playlistService, links)

        songService.addSong(Song(0, "One", "A", "X", 2000, 100, "rock"))
        songService.addSong(Song(0, "Two", "B", "X", 2001, 200, "pop"))
        songService.addSong(Song(0, "Three", "C", "X", 2002, 300, "rock"))
        playlistService.addPlaylist(Playlist(0, "Short", "s"))
        playlistService.addPlaylist(Playlist(0, "Long", "l"))
    }

    @Test
    fun `songsNotInAnyPlaylist excludes songs that have a link`() {
        links.addSongToPlaylist(1, 1)
        assertEquals(listOf(2, 3), reports.songsNotInAnyPlaylist().map { it.id })
    }

    @Test
    fun `playlistsForSong returns every playlist the song is in`() {
        links.addSongToPlaylist(1, 1)
        links.addSongToPlaylist(2, 1)
        assertEquals(listOf("Short", "Long"), reports.playlistsForSong(1).map { it.name })
    }

    @Test
    fun `playlistDurationSeconds adds up the song lengths`() {
        links.addSongToPlaylist(2, 2)
        links.addSongToPlaylist(2, 3)
        assertEquals(500, reports.playlistDurationSeconds(2))
    }

    @Test
    fun `playlistDurationSeconds is zero for an empty playlist`() {
        assertEquals(0, reports.playlistDurationSeconds(1))
    }

    @Test
    fun `longestPlaylist returns the playlist with the greatest total length`() {
        links.addSongToPlaylist(1, 1)
        links.addSongToPlaylist(2, 2)
        links.addSongToPlaylist(2, 3)
        assertEquals("Long", reports.longestPlaylist()?.name)
    }

    @Test
    fun `longestPlaylist is null when there are no playlists`() {
        val empty = ReportService(SongService(), PlaylistService(), PlaylistSongService())
        assertNull(empty.longestPlaylist())
    }
}
