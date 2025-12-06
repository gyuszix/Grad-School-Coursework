package chess;

/**
 * Represents a Bishop chess piece.
 * The Bishop can move diagonally on the chessboard.
 */
public class Bishop extends AbstractPiece {

  /**
   * Constructs a Bishop with the specified row, column, and color.
   *
   * @param row the row position of the Bishop (0-7)
   * @param column the column position of the Bishop (0-7)
   * @param color the color of the Bishop
   */
  public Bishop(int row, int column, Color color) {
    super(row, column, color);
  }

  /**
   * Determines if the Bishop can move to the specified position.
   *
   * @param row the target row position
   * @param column the target column position
   * @return true if the Bishop can move to the specified position, false otherwise
   */
  @Override
  public boolean canMove(int row, int column) {
    if (!targetIsLegal(row, column)) {
      return false; // Check if the target is a legal square on the board
    }
    return isDiagonal(row, column); // Ensure the move is diagonal
  }
}
