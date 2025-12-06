package chess;

public class Rook extends AbstractChessPiece{

  public Rook(int row, int column, Color color) {
    super(row, column, color);
  }

  @Override
  public boolean canMove(int row, int column) {
    return (this.getRow() == row || this.getColumn() == column) &&
        targetIsLegal(row, column);
  }
}
