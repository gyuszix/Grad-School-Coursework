package chess;

/**
 * Represents a Pawn chess piece.
 * The Pawn moves forward one square, or two squares from its starting position,
 * and captures diagonally.
 */
public class Pawn extends AbstractPiece {

  /**
   * Constructs a Pawn with the specified row, column, and color.
   *
   * @param row the row position of the Pawn (0-7)
   * @param column the column position of the Pawn (0-7)
   * @param color the color of the Pawn
   * @throws IllegalArgumentException if a pawn is created in the royal row for its color
   */
  public Pawn(int row, int column, Color color) throws IllegalArgumentException {
    super(row, column, color);
    if ((color == Color.WHITE && row == 0) || (color == Color.BLACK && row == 7)) {
      throw new IllegalArgumentException("No pawns may be created in the " +
          "'royal row for their color");
    }
  }

  /**
   * Determines if the Pawn can move to the specified position.
   *
   * @param row the target row position
   * @param column the target column position
   * @return true if the Pawn can move to the specified position, false otherwise
   */
  @Override
  public boolean canMove(int row, int column) {
    if (!targetIsLegal(row, column)) {
      return false;
    }

    if (this.getColor() == Color.WHITE) {
      // First move: can move one or two squares forward
      if (this.getRow() == 1 && this.getColumn() == column && (row == 2 || row == 3)) {
        return true;
      }
      // Standard move: can move one square forward
      return row == this.getRow() + 1 && this.getColumn() == column;
    }

    if (this.getColor() == Color.BLACK) {
      // First move: can move one or two squares forward
      if (this.getRow() == 6 && this.getColumn() == column && (row == 5 || row == 4)) {
        return true;
      }
      // Standard move: can move one square forward
      return row == this.getRow() - 1 && this.getColumn() == column;
    }

    return false;
  }

  /**
   * Determines if the Pawn can kill the specified piece.
   *
   * @param piece the chess piece to check against
   * @return true if the Pawn can kill the specified piece, false otherwise
   */
  @Override
  public boolean canKill(ChessPiece piece) {
    // A pawn can't kill a piece of the same color
    if (piece == null || this.getColor() == piece.getColor()) {
      return false;
    }

    // For White Pawn: can kill diagonally forward
    if (this.getColor() == Color.WHITE) {
      return (piece.getRow() == this.getRow() + 1) &&
          (Math.abs(piece.getColumn() - this.getColumn()) == 1) &&
          targetIsLegal(piece.getRow(), piece.getColumn());
    }

    // For Black Pawn: can kill diagonally forward
    if (this.getColor() == Color.BLACK) {
      return (piece.getRow() == this.getRow() - 1) &&
          (Math.abs(piece.getColumn() - this.getColumn()) == 1) &&
          targetIsLegal(piece.getRow(), piece.getColumn());
    }

    return false;
  }
}
