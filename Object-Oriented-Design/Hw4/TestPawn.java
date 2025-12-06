package chess;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PawnTest {
  private Pawn whitePawn;
  private Pawn blackPawn;

  @BeforeEach
  void setUp() {
    whitePawn = new Pawn(1, 1, Color.WHITE);
    blackPawn = new Pawn(6, 1, Color.BLACK);
  }

  @Test
  void testConstructorValidInput() {
    assertDoesNotThrow(() -> new Pawn(1, 1, Color.WHITE));
    assertDoesNotThrow(() -> new Pawn(6, 1, Color.BLACK));
  }

  @Test
  void testConstructorInvalidRoyalRow() {
    assertThrows(IllegalArgumentException.class, () -> new Pawn(0, 1, Color.WHITE));
    assertThrows(IllegalArgumentException.class, () -> new Pawn(7, 1, Color.BLACK));
  }

  @Test
  void testCanMoveWhitePawn() {
    // First move: can move two squares forward
    assertTrue(whitePawn.canMove(3, 1));
    // First move: can move one square forward
    assertTrue(whitePawn.canMove(2, 1));
    // Standard move: can move one square forward
    assertTrue(whitePawn.canMove(2, 1));
    // Invalid move: cannot move sideways
    assertFalse(whitePawn.canMove(1, 2));
    // Invalid move: cannot move backwards
    assertFalse(whitePawn.canMove(0, 1));
  }

  @Test
  void testCanMoveBlackPawn() {
    // First move: can move two squares forward
    assertTrue(blackPawn.canMove(4, 1));
    // First move: can move one square forward
    assertTrue(blackPawn.canMove(5, 1));
    // Standard move: can move one square forward
    assertTrue(blackPawn.canMove(5, 1));
    // Invalid move: cannot move sideways
    assertFalse(blackPawn.canMove(6, 2));
    // Invalid move: cannot move backwards
    assertFalse(blackPawn.canMove(7, 1));
  }

  @Test
  void testCanKill() {
    Pawn enemyPawn = new Pawn(2, 2, Color.BLACK);
    assertTrue(whitePawn.canKill(enemyPawn)); // White pawn should be able to kill
    enemyPawn = new Pawn(5, 2, Color.BLACK);
    assertFalse(blackPawn.canKill(enemyPawn)); // Black pawn cannot kill same color
  }

  @Test
  void testCanKillInvalid() {
    assertFalse(whitePawn.canKill(null)); // Should return false for null
    Pawn enemyPawn = new Pawn(2, 3, Color.BLACK);
    assertFalse(whitePawn.canKill(enemyPawn)); // Invalid kill move
    enemyPawn = new Pawn(4, 2, Color.BLACK);
    assertFalse(blackPawn.canKill(enemyPawn)); // Invalid kill move
  }
}
