package setu.ie.service

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import setu.ie.model.Playlist

class PlaylistServiceTest {
    private lateinit var playlistService: PlaylistService

    @BeforeEach
    fun setup() {
        playlistService = PlaylistService()
    }

    @Test
    fun `addPlaylist assigns ids starting at 1 and counting up`() {
        playlistService.addPlaylist(Playlist(0, "Gym", "Workout"))
        playlistService.addPlaylist(Playlist(0, "Chill", "Relax"))
        assertEquals(listOf(1, 2), playlistService.getPlaylists().map { it.id })
        assertEquals(2, playlistService.numberOfPlaylists())
    }

    @Test
    fun `findPlaylistById returns null for an unknown id`() {
        assertNull(playlistService.findPlaylistById(99))
    }

    @Test
    fun `updatePlaylist changes the name and keeps the id`() {
        playlistService.addPlaylist(Playlist(0, "Old", "Old description"))
        assertTrue(playlistService.updatePlaylist(1, Playlist(0, "New", "New description")))
        assertEquals("New", playlistService.findPlaylistById(1)?.name)
        assertEquals(1, playlistService.findPlaylistById(1)?.id)
    }

    @Test
    fun `updatePlaylist returns false for an unknown id`() {
        assertFalse(playlistService.updatePlaylist(99, Playlist(0, "X", "Y")))
    }

    @Test
    fun `deletePlaylist removes it`() {
        playlistService.addPlaylist(Playlist(0, "Gym", "Workout"))
        assertTrue(playlistService.deletePlaylist(1))
        assertEquals(0, playlistService.numberOfPlaylists())
    }

    @Test
    fun `deletePlaylist returns false for an unknown id`() {
        assertFalse(playlistService.deletePlaylist(99))
    }
}
