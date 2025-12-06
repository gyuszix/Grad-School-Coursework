package chess;


public class King  extends AbstractChessPiece {

  public King(int row, int column, Color color) {
    super(row, column, color);
  }

  @Override
  public boolean canMove(int row, int column) {
    return Math.abs(this.getRow() - row) <= 1 &&
        Math.abs(this.getColumn() - column) <= 1 &&
        targetIsLegal(row, column);
  }
}
