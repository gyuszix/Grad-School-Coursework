import chess.AbstractPiece;
import chess.Color;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AbstractPieceTest {

  private class TestPiece extends AbstractPiece {
    public TestPiece(int row, int column, Color color) {
      super(row, column, color);
    }

    @Override
    public boolean canMove(int row, int column) {
      // A dummy implementation just for testing
      return (this.getRow() != row || this.getColumn() != column);
    }
  }

  private TestPiece whitePiece;
  private TestPiece blackPiece;

  @BeforeEach
  void setUp() {
    whitePiece = new TestPiece(1, 1, Color.WHITE);
    blackPiece = new TestPiece(6, 6, Color.BLACK);
  }

  @Test
  void testConstructorValidInput() {
    assertDoesNotThrow(() -> new TestPiece(0, 0, Color.WHITE));
    assertDoesNotThrow(() -> new TestPiece(7, 7, Color.BLACK));
  }

  @Test
  void testConstructorInvalidRow() {
    assertThrows(IllegalArgumentException.class, () -> new TestPiece(-1, 0, Color.WHITE));
    assertThrows(IllegalArgumentException.class, () -> new TestPiece(8, 0, Color.BLACK));
  }

  @Test
  void testConstructorInvalidColumn() {
    assertThrows(IllegalArgumentException.class, () -> new TestPiece(0, -1, Color.WHITE));
    assertThrows(IllegalArgumentException.class, () -> new TestPiece(0, 8, Color.BLACK));
  }

  @Test
  void testGetRow() {
    assertEquals(1, whitePiece.getRow());
    assertEquals(6, blackPiece.getRow());
  }

  @Test
  void testGetColumn() {
    assertEquals(1, whitePiece.getColumn());
    assertEquals(6, blackPiece.getColumn());
  }

  @Test
  void testGetColor() {
    assertEquals(Color.WHITE, whitePiece.getColor());
    assertEquals(Color.BLACK, blackPiece.getColor());
  }

  @Test
  void testCanKillSameColor() {
    TestPiece sameColorPiece = new TestPiece(3, 3, Color.WHITE);
    assertFalse(whitePiece.canKill(sameColorPiece)); // Same color, should return false
    sameColorPiece = new TestPiece(4, 4, Color.BLACK);
    assertFalse(blackPiece.canKill(sameColorPiece)); // Same color, should return false
  }

  @Test
  void testCanKillDifferentColor() {
    TestPiece differentColorPiece = new TestPiece(2, 2, Color.BLACK);
    assertTrue(whitePiece.canKill(differentColorPiece)); // Different color, should return true
  }

  @Test
  void testTargetIsLegal() {
    assertTrue(whitePiece.targetIsLegal(2, 2)); // Different square
    assertFalse(whitePiece.targetIsLegal(1, 1)); // Same square
    assertFalse(whitePiece.targetIsLegal(8, 8)); // Invalid square
  }

  @Test
  void testIsDiagonal() {
    assertTrue(whitePiece.isDiagonal(3, 3)); // Diagonal move
    assertFalse(whitePiece.isDiagonal(3, 2)); // Not diagonal
  }
}
