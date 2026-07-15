package model;

/**
 * Author: Haffy
 * Moves forward one square at a time
 * Represents the Ram piece with custom movement logic.
 * Can change movement direction when reaching board boundaries
 */
public class Ram extends Piece {
    private static final long serialVersionUID = 1L;
    private boolean movingForward;

    public Ram(boolean isWhite) {
        super("Ram", isWhite);
        this.movingForward = true; // Ram moves forward by default
    }

    @Override
    public boolean isValidMove(Board board, int startX, int startY, int endX, int endY) {
        System.out.println("Ram isValidMove called: startX=" + startX + ", startY=" + startY + ", endX=" + endX + ", endY=" + endY);
        if (startY != endY) {
            System.out.println("Ram can only move forward in the same column");
            return false; // Ram can only move forward in the same column
        }

        // Determine direction based on color and current movement direction
        int direction = (isWhite() && movingForward) || (!isWhite() && !movingForward) ? 1 : -1;
        System.out.println("Ram direction: " + direction);

        // Check if the move is exactly one step forward
        boolean oneStepForward = endX == startX + direction;
        System.out.println("One step forward: " + oneStepForward);

        // Check target cell
        Piece targetPiece = board.getCell(endX, endY).getPiece();
        boolean cellEmpty = targetPiece == null;
        boolean canCapture = targetPiece != null && targetPiece.isWhite() != this.isWhite();
        
        System.out.println("Target cell empty: " + cellEmpty);
        System.out.println("Can capture: " + canCapture);

        if (oneStepForward && (cellEmpty || canCapture)) {
            // Check if Ram reaches the end of the board to change direction
            if (endX == 0 || endX == 7) {
                movingForward = !movingForward;
                System.out.println("Ram reached the end of the board and changed direction");
            }
            return true;
        }

        System.out.println("Ram move is invalid");
        return false;
    }

    // Getter for movement direction
    public boolean isMovingForward() {
        return movingForward;
    }
    
    // Toggles the movement direction
    public void toggleDirection() {
        this.movingForward = !this.movingForward;
    }
}