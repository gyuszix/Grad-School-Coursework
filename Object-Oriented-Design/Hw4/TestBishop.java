package chess;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BishopTest {
  private Bishop bishop;

  @BeforeEach
  void setUp() {
    bishop = new Bishop(4, 4, Color.WHITE); // Initialize a bishop at position (4, 4)
  }

  @Test
  void testCanMoveValidDiagonalMoves() {
    // Valid diagonal moves
    assertTrue(bishop.canMove(2, 2)); // Move two rows up, two columns left
    assertTrue(bishop.canMove(2, 6)); // Move two rows up, two columns right
    assertTrue(bishop.canMove(6, 2)); // Move two rows down, two columns left
    assertTrue(bishop.canMove(6, 6)); // Move two rows down, two columns right
    assertTrue(bishop.canMove(5, 5)); // Move one row down, one column right
    assertTrue(bishop.canMove(3, 3)); // Move one row up, one column left
  }

  @Test
  void testCanMoveInvalidDiagonalMoves() {
    // Invalid moves (not diagonal)
    assertFalse(bishop.canMove(4, 5)); // Same row, one column right
    assertFalse(bishop.canMove(4, 3)); // Same row, one column left
    assertFalse(bishop.canMove(5, 4)); // One row down, same column
    assertFalse(bishop.canMove(3, 4)); // One row up, same column
  }

  @Test
  void testCanMoveOutOfBoard() {
    // Move out of the board
    assertFalse(bishop.canMove(-1, 4)); // Invalid row
    assertFalse(bishop.canMove(4, 8)); // Invalid column
    assertFalse(bishop.canMove(8, 4)); // Invalid row
    assertFalse(bishop.canMove(4, -1)); // Invalid column
  }

  @Test
  void testTargetIsLegalSamePosition() {
    assertFalse(bishop.canMove(4, 4)); // Same position
  }
}
