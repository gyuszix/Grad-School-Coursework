package chess;

/**
 * Abstract class representing a chess piece on a chessboard.
 * This class implements the ChessPiece interface and provides
 * basic functionality for chess pieces, such as tracking their
 * position and color, and checking movement and capturing rules.
 */
public abstract class AbstractPiece implements ChessPiece {

  private final int row;
  private final int column;
  private final Color color;

  /**
   * Constructs an AbstractChessPiece with the specified row, column, and color.
   *
   * @param row the row position of the chess piece (0-7)
   * @param column the column position of the chess piece (0-7)
   * @param color the color of the chess piece
   * @throws IllegalArgumentException if the row or column is out of bounds (0-7)
   */
  public AbstractPiece(int row, int column, Color color) throws IllegalArgumentException {
    if (row < 0 || row > 7 || column < 0 || column > 7) {
      throw new IllegalArgumentException("Invalid row or column");
    }
    this.row = row;
    this.column = column;
    this.color = color;
  }

  @Override
  public int getRow() {
    return row;
  }

  @Override
  public int getColumn() {
    return column;
  }

  @Override
  public Color getColor() {
    return color;
  }

  /**
   * Determines if the chess piece can move to the specified position.
   *
   * @param row the target row position
   * @param column the target column position
   * @return true if the piece can move to the specified position, false otherwise
   */
  public abstract boolean canMove(int row, int column);

  @Override
  public boolean canKill(ChessPiece piece) {
    if (piece == null || this.color == piece.getColor()) {
      return false;
    }
    return canMove(piece.getRow(), piece.getColumn());
  }

  /**
   * Checks if the target position is a legal move for this piece.
   *
   * @param row the target row position
   * @param column the target column position
   * @return true if the target position is legal, false otherwise
   */
  public boolean targetIsLegal(int row, int column) {
    return (this.getRow() != row || this.getColumn() != column) &&
        row >= 0 && row <= 7 && column >= 0 && column <= 7;
  }

  /**
   * Determines if the movement from this piece's position to the
   * specified position is diagonal.
   *
   * @param row the target row position
   * @param column the target column position
   * @return true if the move is diagonal, false otherwise
   */
  public boolean isDiagonal(int row, int column) {
    return Math.abs(this.getRow() - row) == Math.abs(this.getColumn() - column);
  }
}
