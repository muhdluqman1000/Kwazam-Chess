package model;

/*
 * Author: Haffy
 * Represents the Sau piece in the game
 * Can move only one square in any direction (horizontally, vertically, diagonally)
 * Represents the primary objective of the game (must be protected)
 */
public class Sau extends Piece {
    private static final long serialVersionUID = 1L;
    // Constructor: Initializes the Sau piece with its color
    public Sau(boolean isWhite) {
        super("Sau", isWhite);
    }

    @Override
    public boolean isValidMove(Board board, int startX, int startY, int endX, int endY) {
        System.out.println("Validating move for Sau from (" + startX + ", " + startY + ") to (" + endX + ", " + endY + ")");
        
        // Calculate the change in position
        int dx = Math.abs(endX - startX);
        int dy = Math.abs(endY - startY);

        // Check if the move is one step in any direction
        boolean isOneStep = (dx <= 1 && dy <= 1) && (dx + dy > 0);

        // Ensure the target cell is empty or contains an opponent's piece
        boolean targetCellValid = board.getCell(endX, endY).getPiece() == null ||
                                  board.getCell(endX, endY).getPiece().isWhite() != this.isWhite();

        // Validate move: both one-step and target cell conditions must be satisfied
        boolean isValid = isOneStep && targetCellValid;
        System.out.println("Move valid: " + isValid);
        return isValid;
    }
}