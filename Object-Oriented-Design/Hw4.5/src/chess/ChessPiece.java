package chess;

/**
 * Represents a chess piece on a chessboard.
 * This interface provides basic functionality for chess pieces,
 * such as tracking their position and color, and checking if they
 * can capture another piece.
 */
public interface ChessPiece {

  int getRow();
  int getColumn();
  Color getColor(); // Return either Color.WHITE or Color.BLACK
  boolean canKill(ChessPiece piece);
  boolean canMove(int row, int column);
}
