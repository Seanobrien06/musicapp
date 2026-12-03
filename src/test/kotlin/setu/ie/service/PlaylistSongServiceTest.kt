package setu.ie.service

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

class PlaylistSongServiceTest {
    private lateinit var links: PlaylistSongService

    @BeforeEach
    fun setup() {
        links = PlaylistSongService()
    }

    @Test
    fun `addSongToPlaylist returns true for a new link`() {
        assertTrue(links.addSongToPlaylist(1, 1))
    }

    @Test
    fun `addSongToPlaylist refuses a duplicate link`() {
        links.addSongToPlaylist(1, 1)
        assertFalse(links.addSongToPlaylist(1, 1))
        assertEquals(1, links.getSongIdsForPlaylist(1).size)
    }

    @Test
    fun `a playlist can hold many songs`() {
        links.addSongToPlaylist(1, 1)
        links.addSongToPlaylist(1, 2)
        assertEquals(listOf(1, 2), links.getSongIdsForPlaylist(1))
    }

    @Test
    fun `a song can be in many playlists`() {
        links.addSongToPlaylist(1, 5)
        links.addSongToPlaylist(2, 5)
        assertEquals(listOf(1, 2), links.getPlaylistIdsForSong(5))
    }

    @Test
    fun `removeSongFromPlaylist removes only that link`() {
        links.addSongToPlaylist(1, 1)
        links.addSongToPlaylist(1, 2)
        assertTrue(links.removeSongFromPlaylist(1, 1))
        assertEquals(listOf(2), links.getSongIdsForPlaylist(1))
    }

    @Test
    fun `removeSongFromPlaylist returns false when the link does not exist`() {
        assertFalse(links.removeSongFromPlaylist(1, 1))
    }

    @Test
    fun `removeLinksForSong removes the song from every playlist`() {
        links.addSongToPlaylist(1, 5)
        links.addSongToPlaylist(2, 5)
        links.addSongToPlaylist(2, 6)
        links.removeLinksForSong(5)
        assertTrue(links.getPlaylistIdsForSong(5).isEmpty())
        assertEquals(listOf(6), links.getSongIdsForPlaylist(2))
    }

    @Test
    fun `removeLinksForPlaylist removes every song from that playlist`() {
        links.addSongToPlaylist(1, 1)
        links.addSongToPlaylist(1, 2)
        links.addSongToPlaylist(2, 1)
        links.removeLinksForPlaylist(1)
        assertTrue(links.getSongIdsForPlaylist(1).isEmpty())
        assertEquals(listOf(1), links.getSongIdsForPlaylist(2))
    }
}
