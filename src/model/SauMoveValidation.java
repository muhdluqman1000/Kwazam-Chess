package model;

/*
 *Author: Haffy
 * This class implements the MoveValidationStrategy interface for the Sau piece.
 * A strategy class for validating moves of the Sau piece.
 */
public class SauMoveValidation implements MoveValidationStrategy {
    @Override
    public boolean isValidMove(Board board, int startX, int startY, int endX, int endY, Piece piece) {
        // Calculate the change in position
        int dx = Math.abs(endX - startX);
        int dy = Math.abs(endY - startY);

        // Check if the move is one step in any direction
        boolean isOneStep = (dx <= 1 && dy <= 1) && (dx + dy > 0);

        // Ensure the target cell is empty or contains an opponent's piece
        boolean targetCellValid = board.getCell(endX, endY).getPiece() == null ||
                                  board.getCell(endX, endY).getPiece().isWhite() != piece.isWhite();

        return isOneStep && targetCellValid;
    }
}
