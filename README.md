# Assignment 2 - Playlist

## 1. Project Description

This project is a simple music playlist application written in Java.
It contains three main classes: Artist, Song and Playlist.
Users can add, remove, play and reorder songs.
The project demonstrates encapsulation, aggregation and association.

### UML Class Diagram

![Class Diagram](docs/classes.png)

## 2. How to Compile and Run

Requirements: Java 17 or newer.

Compile the project:

```bash
javac -d out src/*.java
```

Run the main program:

```bash
java -cp out Main
```

Run the tests:

```bash
java -cp out LabTests
```

### Main Output

![Main Output](docs/screenshots/main.png)

### Test Results

![Test Results](docs/screenshots/tests.png)

## 3. Explanation

### Why can getArtist() return the original object?

The Artist class is immutable. All its fields are private and final,
and it has no setters. Therefore, its data cannot be changed
through the returned reference.

### Why must getSongs() return a new array?

Returning the original array would allow external code to modify
the playlist directly. A copy protects the internal array
and maintains encapsulation.

### Why is Playlist and Song an aggregation?

A song can exist independently of a playlist.
The same song object can also belong to multiple playlists.
Removing a song from one playlist does not destroy the song.

### Bug and Solution

[Describe one bug you encountered and how you fixed it.]

## 4. AI Use

I used ChatGPT to generate and explain code for Artist, Song,
Playlist, Main and LabTests. It also helped me prepare the UML
diagram, README and Git commands.
### Bug and Solution

A song title containing a newline character could break
the playlist report into multiple lines.

I fixed this problem by replacing newline characters with
spaces in the toString() method. This keeps each song
on a single line.