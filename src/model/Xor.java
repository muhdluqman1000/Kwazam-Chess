package model;

/**
 * Author: Fateh
 * This class implements the Piece interface for the Xor piece.
 * The Xor moves diagonally, and this class checks if the move is valid.
 * The Xor cannot jump over other pieces, and it cannot capture its own team's pieces.
 */
public class Xor extends Piece {
    private static final long serialVersionUID = 1L;
    public Xor(boolean isWhite) {
        super("Xor", isWhite);
    }

    @Override
    public String getType() {
        return "Xor";
    }

    @Override
    public boolean isValidMove(Board board, int startX, int startY, int endX, int endY) {
        // Xor moves diagonally
        if (Math.abs(startX - endX) != Math.abs(startY - endY)) return false;
        // Check for obstacles
        int stepX = (endX - startX) / Math.abs(endX - startX);
        int stepY = (endY - startY) / Math.abs(endY - startY);
        for (int i = 1; i < Math.abs(endX - startX); i++) {
            if (board.getCell(startX + i * stepX, startY + i * stepY).getPiece() != null) return false;
        }

        // Ensure the target cell does not contain a teammate's piece
        Piece targetPiece = board.getCell(endX, endY).getPiece();
        if (targetPiece != null && targetPiece.isWhite() == this.isWhite()) {
            return false;
        }
        
        return true;
    }
}