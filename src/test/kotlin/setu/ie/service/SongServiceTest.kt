package setu.ie.service

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import setu.ie.model.Song

class SongServiceTest {
    private lateinit var songService: SongService

    @BeforeEach
    fun setup() {
        songService = SongService()
    }

    private fun sampleSong(title: String = "Song") = Song(0, title, "Artist", "Album", 2000, 200, "rock")

    @Test
    fun `new service has no songs`() {
        assertEquals(0, songService.numberOfSongs())
        assertTrue(songService.getSongs().isEmpty())
    }

    @Test
    fun `addSong assigns ids starting at 1 and counting up`() {
        songService.addSong(sampleSong("One"))
        songService.addSong(sampleSong("Two"))
        assertEquals(listOf(1, 2), songService.getSongs().map { it.id })
        assertEquals(2, songService.numberOfSongs())
    }

    @Test
    fun `findSongById returns the song when it exists`() {
        songService.addSong(sampleSong("One"))
        assertEquals("One", songService.findSongById(1)?.title)
    }

    @Test
    fun `findSongById returns null for an unknown id`() {
        assertNull(songService.findSongById(99))
    }

    @Test
    fun `updateSong changes the song and keeps its id`() {
        songService.addSong(sampleSong("Old"))
        val updated = Song(0, "New", "New Artist", "New Album", 2020, 300, "pop")

        assertTrue(songService.updateSong(1, updated))

        val song = songService.findSongById(1)
        assertEquals("New", song?.title)
        assertEquals("pop", song?.genre)
        assertEquals(1, song?.id)
    }

    @Test
    fun `updateSong returns false for an unknown id`() {
        assertFalse(songService.updateSong(99, sampleSong()))
    }

    @Test
    fun `deleteSong removes the song`() {
        songService.addSong(sampleSong())
        assertTrue(songService.deleteSong(1))
        assertEquals(0, songService.numberOfSongs())
    }

    @Test
    fun `deleteSong returns false for an unknown id`() {
        assertFalse(songService.deleteSong(99))
    }

    @Test
    fun `ids are not reused after a delete`() {
        songService.addSong(sampleSong("One"))
        songService.addSong(sampleSong("Two"))
        songService.deleteSong(2)
        songService.addSong(sampleSong("Three"))
        assertEquals(listOf(1, 3), songService.getSongs().map { it.id })
    }

    @Test
    fun `searchSongs matches title or artist ignoring case`() {
        songService.addSong(Song(0, "Blue Moon", "Sinatra", "Album", 1960, 180, "jazz"))
        songService.addSong(Song(0, "Other", "Moon Band", "Album", 1990, 200, "rock"))
        songService.addSong(Song(0, "Nothing", "Nobody", "Album", 2000, 200, "pop"))
        assertEquals(2, songService.searchSongs("MOON").size)
    }

    @Test
    fun `getSongsByGenre only returns that genre`() {
        songService.addSong(sampleSong("One"))
        songService.addSong(Song(0, "Two", "Artist", "Album", 2000, 200, "pop"))
        assertEquals(listOf("One"), songService.getSongsByGenre("ROCK").map { it.title })
    }

    @Test
    fun `getSongsByYear returns an empty list when nothing matches`() {
        songService.addSong(sampleSong())
        assertTrue(songService.getSongsByYear(1900).isEmpty())
    }
}
