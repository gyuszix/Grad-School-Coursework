package chess;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class KnightTest {
  private Knight knight;

  @BeforeEach
  void setUp() {
    knight = new Knight(4, 4, Color.WHITE); // Initialize a knight at position (4, 4)
  }

  @Test
  void testCanMoveValidKnightMoves() {
    // Valid knight moves
    assertTrue(knight.canMove(2, 3)); // Move two rows up, one column left
    assertTrue(knight.canMove(2, 5)); // Move two rows up, one column right
    assertTrue(knight.canMove(3, 2)); // Move one row up, two columns left
    assertTrue(knight.canMove(3, 6)); // Move one row up, two columns right
    assertTrue(knight.canMove(5, 2)); // Move one row down, two columns left
    assertTrue(knight.canMove(5, 6)); // Move one row down, two columns right
    assertTrue(knight.canMove(6, 3)); // Move two rows down, one column left
    assertTrue(knight.canMove(6, 5)); // Move two rows down, one column right
  }

  @Test
  void testCanMoveInvalidKnightMoves() {
    // Invalid knight moves
    assertFalse(knight.canMove(4, 4)); // Same position
    assertFalse(knight.canMove(5, 5)); // Move one row down, one column right
    assertFalse(knight.canMove(2, 4)); // Move two rows up, same column
    assertFalse(knight.canMove(4, 6)); // Move same row, two columns right
    assertFalse(knight.canMove(1, 1)); // Invalid position
  }

  @Test
  void testCanMoveOutOfBoard() {
    // Move out of the board
    assertFalse(knight.canMove(-1, 4)); // Invalid row
    assertFalse(knight.canMove(4, 8)); // Invalid column
    assertFalse(knight.canMove(8, 4)); // Invalid row
    assertFalse(knight.canMove(4, -1)); // Invalid column
  }
}
