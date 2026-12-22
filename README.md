# COMPX202 Assignment Two – Whack-a-Mole

Student ID: **20243007061**  
Repository: **20243007061-AssignmentTwo**

An Android implementation of the classic Whack-a-Mole game, built in Java for
the COMPX202/Y05853 Assignment Two specification. The project follows the
supplied UML class diagram, XML layout diagrams, screenshots and navigation
state diagram.

## Screens

| Home | Game |
| --- | --- |
| ![Main screen](docs/screenshots/main.png) | ![Game screen](docs/screenshots/game.png) |
| **Player details** | **Leaderboard** |
| ![Player screen](docs/screenshots/player.png) | ![Leaderboard screen](docs/screenshots/leaderboard.png) |

The screenshots are captured from the application running on the supplied
Pixel 6 emulator. The leaderboard screenshot uses test data.

## Features

- 3 × 3 game board with one randomly placed mole.
- 30-second round with a one-second mole interval.
- Live score and countdown timer.
- Tapping the visible mole awards one point.
- Final score is passed to the player-details screen.
- Player name and one of six avatar colours are required before submitting.
- Top five scores are sorted from highest to lowest.
- Home, game, player and leaderboard screens are connected as shown in the
  supplied state diagram.

## Classes

| Class | Responsibility |
| --- | --- |
| `MainActivity` | Opens the game or the leaderboard. |
| `GameActivity` | Hosts a round and owns a `GameLogic` instance. |
| `PlayerActivity` | Collects the player name/avatar and submits the result. |
| `LeaderboardActivity` | Populates the five leaderboard rows. |
| `Mole` | Models one hole and updates its `ImageView` when shown or hidden. |
| `Player` | Immutable player name, avatar and score record. |
| `GameLogic` | Handler-based mole loop, `CountDownTimer`, score handling and transition to the player screen. |
| `Leaderboard` | Singleton that keeps and sorts the top five scores. |

### Singleton design pattern

`Leaderboard` is the design-pattern element of the assignment:

- it has a private constructor;
- it stores its own single instance in `leaderboardInstance`;
- every screen obtains the shared list through `Leaderboard.getInstance()`;
- `updateLeaderboard(Player)` inserts a result, sorts descending and discards
  everything below `MAX_LEADERBOARD_SIZE` (5).

The class shape and public methods follow Appendix D of the specification.

## Implementation notes

- `GameLogic` uses a `Handler` and a one-second `Runnable` loop rather than
  blocking the UI thread.
- `CountDownTimer` runs for `GAME_DURATION = 30_000` ms and passes the final
  score to `PlayerActivity` through an explicit `Intent` extra.
- Each `Mole` keeps its `ImageView` in sync using `img_with_mole` and
  `img_without_mole`.
- `GameActivity`, `PlayerActivity` and `LeaderboardActivity` are marked
  `android:noHistory="true"` so the Back button follows the supplied state
  diagram and returns to the home screen.
- The application is edge-to-edge on recent Android versions. `UiUtils` applies
  system-bar insets and paints the status bar in the specified purple
  (`#6750A4`).
- Minimum SDK: API 24 (Android 7.0). Compile/target SDK: API 37.
- No external libraries beyond AndroidX AppCompat, Material Components and
  ConstraintLayout are used.

## Build and run

Open the project in Android Studio and run the `app` configuration on a device
or emulator with API 24 or later.

From a terminal:

```powershell
# Windows
.\gradlew.bat assembleDebug

# macOS / Linux
./gradlew assembleDebug
```

The debug APK is generated at:

```text
app/build/outputs/apk/debug/app-debug.apk
```

## Repository layout

```text
app/src/main/
├── java/nz/ac/waikato/whackamole/
│   ├── MainActivity.java
│   ├── GameActivity.java
│   ├── PlayerActivity.java
│   ├── LeaderboardActivity.java
│   ├── GameLogic.java
│   ├── Mole.java
│   ├── Player.java
│   ├── Leaderboard.java
│   └── UiUtils.java
├── res/drawable-nodpi/       # supplied mole, hole and title artwork
├── res/layout/               # the four activity layouts
├── res/values/               # colours, strings and the base theme
├── res/values-v27/           # dark navigation icons on API 27+
└── AndroidManifest.xml
```
