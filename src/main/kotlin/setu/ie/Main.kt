package setu.ie

import setu.ie.model.Playlist
import setu.ie.model.Song
import setu.ie.service.PlayService
import setu.ie.service.PlaylistService
import setu.ie.service.PlaylistSongService
import setu.ie.service.ReportService
import setu.ie.service.SongService
import setu.ie.utils.readNextInt
import setu.ie.utils.readNextLine
import setu.ie.utils.validRange

val songService = SongService()
val playlistService = PlaylistService()
val playlistSongService = PlaylistSongService()
val playService = PlayService()
val reportService = ReportService(songService, playlistService, playlistSongService)

fun main() {
    loadSampleData()
    runMenu()
}

// -------------------------- MAIN MENU --------------------------

fun mainMenu(): Int {
    print(
        """
        >------------------------------
        >|        Music Library       |
        >------------------------------
        >|  1) Song Menu              |
        >|  2) Playlist Menu          |
        >|  3) Reports and Search     |
        >|  4) Play Menu              |
        >------------------------------
        >|  0) Exit                   |
        >------------------------------
        > """.trimMargin(">"),
    )
    return readNextInt("==>> ")
}

fun runMenu() {
    var input: Int
    do {
        input = mainMenu()
        when (input) {
            1 -> runSongMenu()
            2 -> runPlaylistMenu()
            3 -> runReportMenu()
            4 -> runPlayMenu()
            0 -> println("Exiting App")
            else -> println("Invalid Option")
        }
    } while (input != 0)
}

// -------------------------- SONGS --------------------------

fun songMenu(): Int {
    print(
        """
        >------------------------------
        >|         Song Menu          |
        >------------------------------
        >|  1) Add a Song             |
        >|  2) List Songs             |
        >|  3) Update a Song          |
        >|  4) Delete a Song          |
        >------------------------------
        >|  0) Back                   |
        >------------------------------
        > """.trimMargin(">"),
    )
    return readNextInt("==>> ")
}

fun runSongMenu() {
    var input: Int
    do {
        input = songMenu()
        when (input) {
            1 -> addSong()
            2 -> listSongs()
            3 -> updateSong()
            4 -> deleteSong()
            0 -> println("Returning to main menu")
            else -> println("Invalid Option")
        }
    } while (input != 0)
}

fun readValidYear(): Int {
    var year: Int
    do {
        year = readNextInt("Year (1900-2100): ")
        if (!validRange(year, 1900, 2100)) println("Invalid year, please try again.")
    } while (!validRange(year, 1900, 2100))
    return year
}

fun readValidLength(): Int {
    var seconds: Int
    do {
        seconds = readNextInt("Length in seconds (1-7200): ")
        if (!validRange(seconds, 1, 7200)) println("Invalid length, please try again.")
    } while (!validRange(seconds, 1, 7200))
    return seconds
}

fun addSong() {
    val title = readNextLine("Title: ")
    val artist = readNextLine("Artist: ")
    val album = readNextLine("Album: ")
    val year = readValidYear()
    val length = readValidLength()
    val genre = readNextLine("Genre: ")

    songService.addSong(Song(0, title, artist, album, year, length, genre))
    println("Song added")
}

fun listSongs() {
    val songs = songService.getSongs()
    if (songs.isEmpty()) {
        println("No songs stored")
    } else {
        songs.forEach { println(it) }
        println("There are ${songService.numberOfSongs()} songs")
    }
}

fun updateSong() {
    listSongs()
    val id = readNextInt("ID of song to update: ")
    if (songService.findSongById(id) == null) {
        println("Song not found")
        return
    }
    val title = readNextLine("Title: ")
    val artist = readNextLine("Artist: ")
    val album = readNextLine("Album: ")
    val year = readValidYear()
    val length = readValidLength()
    val genre = readNextLine("Genre: ")

    if (songService.updateSong(id, Song(id, title, artist, album, year, length, genre))) {
        println("Updated")
    } else {
        println("Not found")
    }
}

fun deleteSong() {
    listSongs()
    val id = readNextInt("ID of song to delete: ")
    if (songService.deleteSong(id)) {
        playlistSongService.removeLinksForSong(id)
        playService.removePlaysForSong(id)
        println("Deleted")
    } else {
        println("Not found")
    }
}

// -------------------------- PLAYLISTS --------------------------

fun playlistMenu(): Int {
    print(
        """
        >------------------------------
        >|       Playlist Menu        |
        >------------------------------
        >|  1) Add a Playlist         |
        >|  2) List Playlists         |
        >|  3) Update a Playlist      |
        >|  4) Delete a Playlist      |
        >|  5) Add Song to Playlist   |
        >|  6) Remove Song from List  |
        >|  7) View Songs in Playlist |
        >------------------------------
        >|  0) Back                   |
        >------------------------------
        > """.trimMargin(">"),
    )
    return readNextInt("==>> ")
}

