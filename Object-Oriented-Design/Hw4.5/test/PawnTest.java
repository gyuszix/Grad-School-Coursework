import chess.Color;
import chess.Pawn;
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

  // 1. Constructor Tests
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

  // 2. Movement Tests
  @Test
  void testCanMoveWhitePawn() {
    assertTrue(whitePawn.canMove(3, 1)); // Two squares forward
    assertTrue(whitePawn.canMove(2, 1)); // One square forward
    assertTrue(whitePawn.canMove(3, 1)); // Move one square forward
    assertFalse(whitePawn.canMove(1, 2)); // Cannot move sideways
    assertFalse(whitePawn.canMove(0, 1)); // Cannot move backwards
    assertFalse(whitePawn.canMove(8, 1)); // Invalid out of bounds
    assertFalse(whitePawn.canMove(3, 2)); // Invalid non-adjacent column
  }

  @Test
  void testCanMoveBlackPawn() {
    assertTrue(blackPawn.canMove(4, 1)); // Two squares forward
    assertTrue(blackPawn.canMove(5, 1)); // One square forward
    assertTrue(blackPawn.canMove(4, 1)); // Move one square forward
    assertFalse(blackPawn.canMove(6, 2)); // Cannot move sideways
    assertFalse(blackPawn.canMove(7, 1)); // Cannot move backwards
    assertFalse(blackPawn.canMove(-1, 1)); // Invalid out of bounds
    assertFalse(blackPawn.canMove(5, 2)); // Invalid non-adjacent column
  }

  // 3. Capture Tests
  @Test
  void testCanKillWhitePawn() {
    Pawn enemyPawn = new Pawn(2, 2, Color.BLACK);
    assertTrue(whitePawn.canKill(enemyPawn)); // Valid capture
    assertFalse(whitePawn.canKill(new Pawn(2, 1, Color.WHITE))); // Invalid
    // same color capture
    assertFalse(whitePawn.canKill(new Pawn(2, 3, Color.BLACK))); // Invalid
    // non-diagonal capture
  }

  @Test
  void testCanKillBlackPawn() {
    Pawn enemyPawn = new Pawn(5, 2, Color.WHITE);
    assertTrue(blackPawn.canKill(enemyPawn)); // Valid capture
    assertFalse(blackPawn.canKill(new Pawn(5, 1, Color.BLACK))); // Invalid
    // same color capture
    assertFalse(blackPawn.canKill(new Pawn(4, 2, Color.WHITE))); // Invalid
    // non-diagonal capture
  }

  // 4. Promotion Tests
  @Test
  void testPawnPromotion() {
    whitePawn = new Pawn(6, 1, Color.WHITE); // Positioning at row 6
    assertTrue(whitePawn.canMove(7, 1)); // Valid promotion move
    assertFalse(whitePawn.canMove(5, 1)); // Invalid backward move after promotion
  }

  // 5. Edge Cases
  @Test
  void testEdgeCases() {
    assertFalse(whitePawn.canMove(0, 1)); // Invalid move (out of bounds)
    assertFalse(blackPawn.canMove(7, 1)); // Invalid move (out of bounds)
    assertFalse(whitePawn.canMove(1, -1)); // Invalid column (out of bounds)
    assertFalse(blackPawn.canMove(6, 8)); // Invalid column (out of bounds)
  }

  // 6. Capture Same Color Tests
  @Test
  void testCaptureSameColor() {
    Pawn sameColorPawn = new Pawn(5, 2, Color.WHITE);
    assertFalse(whitePawn.canKill(sameColorPawn)); // Should return false for same color capture
  }
}
