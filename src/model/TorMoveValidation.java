package model;

/**
 * Author: Fateh
 * This class implements the MoveValidationStrategy interface for the Tor piece.
 * The Tor moves orthogonally, and this class checks if the move is valid.
 * The Tor cannot jump over other pieces, and it cannot capture its own team's pieces.
 */
public class TorMoveValidation implements MoveValidationStrategy {
    @Override
    public boolean isValidMove(Board board, int startX, int startY, int endX, int endY, Piece piece) {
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
        if (targetPiece != null && targetPiece.isWhite() == piece.isWhite()) {
            return false;
        }
        
        return true;
    }
}