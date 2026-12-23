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

TODO: write in your own words

**Why is the link between Playlist and Song an aggregation?**

TODO: write in your own words

**One bug I met and how I fixed it:**

TODO: write in your own words

## 4. AI use
Tool: Claude Code (Anthropic).

- It wrote `Playlist.java`, `Main.java` and `LabTests.java`, drew `docs/classes.png`, and drafted parts 1, 2 and 4 of this README.
- It helped with git: renaming `song.java` to `Song.java`, fixing commit messages and making commits.
- `Artist.java` and `Song.java`: TODO: write if AI was used here, and for what
