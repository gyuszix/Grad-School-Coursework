package chess;

/**
 * Represents a Rook chess piece.
 * The Rook can move horizontally or vertically on the chessboard.
 */
public class Rook extends AbstractPiece {

  /**
   * Constructs a Rook with the specified row, column, and color.
   *
   * @param row the row position of the Rook (0-7)
   * @param column the column position of the Rook (0-7)
   * @param color the color of the Rook
   */
  public Rook(int row, int column, Color color) {
    super(row, column, color);
  }

  /**
   * Determines if the Rook can move to the specified position.
   *
   * @param row the target row position
   * @param column the target column position
   * @return true if the Rook can move to the specified position, false otherwise
   */
  @Override
  public boolean canMove(int row, int column) {
    return (this.getRow() == row || this.getColumn() == column) &&
        targetIsLegal(row, column);
  }
}
