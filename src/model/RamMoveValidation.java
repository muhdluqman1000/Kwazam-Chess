package model;

/**
 * Author: Haffy
 * A strategy class for validating moves of the Ram piece.
 * Validates the move of a Ram piece
 * Implements the MoveValidationStrategy interface.
*/
public class RamMoveValidation implements MoveValidationStrategy {
    @Override
    public boolean isValidMove(Board board, int startX, int startY, int endX, int endY, Piece piece) {
        // Ram can only move in the same column
        if (startY != endY) return false;

        // Determine the direction based on color
        Ram ram = (Ram) piece;
        int direction = (ram.isWhite() && ram.isMovingForward()) || (!ram.isWhite() && !ram.isMovingForward()) ? 1 : -1;

        // Check if the move is exactly one step forward
        boolean oneStepForward = endX == startX + direction;

        // Check target cell
        Piece targetPiece = board.getCell(endX, endY).getPiece();
        boolean cellEmpty = targetPiece == null;
        boolean canCapture = targetPiece != null && targetPiece.isWhite() != piece.isWhite();

        // Return true if the move is one step forward and the target cell is empty or contains an opponent's piece
        return oneStepForward && (cellEmpty || canCapture);
    }
}