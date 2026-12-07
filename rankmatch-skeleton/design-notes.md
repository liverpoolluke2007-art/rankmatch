# RankMatch design notes

Starting notes for the Design and Development document. Add to this as you build:
for every decision, write what you chose, why, and what you rejected.

## Class structure

All classes are in package `rankmatch`. Logic classes return data; only `ConsoleUI` prints and only `InputHelper` reads input.

| Class | Purpose | Level | Fields | Methods |
| --- | --- | --- | --- | --- |
| `Main` | Starts the program, nothing else | All | none | `main(String[])` |
| `Rank` (enum) | The 13 ranks | 1 | `symbol`, `fullName` | `getSymbol()`, `getFullName()`, `static fromInput(String)` |
| `Suit` (enum) | The 4 suits, display only | 1 | `symbol` | `getSymbol()` |
| `Card` | One immutable card | 1 | `rank`, `suit` | `getRank()`, `getSuit()`, `matchesRank(Rank)`, `toString()`, `equals()`, `hashCode()` |
| `Deck` | 52 cards, shuffle, deal from top | 1, 4 | `List<Card> cards`, `Random random` | `Deck()`, `Deck(Random)`, `shuffle()`, `dealTopCard()`, `size()`, `isEmpty()` |
| `Player` | One player's name and choices | 1, 3, 4, 7 | `name`, `targetRank`, `matchesRequired`, `guess` | getters/setters, `isComputer()` |
| `ComputerPlayer` | Chooses values for "Computer" | 7 | `Random random` | `chooseMatches()`, `chooseRank()`, `chooseGuess(int matches)` |
| `Round` | One player's game: deal loop and score | 2, 3 | `player`, `deck`, `cardsDealt`, `matchesFound`, `List<Card> dealtCards` | `play()` returns `GameRecord`, `static calculateScore(guess, dealt, matches)` |
| `GameRecord` | Everything from one turn, for winner, scores and replay | 4, 5, 8 | `playerName`, `targetRank`, `matchesRequired`, `guess`, `List<Card> cardsDealt`, `score` | getters, `getNumberOfCardsDealt()` |
| `ScoreEntry` | One high score line | 5, 6 | `name`, `matches`, `score` | getters, `toFileLine()`, `static fromFileLine(String)`, `static BY_SCORE_DESC` comparator |
| `HighScoreTable` | Persistent scores, separate per match count | 5, 6 | `Path file`, `Map<Integer, List<ScoreEntry>> tables` | `load()`, `save()`, `addEntry()`, `addAll()`, `getTop(matches, 5)` |
| `InputHelper` | Validated keyboard input | 1+ | `Scanner scanner` | `readName()`, `readRank()`, `readIntInRange()`, `readYesNo()` |
| `ConsoleUI` | All screen output | 1+ | none | `showWelcome()`, `showCardDealt()`, `showFinalScore()`, `showWinner()`, `showHighScores()`, `showReplay()` |
| `Game` | Runs one full multi-player game | 3-8 | `input`, `ui`, `highScores`, `List<GameRecord> records` | `play()`, `findWinners()` |

### How they connect

- `Main` creates `InputHelper`, `ConsoleUI`, `HighScoreTable`, then `Game`, and calls `play()`.
- `Game` gets each `Player` (filled by `InputHelper`, or by `ComputerPlayer` if the name is "Computer").
- For each player, `Game` makes a new `Deck` and a `Round`; `Round.play()` returns a `GameRecord`.
- After all players: `Game.findWinners()`, then `HighScoreTable.addAll()` and `save()`, then optional high scores and replay via `ConsoleUI`.

### Decisions to justify in the design document

| Decision | Options | Note |
| --- | --- | --- |
| Deck storage | `ArrayList`, array, `ArrayDeque`/`Stack` | Deal-from-top suits a deque; list suits `Collections.shuffle` |
| Shuffle | `Collections.shuffle` vs own Fisher-Yates | Own version shows the algorithm; built-in is tested and simpler |
| Ranks and suits | enums vs ints/Strings | Enums prevent invalid values |
| Card | class vs record | Both immutable; record is shorter |
| High score storage | `Map<Integer, List>` vs one filtered list vs `TreeMap`/`PriorityQueue` | Map gives one list per table (Level 6) |
| File format | CSV line vs fixed-width vs serialisation | CSV is readable and easy to repair |
| Computer player | subclass of `Player` vs strategy helper | Either; explain the trade-off |
| Testability | inject `Random` and file `Path` | Lets tests use a seed and a temp file |

## Open questions in the spec

| # | Question | Spec wording | Suggested default |
| --- | --- | --- | --- |
| 1 | Is a higher score better? | Score = difference ÷ matches, yet "the player with the highest score is declared the winner" and tables sort "in descending order of score". A worse guess therefore scores higher | Follow the spec literally. Keep the rule in one `Comparator` so it is a one-line change. Raise it with the lecturer and discuss it in the design document |
| 2 | Signed or absolute difference? | Only an example where guess > dealt (16 − 7 = 9) | Absolute, \|guess − dealt\|, since "difference between" usually means the gap. Test both directions |
| 3 | What does L3's "dividing the count" mean? | L3 says "dividing the count by the number of rank matches"; the introduction says the difference is divided | Divide the difference, as in the worked example |
| 4 | How should Computer pick its guess? | "random or calculated values as appropriate" | Expected position k × 53 ÷ 5 (≈10.6, 21.2, 31.8), or 52 if highest score is truly best. Justify the choice |
| 5 | What guesses are valid? | Not stated | From the number of matches up to 52 |
| 6 | What rank inputs are accepted? | Example uses "K" | A, 2-10, J, Q, K and full names, case-insensitive |
| 7 | Is "Computer" case-sensitive, and can it be any player? | Not stated | Case-insensitive, any player slot |
| 8 | How are ties for the winner handled? | Not stated | Joint winners |
| 9 | Which scores go in the high score table? | "their names and scores are entered" | Every player of every game; store all, display top 5 |
| 10 | When are high scores shown? | "viewed on request at the end of each game" | y/n prompt after all players finish |
| 11 | What does the replay cover? | "all values entered, all cards dealt, and the final scores" | Last game, all players, from memory |
| 12 | Are test classes JUnit? | "details of any test classes developed" | JUnit 5 |
| 13 | What is a standard deck? | "a standard shuffled deck" | 52 cards, no jokers |
| 14 | Is there a fixed number of players for "1 or more players"? | Intro says "1 or more", L4 says 1-4 | Limit to 1-4 |

Check the Blackboard demo video too, as it may answer questions 1, 2 and 4.
