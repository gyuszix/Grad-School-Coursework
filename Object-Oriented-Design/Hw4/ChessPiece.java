package chess;

public interface ChessPiece {

  int getRow();
  int getColumn();
  Color getColor(); // Return either Color.WHITE or Color.BLACK
  boolean canKill(ChessPiece piece);
  boolen canMove(int row, int column);
}
