package chess;

public abstract class AbstractChessPiece implements ChessPiece{

  private final int row;
  private final int column;
  private final Color color;

  public AbstractChessPiece(int row, int column, Color color) throws IllegalArgumentException {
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

  public abstract boolean  canMove(int row, int column);

  @Override
  public boolean canKill(ChessPiece piece) {
    if (piece == null || this.color == piece.getColor()) {
      return false;
    }
    return canMove(piece.getRow(), piece.getColumn());
  }

  protected boolean targetIsLegal(int row, int column) {
    return (this.getRow() != row || this.getColumn() != column) &&
        row >= 0 && row <= 7 && column >= 0 && column <= 7;
  }

  protected boolean isDiagonal(int row, int column) {
    return Math.abs(this.getRow() - row) == Math.abs(this.getColumn() - column);
  }
}
