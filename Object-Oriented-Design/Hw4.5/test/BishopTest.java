import chess.Bishop;
import chess.Color;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BishopTest {
  private Bishop bishop;

  @BeforeEach
  void setUp() {
    bishop = new Bishop(4, 4, Color.WHITE);
  }

  @Test
  void testCanMoveValidDiagonalMoves() {
    assertTrue(bishop.canMove(2, 2));
    assertTrue(bishop.canMove(2, 6));
    assertTrue(bishop.canMove(6, 2));
    assertTrue(bishop.canMove(6, 6));
    assertTrue(bishop.canMove(5, 5));
    assertTrue(bishop.canMove(3, 3));
  }

  @Test
  void testCanMoveInvalidDiagonalMoves() {
    assertFalse(bishop.canMove(4, 5));
    assertFalse(bishop.canMove(4, 3));
    assertFalse(bishop.canMove(5, 4));
    assertFalse(bishop.canMove(3, 4));
  }

  @Test
  void testCanMoveOutOfBoard() {
    assertFalse(bishop.canMove(-1, 4));
    assertFalse(bishop.canMove(4, 8));
    assertFalse(bishop.canMove(8, 4));
    assertFalse(bishop.canMove(4, -1));
  }

  @Test
  void testTargetIsLegalSamePosition() {
    assertFalse(bishop.canMove(4, 4));
  }

  @Test
  void testCanKillSameColor() {
    Bishop sameColorBishop = new Bishop(5, 5, Color.WHITE);
    assertFalse(bishop.canKill(sameColorBishop));
  }

  @Test
  void testCanKillDifferentColor() {
    Bishop differentColorBishop = new Bishop(3, 3, Color.BLACK);
    assertTrue(bishop.canKill(differentColorBishop));
  }
}
