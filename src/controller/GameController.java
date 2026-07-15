package controller;

import model.*;
import java.io.*;

/**
 * Author: Luqman & Faiq
 * GameController: Manages game logic and state for a strategic board game
 * Object-Oriented Concepts Implemented:
 * - Encapsulation: Private fields with controlled access through getters
 * - Composition: Contains Board object and manages game state
 * - Polymorphism: Uses polymorphic method calls with Piece subclasses (Ram, Sau)
 * - Delegation: Delegates move validation and board state to other classes (Board, Piece)
 */
public class GameController {
    // Encapsulated game state variables
    private Board board; // Composition: GameController owns a Board
    private boolean isWhiteTurn; // Tracks current player's turn
    private int turnCount; // Tracks number of turns played
    private boolean hasSwitchedTorAndXor; // Ensures Tor and Xor switch happens only once
    private boolean gameOver;  // Tracks game completion status
    private boolean whiteWins; // Tracks game winner

    // Getter methods
    public Board getBoard() {
        return this.board;
    }

    public boolean isWhiteTurn() {
        return this.isWhiteTurn;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public boolean didWhiteWin() {
        return whiteWins;
    }

    /**
     * Constructor initializes a new game state
     * Demonstrates object creation and initial state setup
     */
    public GameController() {
        newGame(); // Initialize new game state
    }

    /**
     * Resets game to initial state
     * Shows clear separation of initialization logic
     */
    public void newGame() {
        // Reinitialize all game state variables
        // Polymorphic behavior: Board constructor handles initial piece placement
        this.board = new Board();
        this.isWhiteTurn = false;  // Blue moves first
        this.turnCount = 0;
        this.hasSwitchedTorAndXor = false;
        this.gameOver = false;
        this.whiteWins = false;
    }

    /**
     * Saves current game state to file
     * Demonstrates object serialization and state preservation
     * @param filePath Path to save game state
     */
    public void saveGame(String filePath) throws IOException {
        // Serialize game state to file
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {
            oos.writeObject(board);
            oos.writeBoolean(isWhiteTurn);
            oos.writeInt(turnCount);
            oos.writeBoolean(hasSwitchedTorAndXor);
        }
    }

    /**
     * Loads previously saved game state
     * Demonstrates object deserialization and state restoration
     * @param filePath Path to load game state from
     */
    public void loadGame(String filePath) throws IOException, ClassNotFoundException {
        // Reconstructs game state from serialized data
        // Polymorphic reconstruction of Board and Piece objects
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filePath))) {
            this.board = (Board) ois.readObject();
            this.isWhiteTurn = ois.readBoolean();
            this.turnCount = ois.readInt();
            this.hasSwitchedTorAndXor = ois.readBoolean();

            boolean sauCaptured = checkSauCaptured();

            this.gameOver = sauCaptured;
            this.whiteWins = sauCaptured ? determineSauWinner() : false;
        }
    }

    // Helper methods for game logic
    private boolean checkSauCaptured() {
        boolean whiteSauExists = false;
        boolean blueSauExists = false;
        
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 5; j++) {
                Piece piece = board.getCell(i, j).getPiece();
                if (piece instanceof Sau) {
                    if (piece.isWhite()) {
                        whiteSauExists = true;
                    } else {
                        blueSauExists = true;
                    }
                }
            }
        }
        
        return !whiteSauExists || !blueSauExists;
    }
    
    // Helper method to determine Sau winner
    private boolean determineSauWinner() {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 5; j++) {
                Piece piece = board.getCell(i, j).getPiece();
                if (piece instanceof Sau) {
                    return !piece.isWhite(); // Winner is opposite color of remaining Sau
                }
            }
        }
        return false;
    }

    /**
     * Executes a game move with comprehensive validation
     * Demonstrates complex game logic and state management
     * @return Whether the move was successfully executed
     */
    public boolean makeMove(int startX, int startY, int endX, int endY) {
        // Validates move based on piece-specific rules
        // Handles turn switching, game-ending conditions
        // Polymorphic move validation through Piece.isValidMove()

        if (gameOver) {
            return false; // Prevent any move after game is over
        }

        System.out.println("Attempting to move piece from (" + startX + ", " + startY + ") to (" + endX + ", " + endY + ")");
        System.out.println("Current turn: " + (isWhiteTurn ? "Red" : "Blue"));
        Cell startCell = board.getCell(startX, startY);
        Cell endCell = board.getCell(endX, endY);
        Piece piece = startCell.getPiece();

        if (piece == null) {
            System.out.println("No piece at start position.");
            return false; // No piece to move
        }

        System.out.println("Piece at start position: " + piece.getType() + " (isWhite: " + piece.isWhite() + ")");

        if (piece.isWhite() != isWhiteTurn) {
            System.out.println("It's not the turn of the piece at start position.");
            return false; // Not this player's turn
        }

        Piece capturedPiece = endCell.getPiece();

        if (piece.isValidMove(board, startX, startY, endX, endY)) {
            // Move piece and update board
            endCell.setPiece(piece);
            startCell.setPiece(null);
            piece.incrementMoveCount();
            System.out.println("Piece moved successfully.");

            // Check for game end condition (Sau capture)
            if (capturedPiece instanceof Sau) {
                System.out.println("Game Over! Sau captured.");
                gameOver = true;
                whiteWins = !capturedPiece.isWhite();
                
                return true;
            }

            // Check if Ram reaches the end of the board to change direction
            if (piece instanceof Ram) {
                if ((piece.isWhite() && endX == 0) || (!piece.isWhite() && endX == 7)) {
                    ((Ram) piece).toggleDirection();
                    System.out.println("Ram direction toggled");
                }
            }

            // Switch turns
            isWhiteTurn = !isWhiteTurn;
            System.out.println("Turn switched to: " + (isWhiteTurn ? "Red" : "Blue"));
            turnCount++;

            // Check if both players have completed two turns and switch Tor and Xor only once
            if (turnCount == 4 && !hasSwitchedTorAndXor) {
                switchTorAndXor();
                hasSwitchedTorAndXor = true; // Ensure it only happens once
            }

            return true;
        } else {
            System.out.println("Invalid move.");
        }

        return false; // Invalid move
    }

    // Helper method to switch Tor and Xor pieces
    public void switchTurn() {
        isWhiteTurn = !isWhiteTurn;
        System.out.println("Turn switched to: " + (isWhiteTurn ? "Red" : "Blue"));
        turnCount++;

        // Check if both players have completed two turns and switch Tor and Xor only once
        if (turnCount == 4 && !hasSwitchedTorAndXor) {
            switchTorAndXor();
            hasSwitchedTorAndXor = true; // Ensure it only happens once
        }
    }

    // Helper method to switch Tor and Xor pieces
    private void switchTorAndXor() {
        System.out.println("Switching Tor and Xor pieces");

        // Switch white Tor and Xor
        switchPieces(0, 0, 0, 4);

        // Switch blue Tor and Xor
        switchPieces(7, 0, 7, 4);
    }

    // Helper method to switch pieces at two positions
    private void switchPieces(int x1, int y1, int x2, int y2) {
        Cell cell1 = board.getCell(x1, y1);
        Cell cell2 = board.getCell(x2, y2);
        Piece piece1 = cell1.getPiece();
        Piece piece2 = cell2.getPiece();

        cell1.setPiece(piece2);
        cell2.setPiece(piece1);

        System.out.println("Switched pieces at (" + x1 + ", " + y1 + ") and (" + x2 + ", " + y2 + ")");
    }
}