fun runPlaylistMenu() {
    var input: Int
    do {
        input = playlistMenu()
        when (input) {
            1 -> addPlaylist()
            2 -> listPlaylists()
            3 -> updatePlaylist()
            4 -> deletePlaylist()
            5 -> addSongToPlaylist()
            6 -> removeSongFromPlaylist()
            7 -> viewSongsInPlaylist()
            0 -> println("Returning to main menu")
            else -> println("Invalid Option")
        }
    } while (input != 0)
}

fun addPlaylist() {
    val name = readNextLine("Name: ")
    val description = readNextLine("Description: ")

    playlistService.addPlaylist(Playlist(0, name, description))
    println("Playlist added")
}

fun listPlaylists() {
    val playlists = playlistService.getPlaylists()
    if (playlists.isEmpty()) {
        println("No playlists stored")
    } else {
        playlists.forEach { println(it) }
        println("There are ${playlistService.numberOfPlaylists()} playlists")
    }
}

fun updatePlaylist() {
    listPlaylists()
    val id = readNextInt("ID of playlist to update: ")
    if (playlistService.findPlaylistById(id) == null) {
        println("Playlist not found")
        return
    }
    val name = readNextLine("Name: ")
    val description = readNextLine("Description: ")

    if (playlistService.updatePlaylist(id, Playlist(id, name, description))) {
        println("Updated")
    } else {
        println("Not found")
    }
}

fun deletePlaylist() {
    listPlaylists()
    val id = readNextInt("ID of playlist to delete: ")
    if (playlistService.deletePlaylist(id)) {
        playlistSongService.removeLinksForPlaylist(id)
        println("Deleted")
    } else {
        println("Not found")
    }
}

fun addSongToPlaylist() {
    listPlaylists()
    val playlistId = readNextInt("Playlist ID: ")
    if (playlistService.findPlaylistById(playlistId) == null) {
        println("Playlist not found")
        return
    }
    listSongs()
    val songId = readNextInt("Song ID: ")
    if (songService.findSongById(songId) == null) {
        println("Song not found")
        return
    }
    if (playlistSongService.addSongToPlaylist(playlistId, songId)) {
        println("Song added to playlist")
    } else {
        println("That song is already in this playlist")
    }
}

fun removeSongFromPlaylist() {
    listPlaylists()
    val playlistId = readNextInt("Playlist ID: ")
    if (playlistService.findPlaylistById(playlistId) == null) {
        println("Playlist not found")
        return
    }
    val songId = readNextInt("Song ID to remove: ")
    if (playlistSongService.removeSongFromPlaylist(playlistId, songId)) {
        println("Song removed from playlist")
    } else {
        println("That song is not in this playlist")
    }
}

fun viewSongsInPlaylist() {
    listPlaylists()
    val playlistId = readNextInt("Playlist ID: ")
    val playlist = playlistService.findPlaylistById(playlistId)
    if (playlist == null) {
        println("Playlist not found")
        return
    }
    val songIds = playlistSongService.getSongIdsForPlaylist(playlistId)
    if (songIds.isEmpty()) {
        println("No songs in this playlist")
        return
    }
    println("Songs in ${playlist.name}:")
    songIds.forEach { songId ->
        val song = songService.findSongById(songId)
        if (song != null) println(song)
    }
}

// -------------------------- REPORTS & SEARCH --------------------------

fun reportMenu(): Int {
    print(
        """
        >------------------------------
        >|     Reports and Search     |
        >------------------------------
        >|  1) Search Songs           |
        >|  2) Filter Songs by Genre  |
        >|  3) Filter Songs by Year   |
        >|  4) Songs in No Playlist   |
        >|  5) Playlists for a Song   |
        >|  6) Playlist Duration      |
        >|  7) Longest Playlist       |
        >------------------------------
        >|  0) Back                   |
        >------------------------------
        > """.trimMargin(">"),
    )
    return readNextInt("==>> ")
}

fun runReportMenu() {
    var input: Int
    do {
        input = reportMenu()
        when (input) {
            1 -> searchSongs()
            2 -> filterSongsByGenre()
            3 -> filterSongsByYear()
            4 -> printSongs(reportService.songsNotInAnyPlaylist())
            5 -> playlistsForSong()
            6 -> playlistDuration()
            7 -> longestPlaylist()
            0 -> println("Returning to main menu")
            else -> println("Invalid Option")
        }
    } while (input != 0)
}

fun printSongs(songs: List<Song>) {
    if (songs.isEmpty()) {
        println("No songs found")
    } else {
        songs.forEach { println(it) }
    }
}

fun formatDuration(seconds: Int): String = "${seconds / 60}:${"%02d".format(seconds % 60)}"

fun searchSongs() {
    val text = readNextLine("Search title or artist: ")
    printSongs(songService.searchSongs(text))
}

fun filterSongsByGenre() {
    val genre = readNextLine("Genre: ")
    printSongs(songService.getSongsByGenre(genre))
}

fun filterSongsByYear() {
    val year = readNextInt("Year: ")
    printSongs(songService.getSongsByYear(year))
}

