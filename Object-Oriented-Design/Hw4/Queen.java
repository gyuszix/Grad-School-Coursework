package chess;

public class Queen extends AbstractChessPiece {

  public Queen(int row, int column, Color color) {
    super(row, column, color);
  }

  @Override
  public boolean canMove(int row, int column) {
    // A Queen can move horizontally, vertically, or diagonally
    return (this.getRow() == row || this.getColumn() == column || isDiagonal(row, column)) &&
        targetIsLegal(row, column);
  }
}
