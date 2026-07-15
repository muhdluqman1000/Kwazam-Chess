package model;

/*
Author: Fateh
 * Represents the Tor piece in the game
 * Moves any number of unobstructed squares horizontally or vertically
 * Cannot jump over other pieces
 */
public class Tor extends Piece {
    private static final long serialVersionUID = 1L;
   // Constructor: Initializes the Tor piece with its color
    public Tor(boolean isWhite) {
        super("Tor", isWhite);
    }

    @Override
    public String getType() {
        return "Tor";
    }

    @Override
    public boolean isValidMove(Board board, int startX, int startY, int endX, int endY) {
        // Tor moves orthogonally
        if (startX != endX && startY != endY) return false;
        // Check for obstacles
        if (startX == endX) {
            int step = (endY - startY) / Math.abs(endY - startY);
            for (int i = startY + step; i != endY; i += step) {
                if (board.getCell(startX, i).getPiece() != null) return false;
            }
        } else {
            int step = (endX - startX) / Math.abs(endX - startX);
            for (int i = startX + step; i != endX; i += step) {
                if (board.getCell(i, startY).getPiece() != null) return false;
            }
        }

         // Ensure the target cell does not contain a teammate's piece
         Piece targetPiece = board.getCell(endX, endY).getPiece();
         if (targetPiece != null && targetPiece.isWhite() == this.isWhite()) {
             return false;
         }
         
        return true;
    }
}