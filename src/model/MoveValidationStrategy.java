package model;

/**
 * Author: Haffy & Fateh
 * Interface for defining move validation strategies for chess pieces.
 */
public interface MoveValidationStrategy {
    /**
     * Determines if a move is valid based on the piece type and game state.
     *
     * @param board  the game board
     * @param startX the starting x-coordinate
     * @param startY the starting y-coordinate
     * @param endX   the ending x-coordinate
     * @param endY   the ending y-coordinate
     * @param piece  the piece being moved
     * @return true if the move is valid, false otherwise
     */
    boolean isValidMove(Board board, int startX, int startY, int endX, int endY, Piece piece);
}