package chess;

/**
 * Represents a Knight chess piece.
 * The Knight moves in an "L" shape: two squares in one direction
 * and then one square perpendicular to that, or vice versa.
 */
public class Knight extends AbstractPiece {

  /**
   * Constructs a Knight with the specified row, column, and color.
   *
   * @param row the row position of the Knight (0-7)
   * @param column the column position of the Knight (0-7)
   * @param color the color of the Knight
   */
  public Knight(int row, int column, Color color) {
    super(row, column, color);
  }

  /**
   * Determines if the Knight can move to the specified position.
   *
   * @param row the target row position
   * @param column the target column position
   * @return true if the Knight can move to the specified position, false otherwise
   */
  @Override
  public boolean canMove(int row, int column) {
    if (targetIsLegal(row, column)) {
      return (Math.abs(this.getRow() - row) == 2 && Math.abs(this.getColumn() - column) == 1) ||
          (Math.abs(this.getRow() - row) == 1 && Math.abs(this.getColumn() - column) == 2);
    }
    return false;
  }
}
