package chess;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TestKing {
  private King king;

  @BeforeEach
  void setUp() {
    king = new King(4, 4, Color.WHITE); // Initialize a king at position (4, 4)
  }

  @Test
  void testCanMoveValidKingMoves() {
    // Valid king moves (one square in any direction)
    assertTrue(king.canMove(4, 5)); // Move one square right
    assertTrue(king.canMove(4, 3)); // Move one square left
    assertTrue(king.canMove(5, 4)); // Move one square down
    assertTrue(king.canMove(3, 4)); // Move one square up
    assertTrue(king.canMove(5, 5)); // Move one square down-right
    assertTrue(king.canMove(3, 3)); // Move one square up-left
    assertTrue(king.canMove(5, 3)); // Move one square down-left
    assertTrue(king.canMove(3, 5)); // Move one square up-right
  }

  @Test
  void testCanMoveInvalidKingMoves() {
    // Invalid king moves (more than one square in any direction)
    assertFalse(king.canMove(4, 6)); // Move two squares right
    assertFalse(king.canMove(2, 4)); // Move two squares up
    assertFalse(king.canMove(6, 4)); // Move two squares down
    assertFalse(king.canMove(4, 2)); // Move two squares left
    assertFalse(king.canMove(5, 6)); // Move two squares down-right
    assertFalse(king.canMove(2, 2)); // Move two squares up-left
  }

  @Test
  void testCanMoveOutOfBoard() {
    // Move out of the board
    assertFalse(king.canMove(-1, 4)); // Invalid row
    assertFalse(king.canMove(4, 8)); // Invalid column
    assertFalse(king.canMove(8, 4)); // Invalid row
    assertFalse(king.canMove(4, -1)); // Invalid column
  }

  @Test
  void testCanMoveToSamePosition() {
    // Move to the same position
    assertFalse(king.canMove(4, 4)); // Same position
  }
}
