/**
 * HighScoreTableTest - JUnit 5 tests for HighScoreTable. Use a temporary file
 * (JUnit's @TempDir) so tests never touch the real highscores.txt.
 *
 * Test ideas:
 *   - Missing file -> empty tables, no exception.
 *   - Save then load in a new object -> same entries (persistence, Level 5).
 *   - Corrupt line in the file is skipped, the others still load.
 *   - Entries go into the correct table for 2, 3, 4 matches (Level 6).
 *   - getTop returns at most 5, highest score first.
 */
class HighScoreTableTest {
}
