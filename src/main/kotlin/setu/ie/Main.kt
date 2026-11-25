package setu.ie

import setu.ie.model.Song
import setu.ie.service.SongService
import setu.ie.utils.readNextInt
import setu.ie.utils.readNextLine
import setu.ie.utils.validRange

val songService = SongService()

fun main() {
    runMenu()
}

fun mainMenu(): Int {
    print(
        """
        >------------------------------
        >|        Music Library       |
        >------------------------------
        >|  1) Add a Song             |
        >|  2) List Songs             |
        >|  3) Update a Song          |
        >|  4) Delete a Song          |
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
            1 -> addSong()
            2 -> listSongs()
            3 -> updateSong()
            4 -> deleteSong()
            0 -> println("Exiting App")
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
        println("Deleted")
    } else {
        println("Not found")
    }
}