/**
 * Represents the state of the game at a given point in time. 
 * This class implements Serializable to allow the game state to be saved and loaded.
 */
class GameState implements Serializable {
    private static final long serialVersionUID = 1L;
    private Board board;
    private boolean isWhiteTurn;
    private int turnCount;
    private boolean hasSwitchedTorAndXor;

    /**
     * Constructor to initialize the game state.
     * 
     * @param board The current board configuration.
     * @param isWhiteTurn True if it's white's turn; false otherwise.
     * @param turnCount The number of turns played so far.
     * @param hasSwitchedTorAndXor True if the Tor and Xor pieces have been switched.
     */
    public GameState(Board board, boolean isWhiteTurn, int turnCount, boolean hasSwitchedTorAndXor) {
        this.board = board;
        this.isWhiteTurn = isWhiteTurn;
        this.turnCount = turnCount;
        this.hasSwitchedTorAndXor = hasSwitchedTorAndXor;
    }

    /**
     * Gets the current board configuration.
     * 
     * @return The current board object.
     */
    public Board getBoard() {
        return this.board;
    }
    
     /**
     * Checks whose turn it is.
     * 
     * @return True if it's the white player's turn; false otherwise.
     */
    public boolean isWhiteTurn() {
        return this.isWhiteTurn;
    }
    
    /**
     * Gets the number of turns played so far.
     * 
     * @return The current turn count.
     */
    public int getTurnCount() { 
        return turnCount; 
    }
    
    /**
     * Checks if the Tor and Xor pieces have been switched.
     * 
     * @return True if the pieces have been switched; false otherwise.
     */
    public boolean hasSwitchedTorAndXor() { 
        return hasSwitchedTorAndXor; 
    }
}