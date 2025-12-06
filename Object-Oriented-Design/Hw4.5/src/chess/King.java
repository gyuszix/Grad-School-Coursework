package chess;

/**
 * Represents a King chess piece.
 * The King can move one square in any direction on the chessboard.
 */
public class King extends AbstractPiece {

  /**
   * Constructs a King with the specified row, column, and color.
   *
   * @param row the row position of the King (0-7)
   * @param column the column position of the King (0-7)
   * @param color the color of the King
   */
  public King(int row, int column, Color color) {
    super(row, column, color);
  }

  /**
   * Determines if the King can move to the specified position.
   *
   * @param row the target row position
   * @param column the target column position
   * @return true if the King can move to the specified position, false otherwise
   */
  @Override
  public boolean canMove(int row, int column) {
    return Math.abs(this.getRow() - row) <= 1 &&
        Math.abs(this.getColumn() - column) <= 1 &&
        targetIsLegal(row, column);
  }
}
