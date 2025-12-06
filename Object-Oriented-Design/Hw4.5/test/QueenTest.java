import chess.Color;
import chess.Queen;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QueenTest {
  private Queen queen;

  @BeforeEach
  void setUp() {
    queen = new Queen(4, 4, Color.WHITE); // Initialize a queen at position (4, 4)
  }

  @Test
  void testCanMoveValidQueenMoves() {
    // Valid queen moves (same row, same column, diagonal)
    assertTrue(queen.canMove(4, 7)); // Move right
    assertTrue(queen.canMove(4, 0)); // Move left
    assertTrue(queen.canMove(0, 4)); // Move up
    assertTrue(queen.canMove(7, 4)); // Move down
    assertTrue(queen.canMove(6, 6)); // Move diagonally down-right
    assertTrue(queen.canMove(2, 2)); // Move diagonally up-left
    assertTrue(queen.canMove(0, 0)); // Move diagonally up-left
    assertTrue(queen.canMove(7, 1)); // Move diagonally down-right
  }

  @Test
  void testCanMoveInvalidQueenMoves() {
    // Invalid queen moves
    assertFalse(queen.canMove(5, 6)); // Invalid move (not in line)
    assertFalse(queen.canMove(4, 4)); // Same position
  }

  @Test
  void testCanMoveOutOfBoard() {
    // Move out of the board
    assertFalse(queen.canMove(-1, 4)); // Invalid row
    assertFalse(queen.canMove(4, 8)); // Invalid column
    assertFalse(queen.canMove(8, 4)); // Invalid row
    assertFalse(queen.canMove(4, -1)); // Invalid column
  }
}
