import chess.Color;
import chess.Rook;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RookTest {
  private Rook rook;

  @BeforeEach
  void setUp() {
    rook = new Rook(4, 4, Color.WHITE); // Initialize a rook at position (4, 4)
  }

  @Test
  void testCanMoveValidRookMoves() {
    // Valid rook moves
    assertTrue(rook.canMove(4, 7)); // Move right
    assertTrue(rook.canMove(7, 4)); // Move down
    assertTrue(rook.canMove(4, 0)); // Move left
    assertTrue(rook.canMove(0, 4)); // Move up
  }

  @Test
  void testCanMoveInvalidRookMoves() {
    // Invalid rook moves
    assertFalse(rook.canMove(5, 6)); // Invalid diagonal move
    assertFalse(rook.canMove(4, 4)); // Same position
  }

  @Test
  void testCanMoveOutOfBoard() {
    // Move out of the board
    assertFalse(rook.canMove(-1, 4)); // Invalid row
    assertFalse(rook.canMove(4, 8)); // Invalid column
    assertFalse(rook.canMove(8, 4)); // Invalid row
    assertFalse(rook.canMove(4, -1)); // Invalid column
  }
}
