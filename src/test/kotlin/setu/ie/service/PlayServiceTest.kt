package setu.ie.service

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

class PlayServiceTest {
    private lateinit var plays: PlayService

    @BeforeEach
    fun setup() {
        plays = PlayService()
    }

    @Test
    fun `recordPlay accepts a percentage from 0 to 100`() {
        assertTrue(plays.recordPlay(1, 0))
        assertTrue(plays.recordPlay(1, 100))
        assertEquals(2, plays.playCount(1))
    }

    @Test
    fun `recordPlay rejects a percentage outside 0 to 100`() {
        assertFalse(plays.recordPlay(1, -1))
        assertFalse(plays.recordPlay(1, 101))
        assertEquals(0, plays.playCount(1))
    }

    @Test
    fun `playCount only counts plays of that song`() {
        plays.recordPlay(1, 50)
        plays.recordPlay(2, 50)
        plays.recordPlay(1, 80)
        assertEquals(2, plays.playCount(1))
        assertEquals(1, plays.playCount(2))
    }

    @Test
    fun `finishedCount only counts plays listened to 100 percent`() {
        plays.recordPlay(1, 100)
        plays.recordPlay(1, 99)
        plays.recordPlay(1, 100)
        assertEquals(2, plays.finishedCount(1))
    }

    @Test
    fun `averagePercent is the mean of the plays`() {
        plays.recordPlay(1, 100)
        plays.recordPlay(1, 50)
        assertEquals(75.0, plays.averagePercent(1))
    }

    @Test
    fun `averagePercent is zero when the song has no plays`() {
        assertEquals(0.0, plays.averagePercent(1))
    }

    @Test
    fun `mostPlayedSongIds orders songs by number of plays`() {
        plays.recordPlay(1, 100)
        plays.recordPlay(2, 100)
        plays.recordPlay(2, 100)
        plays.recordPlay(3, 100)
        plays.recordPlay(2, 100)
        plays.recordPlay(3, 100)
        assertEquals(listOf(2, 3, 1), plays.mostPlayedSongIds())
    }

    @Test
    fun `removePlaysForSong deletes that songs plays only`() {
        plays.recordPlay(1, 100)
        plays.recordPlay(2, 100)
        plays.removePlaysForSong(1)
        assertEquals(0, plays.playCount(1))
        assertEquals(1, plays.playCount(2))
    }
}