fun playlistsForSong() {
    listSongs()
    val songId = readNextInt("Song ID: ")
    if (songService.findSongById(songId) == null) {
        println("Song not found")
        return
    }
    val playlists = reportService.playlistsForSong(songId)
    if (playlists.isEmpty()) {
        println("That song is not in any playlist")
    } else {
        playlists.forEach { println(it) }
    }
}

fun playlistDuration() {
    listPlaylists()
    val playlistId = readNextInt("Playlist ID: ")
    if (playlistService.findPlaylistById(playlistId) == null) {
        println("Playlist not found")
        return
    }
    println("Total length: ${formatDuration(reportService.playlistDurationSeconds(playlistId))}")
}

fun longestPlaylist() {
    val playlist = reportService.longestPlaylist()
    if (playlist == null) {
        println("No playlists stored")
    } else {
        println("Longest playlist: $playlist (${formatDuration(reportService.playlistDurationSeconds(playlist.id))})")
    }
}

// -------------------------- PLAY TRACKING --------------------------

fun playMenu(): Int {
    print(
        """
        >------------------------------
        >|         Play Menu          |
        >------------------------------
        >|  1) Play a Song            |
        >|  2) Song Play Stats        |
        >|  3) Most Played Songs      |
        >------------------------------
        >|  0) Back                   |
        >------------------------------
        > """.trimMargin(">"),
    )
    return readNextInt("==>> ")
}

fun runPlayMenu() {
    var input: Int
    do {
        input = playMenu()
        when (input) {
            1 -> playSong()
            2 -> songPlayStats()
            3 -> mostPlayedSongs()
            0 -> println("Returning to main menu")
            else -> println("Invalid Option")
        }
    } while (input != 0)
}

fun readValidPercent(): Int {
    var percent: Int
    do {
        percent = readNextInt("How much of the song did you listen to (0-100%): ")
        if (!validRange(percent, 0, 100)) println("Invalid percentage, please try again.")
    } while (!validRange(percent, 0, 100))
    return percent
}

fun playSong() {
    listSongs()
    val songId = readNextInt("ID of song to play: ")
    val song = songService.findSongById(songId)
    if (song == null) {
        println("Song not found")
        return
    }
    val percent = readValidPercent()
    if (playService.recordPlay(songId, percent)) {
        val result = if (percent == 100) "finished" else "not finished"
        println("Play recorded for ${song.title} ($percent%, $result)")
    } else {
        println("Could not record play")
    }
}

fun songPlayStats() {
    listSongs()
    val songId = readNextInt("Song ID: ")
    val song = songService.findSongById(songId)
    if (song == null) {
        println("Song not found")
        return
    }
    val count = playService.playCount(songId)
    if (count == 0) {
        println("${song.title} has not been played yet")
        return
    }
    println("Stats for ${song.title}:")
    println("  Plays: $count")
    println("  Finished: ${playService.finishedCount(songId)}")
    println("  Average listened: ${"%.1f".format(playService.averagePercent(songId))}%")
}

fun mostPlayedSongs() {
    val songIds = playService.mostPlayedSongIds()
    if (songIds.isEmpty()) {
        println("No plays recorded yet")
        return
    }
    songIds.forEach { songId ->
        val song = songService.findSongById(songId)
        if (song != null) {
            val count = playService.playCount(songId)
            println("${song.title} - $count ${if (count == 1) "play" else "plays"}")
        }
    }
}

// -------------------------- SAMPLE DATA --------------------------

fun loadSampleData() {
    songService.addSong(Song(0, "Blinding Lights", "The Weeknd", "After Hours", 2020, 200, "Pop"))
    songService.addSong(Song(0, "Bohemian Rhapsody", "Queen", "A Night at the Opera", 1975, 354, "Rock"))
    songService.addSong(Song(0, "Smells Like Teen Spirit", "Nirvana", "Nevermind", 1991, 301, "Rock"))
    songService.addSong(Song(0, "Billie Jean", "Michael Jackson", "Thriller", 1982, 294, "Pop"))
    songService.addSong(Song(0, "Lose Yourself", "Eminem", "8 Mile", 2002, 326, "Hip-Hop"))
    songService.addSong(Song(0, "Hotel California", "Eagles", "Hotel California", 1976, 391, "Rock"))

    playlistService.addPlaylist(Playlist(0, "Gym Mix", "High energy tracks"))
    playlistService.addPlaylist(Playlist(0, "Road Trip", "Songs for long drives"))

    playlistSongService.addSongToPlaylist(1, 1)
    playlistSongService.addSongToPlaylist(1, 5)
    playlistSongService.addSongToPlaylist(1, 3)
    playlistSongService.addSongToPlaylist(2, 2)
    playlistSongService.addSongToPlaylist(2, 6)
    playlistSongService.addSongToPlaylist(2, 1)

    playService.recordPlay(1, 100)
    playService.recordPlay(1, 60)
    playService.recordPlay(2, 100)
    playService.recordPlay(5, 35)
    playService.recordPlay(3, 100)
}
