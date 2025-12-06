import chess.Color;
import chess.Knight;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class KnightTest {
  private Knight knight;

  @BeforeEach
  void setUp() {
    knight = new Knight(4, 4, Color.WHITE);
  }

  @Test
  void testCanMoveValidKnightMoves() {
    assertTrue(knight.canMove(2, 3));
    assertTrue(knight.canMove(2, 5));
    assertTrue(knight.canMove(3, 2));
    assertTrue(knight.canMove(3, 6));
    assertTrue(knight.canMove(5, 2));
    assertTrue(knight.canMove(5, 6));
    assertTrue(knight.canMove(6, 3));
    assertTrue(knight.canMove(6, 5));
  }

  @Test
  void testCanMoveInvalidKnightMoves() {
    assertFalse(knight.canMove(4, 4));
    assertFalse(knight.canMove(5, 5));
    assertFalse(knight.canMove(2, 4));
    assertFalse(knight.canMove(4, 6));
    assertFalse(knight.canMove(1, 1));
  }

  @Test
  void testCanMoveOutOfBoard() {
    assertFalse(knight.canMove(-1, 4));
    assertFalse(knight.canMove(4, 8));
    assertFalse(knight.canMove(8, 4));
    assertFalse(knight.canMove(4, -1));
  }
}
