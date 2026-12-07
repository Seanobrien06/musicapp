# MusicApp
A Kotlin console application for managing a music library. Create songs and playlists, add songs to playlists, and search and report on your collection.
# MusicApp

A Kotlin console application for managing a music library. You can create songs and playlists, add songs to playlists, search and filter your collection, view reports, and track how much of each song you listen to.

## Features

- **Songs:** add, list, update and delete songs (title, artist, album, year, length, genre).
- **Playlists:** add, list, update and delete playlists (name, description).
- **Songs in playlists:** a song can be in many playlists and a playlist can hold many songs. This many-to-many link is stored in a separate `PlaylistSong` class, and the links are cleaned up when a song or playlist is deleted.
- **Search and filter:** search songs by title or artist, or filter by genre or year.
- **Reports:** songs not in any playlist, which playlists a song is in, total duration of a playlist, and the longest playlist.
- **Play tracking:** record a play with the percentage listened (100% counts as finished). View play count, finished count and average percent listened per song, and see the most played songs.

## How to run

Requires JDK 21.

1. Clone the repo: `git clone https://github.com/Seanobrien06/musicapp.git`
2. Move into the folder: `cd musicapp`
3. Run the app: `./gradlew run`
4. Use the main menu by typing the number of an option: 1 Song menu, 2 Playlist menu, 3 Reports and search, 4 Play menu, 0 Exit.

Data is held in memory, so it is cleared when the app closes.

## Tests

Run the unit tests with `./gradlew test`. There are around 40 JUnit 5 tests across the services:

- `SongServiceTest`, `PlaylistServiceTest`: add, find, update and delete, plus search and filters.
- `PlaylistSongServiceTest`: linking, duplicate prevention and removing links.
- `ReportServiceTest`: the report calculations.
- `PlayServiceTest`: recording plays, validation of percentages, counts and averages.

## Gradle and CI

Gradle (Kotlin DSL) builds the project and includes:

- **ktlint** for code style: `./gradlew ktlintCheck`
- **JaCoCo** for test coverage: `./gradlew jacocoTestReport`
- **Dokka** for generated documentation: `./gradlew dokkaGeneratePublicationHtml`

A GitHub Actions workflow (`.github/workflows/build.yml`) runs on every push to `main` and every pull request. It runs ktlint, builds and tests the project, generates the coverage report and docs, and uploads them as artifacts.

## Project structure

- `model`: data classes `Song`, `Playlist`, `PlaylistSong` and `PlayRecord`.
- `service`: the logic for each entity (`SongService`, `PlaylistService`, `PlaylistSongService`, `PlayService`) and `ReportService` for the reports.
- `utils`: console input helpers and input validation.
- `Main.kt`: the console menus.

## Development process

Each feature was planned as a GitHub issue, built on its own branch, and merged through a pull request that closes the issue and has to pass the CI build. Progress is tagged as releases from v0.1.0 (project structure) to v1.0.0 (play tracking).

