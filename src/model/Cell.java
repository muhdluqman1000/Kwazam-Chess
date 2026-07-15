package model;

import java.io.Serializable;

/**
 * Author: Fateh
 * Represents a single cell on the game board.
 * Stores its position and the piece it contains, if any.
 */
public class Cell implements Serializable{
    private static final long serialVersionUID = 1L;
    private int x;
    private int y;
    private Piece piece;

    /**
     * Constructs a cell with specified coordinates and no piece.
     *
     * @param x The x-coordinate of the cell.
     * @param y The y-coordinate of the cell.
     */
    public Cell(int x, int y) {
        this.x = x;
        this.y = y;
        this.piece = null;
    }

    /**
     * Gets the x-coordinate of the cell.
     *
     * @return The x-coordinate.
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the y-coordinate of the cell.
     *
     * @return The y-coordinate.
     */
    public int getY() {
        return y;
    }

    /**
     * Gets the piece currently in the cell.
     *
     * @return The piece in the cell, or null if the cell is empty.
     */
    public Piece getPiece() {
        return piece;
    }

     /**
     * Sets the piece in the cell.
     *
     * @param piece The piece to place in the cell.
     */
    public void setPiece(Piece piece) {
        this.piece = piece;
    }
}