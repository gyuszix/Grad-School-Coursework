package chess;

public class Bishop extends AbstractChessPiece {

  public Bishop(int row, int column, Color color) {
    super(row, column, color);
  }

  @Override
  public boolean canMove(int row, int column) {
    if (!targetIsLegal(row, column)) {
      return false; // Check if the target is a legal square on the board
    }
    return isDiagonal(row, column); // Ensure the move is diagonal
  }
}
