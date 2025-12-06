package chess;

public class Knight extends AbstractChessPiece {

  public Knight(int row, int column, Color color) {
    super(row, column, color);
  }

  @Override
  public boolean canMove(int row, int column) {
    if (targetIsLegal(row, column)) {
      return (Math.abs(this.getRow() - row) == 2) && (Math.abs(this.getColumn() - column) == 1) ||
          (Math.abs(this.getRow() - row) == 1) && (Math.abs(this.getColumn() - column) == 2);
    }
    return false;
  }

}
