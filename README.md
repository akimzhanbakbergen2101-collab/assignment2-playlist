# Assignment 2. Playlist

## 1. What the program does
The program is the core of a small music app. An `Artist` never changes after it is created.
A `Song` belongs to one artist and counts its plays and likes. A `Playlist` keeps songs in a fixed order in an array,
and the same song can be in several playlists at once. All fields are private, and bad input is stored as unknown values
instead of crashing the program.

![Class diagram](docs/classes.png)

## 2. How to compile and run
Java 17 or newer.

```
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

Output of Main:

![Main output 1](docs/screenshots/main1.png)

![Main output 2](docs/screenshots/main2.png)

All tests pass:

![Tests](docs/screenshots/tests.png)

## 3. Questions
**Why may `getArtist()` return the object itself, while `getSongs()` must return a new array?**

An artist never changes: all its fields are final and there are no setters, so nobody can break it from outside.
An array can be changed. If `getSongs()` returned the real array, anyone could write `x[0] = null` and break the playlist
without using `add` or `remove`. With a copy, only the copy changes.

**Why is the link between Playlist and Song an aggregation?**

The playlist does not own its songs, it only keeps references to them. A song is created separately
and can be in several playlists at once. If a playlist is deleted, the song still exists.

**One bug I met and how I fixed it:**

The file was named `song.java`, but the class inside is `Song`. In Java the file name must match
the name of the public class, including the capital letter. The file was renamed to `Song.java`.

## 4. AI use
Tool: Claude Code (Anthropic).

- It wrote `Playlist.java`, `Main.java` and `LabTests.java`, drew `docs/classes.png`, and drafted this README, including the answers in part 3.
- It helped with git: renaming `song.java` to `Song.java`, fixing commit messages and making commits.
- `Artist.java` and `Song.java`: TODO: write if AI was used here, and for what
