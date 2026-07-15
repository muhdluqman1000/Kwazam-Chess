package model;

import java.io.Serializable;

/**
 * Author: Fateh
 * Abstract class representing a generic chess piece.
 */
public abstract class Piece implements Serializable {
    private static final long serialVersionUID = 1L;
    private String type; // Piece type
    private boolean isWhite; // True if the piece is red, false if blue
    private int moveCount; // Number of times the piece has moved
    private MoveValidationStrategy moveValidationStrategy; // Strategy pattern

    public Piece(String type, boolean isWhite) {
        this.type = type;
        this.isWhite = isWhite;
        this.moveCount = 0;
    }

    public String getType() {
        return type;
    }

    public boolean isWhite() {
        return isWhite;
    }

    public int getMoveCount() {
        return moveCount;
    }

    // Increment the move count when making a move
    public void incrementMoveCount() {
        moveCount++;
    }

    // Decrement the move count when undoing a move
    public void decrementMoveCount() {
        moveCount--;
    }

    // Checks if a move is valid based on the move validation strategy
    public boolean isValidMove(Board board, int startX, int startY, int endX, int endY) {
        return moveValidationStrategy.isValidMove(board, startX, startY, endX, endY, this);
    }

    // Sets the move validation strategy for the piece
    public void setMoveValidationStrategy(MoveValidationStrategy strategy) {
        this.moveValidationStrategy = strategy;
    }
}