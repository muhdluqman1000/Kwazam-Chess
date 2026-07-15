package model;

import java.io.Serializable;

/**
 * Author: Fateh
 * Represents the game board containing a grid of cells.
 * Handles initialization and retrieval of cell states.
 */
public class Board implements Serializable {
    private static final long serialVersionUID = 1L;
    private Cell[][] cells;

    /**
     * Constructs the game board and initializes its cells.
     */
    public Board() {
        cells = new Cell[8][5];
        initializeBoard();
    }

    /**
     * Initializes the game board with pieces in their starting positions.
     */
    private void initializeBoard() {
        // Initialize cells
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 5; j++) {
                cells[i][j] = new Cell(i, j);
            }
        }
    
        // Place red pieces at the top (row 0)
        cells[0][0].setPiece(new Tor(true));
        cells[0][1].setPiece(new Biz(true));
        cells[0][2].setPiece(new Sau(true));
        cells[0][3].setPiece(new Biz(true));
        cells[0][4].setPiece(new Xor(true));
    
        // Place red Ram pieces on second row (row 1)
        for (int j = 0; j < 5; j++) {
            cells[1][j].setPiece(new Ram(true));
        }
    
        // Place blue pieces at the bottom (row 7)
        cells[7][0].setPiece(new Xor(false));
        cells[7][1].setPiece(new Biz(false));
        cells[7][2].setPiece(new Sau(false));
        cells[7][3].setPiece(new Biz(false));
        cells[7][4].setPiece(new Tor(false));
    
        // Place blue Ram pieces on second-to-last row (row 6)
        for (int j = 0; j < 5; j++) {
            cells[6][j].setPiece(new Ram(false));
        }
    }

    /**
     * Retrieves a specific cell on the board.
     *
     * @param x The x-coordinate of the cell.
     * @param y The y-coordinate of the cell.
     * @return The cell at the specified coordinates.
     */
    public Cell getCell(int x, int y) {
        return cells[x][y];
    }
}