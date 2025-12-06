import chess.Color;
import chess.King;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class KingTest {
  private King king;

  @BeforeEach
  void setUp() {
    king = new King(4, 4, Color.WHITE);
  }

  @Test
  void testCanMoveValidKingMoves() {
    assertTrue(king.canMove(4, 5));
    assertTrue(king.canMove(4, 3));
    assertTrue(king.canMove(5, 4));
    assertTrue(king.canMove(3, 4));
    assertTrue(king.canMove(5, 5));
    assertTrue(king.canMove(3, 3));
    assertTrue(king.canMove(5, 3));
    assertTrue(king.canMove(3, 5));
  }

  @Test
  void testCanMoveInvalidKingMoves() {
    assertFalse(king.canMove(4, 6));
    assertFalse(king.canMove(2, 4));
    assertFalse(king.canMove(6, 4));
    assertFalse(king.canMove(4, 2));
    assertFalse(king.canMove(5, 6));
    assertFalse(king.canMove(2, 2));
  }

  @Test
  void testCanMoveOutOfBoard() {
    assertFalse(king.canMove(-1, 4));
    assertFalse(king.canMove(4, 8));
    assertFalse(king.canMove(8, 4));
    assertFalse(king.canMove(4, -1));
  }

  @Test
  void testCanMoveToSamePosition() {
    assertFalse(king.canMove(4, 4));
  }
}
