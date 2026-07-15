package model;

/**
 * Author: Haffy
 * Design Pattern: Strategy Pattern
 * A strategy class for validating moves of the Biz piece.
 * Implements the MoveValidationStrategy interface.
 */
public class BizMoveValidation implements MoveValidationStrategy {

    /**
     * Validates if the move from the starting position to the target position is valid
     * for the Biz piece based on its unique L-shape movement rules.
     *
     * @param board The current state of the board.
     * @param startX The starting x-coordinate of the piece.
     * @param startY The starting y-coordinate of the piece.
     * @param endX The target x-coordinate for the piece.
     * @param endY The target y-coordinate for the piece.
     * @param piece The piece being moved.
     * @return True if the move is valid, false otherwise.
     */
    @Override
    public boolean isValidMove(Board board, int startX, int startY, int endX, int endY, Piece piece) {
        // Calculate the change in position
        int dx = Math.abs(endX - startX);
        int dy = Math.abs(endY - startY);

        // Check if the move is a valid 3x2 L shape
        boolean isLShape = (dx == 2 && dy == 1) || (dx == 1 && dy == 2);

        // Ensure the target cell is empty or contains an opponent's piece
        boolean targetCellValid = board.getCell(endX, endY).getPiece() == null ||
                                  board.getCell(endX, endY).getPiece().isWhite() != piece.isWhite();

        // Return true if the move is a valid L shape and the target cell is empty or contains an opponent's piece
        return isLShape && targetCellValid;
    }
}