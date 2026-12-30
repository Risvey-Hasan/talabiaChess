# Talabia Chess

A two-player chess variant for one computer, written in Java 17 and JavaFX. It was a university
team project, built in January and February 2024.

## The rules

The board is 7 squares wide and 6 squares high. Capture the other player's **Sun** to win.

| Piece | How it moves |
| --- | --- |
| Point | One or two squares forward. It turns around when it reaches the end of the board |
| Plus | Any distance horizontally or vertically |
| Time | Any distance diagonally |
| Hourglass | An L shape, like a knight, and can jump over pieces |
| Sun | One square in any direction |

**The twist:** after every four moves (two per player), each player's Plus and Time pieces swap
positions, so a safe position can suddenly become a dangerous one.

## Features

- Highlights legal moves and pieces that can be captured
- Rotates the board for the player whose turn it is
- Saves the game when the window closes, and can resume it later
- Home and help screens, and a message when someone wins

## Design

The project follows **Model-View-Controller**, with small generic base classes in `Components/base`.

| Part | Role |
| --- | --- |
| `BoardModel` | Holds the squares, turns, captures, the piece swap and the win condition |
| `BoardView` | Draws and rotates the board |
| `BoardController` | Connects clicks to the model and updates the view |
| `Piece` | Abstract base class. Each piece type defines its own `getTrajectory` |
| `PieceFactory` | Creates the starting pieces for each side |
| `FileIO` | Saves and loads the game with Java serialization |

**Adding a piece** means extending `Piece`, defining how it moves, adding it to `PieceFactory` and
supplying its images. The board finds its legal moves without needing to know the piece type.

## Running it

You need **Windows**, JDK 17 and the JavaFX SDK. Open the project in IntelliJ IDEA, add JavaFX as a
library, and run `Components.Game.Game` with these VM options:

```
--module-path "C:\path\to\javafx-sdk\lib" --add-modules javafx.controls
```

Run it from the project's root folder, because images and saved games are loaded from there.

## Known limits

- File paths use Windows separators, so it needs small changes to run on macOS or Linux.
- There is no check warning. The game ends when a Sun is captured.
- There are no automated tests.

## Credits

A university team project by the students named in the source files.
