package chess;

/**
 * Represents a Queen chess piece.
 * The Queen can move horizontally, vertically, or diagonally on the chessboard.
 */
public class Queen extends AbstractPiece {

  /**
   * Constructs a Queen with the specified row, column, and color.
   *
   * @param row the row position of the Queen (0-7)
   * @param column the column position of the Queen (0-7)
   * @param color the color of the Queen
   */
  public Queen(int row, int column, Color color) {
    super(row, column, color);
  }

  /**
   * Determines if the Queen can move to the specified position.
   *
   * @param row the target row position
   * @param column the target column position
   * @return true if the Queen can move to the specified position, false otherwise
   */
  @Override
  public boolean canMove(int row, int column) {
    // A Queen can move horizontally, vertically, or diagonally
    return (this.getRow() == row || this.getColumn() == column || isDiagonal(row, column)) &&
        targetIsLegal(row, column);
  }
}
