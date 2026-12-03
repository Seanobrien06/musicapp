package setu.ie.service

import setu.ie.model.PlayRecord

class PlayService {
    private var plays = ArrayList<PlayRecord>()
    private var lastId = 0

    private fun getId(): Int = ++lastId

    fun recordPlay(
        songId: Int,
        percentListened: Int,
    ): Boolean {
        if (percentListened !in 0..100) return false
        plays.add(PlayRecord(getId(), songId, percentListened))
        return true
    }

    fun getPlaysForSong(songId: Int): List<PlayRecord> = plays.filter { it.songId == songId }

    fun playCount(songId: Int): Int = getPlaysForSong(songId).size

    fun finishedCount(songId: Int): Int = getPlaysForSong(songId).count { it.percentListened == 100 }

    fun averagePercent(songId: Int): Double {
        val songPlays = getPlaysForSong(songId)
        return if (songPlays.isEmpty()) 0.0 else songPlays.map { it.percentListened }.average()
    }

    fun mostPlayedSongIds(): List<Int> =
        plays
            .groupingBy { it.songId }
            .eachCount()
            .entries
            .sortedByDescending { it.value }
            .map { it.key }

    fun removePlaysForSong(songId: Int) {
        plays.removeIf { it.songId == songId }
    }
}
