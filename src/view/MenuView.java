package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import controller.GameController;

/*
 *Author: Luqman, Faiq, Fateh & Haffy
 * Represents the main menu of the game.
 * MenuView is a dialog-based UI that serves as the game's menu interface
 * For starting a new game, loading/saving game progress, and viewing game rules.
 * It is displayed when the user clicks the "Menu" button in the GameView.
 */
public class MenuView extends JDialog {
    private static final long serialVersionUID = 1L; // Ensures compatibility during serialization
    private final GameController gameController; // Reference to the game's controller for logic delegation
    private final JFrame parentFrame; // Reference to the parent frame for dialog positioning

    // Constructor initializes the menu and sets its UI
    public MenuView(JFrame parent, GameController gameController) {
        super(parent, "Menu", true);
        this.parentFrame = parent;
        this.gameController = gameController;
        initializeUI();
    }

    // Sets up the layout, buttons, and styles for the menu
    private void initializeUI() {
        setLayout(new GridLayout(6, 1, 10, 10));
        setSize(200, 300);
        setLocationRelativeTo(parentFrame);

        // Create buttons with consistent styling
        JButton newGameButton = createStyledButton("New Game");
        JButton howToPlayButton = createStyledButton("How to Play");
        JButton saveGameButton = createStyledButton("Save Game");
        JButton loadGameButton = createStyledButton("Load Game");
        JButton aboutButton = createStyledButton("About");
        JButton exitButton = createStyledButton("Exit");

        // Add action listeners
        newGameButton.addActionListener(e -> handleNewGame());
        howToPlayButton.addActionListener(e -> showHowToPlay());
        saveGameButton.addActionListener(e -> handleSaveGame());
        loadGameButton.addActionListener(e -> handleLoadGame());
        aboutButton.addActionListener(e -> showAbout());
        exitButton.addActionListener(e -> handleExit());

        // Add buttons to dialog
        add(newGameButton);
        add(howToPlayButton);
        add(saveGameButton);
        add(loadGameButton);
        add(aboutButton);
        add(exitButton);

        // Add padding around the edges
        ((JPanel)getContentPane()).setBorder(
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );
    }

    // Helper method to create styled buttons with hover effects
    private JButton createStyledButton(String text) {
        JButton button = new JButton(text); // Create button with text
        button.setFocusPainted(false); // Remove focus border
        button.setBackground(new Color(0, 0, 139)); // Dark blue
        button.setForeground(Color.WHITE); // White text
        button.setFont(new Font("Arial", Font.BOLD, 14)); // Bold font
        button.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); // Padding
        
        // Add hover effect
        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                button.setBackground(new Color(0, 0, 180));
            }
            public void mouseExited(MouseEvent e) {
                button.setBackground(new Color(0, 0, 139));
            }
        });
        
        return button;
    }

    // Event handlers for menu actions
    private void handleNewGame() {
        int result = JOptionPane.showConfirmDialog(
            this,
            "Start a new game? Current progress will be lost.",
            "New Game",
            JOptionPane.YES_NO_OPTION
        );
        
        if (result == JOptionPane.YES_OPTION) {
            gameController.newGame();
            if (parentFrame instanceof GameView) {
                ((GameView) parentFrame).updateBoardView();
            }
            dispose();
        }
    }

    // Displays a dialog with the game rules
    private void showHowToPlay() {
        JDialog howToPlayDialog = new JDialog(this, "How to Play", true);
        howToPlayDialog.setLayout(new BorderLayout());
        
        JTextArea textArea = new JTextArea();
        textArea.setEditable(false);
        textArea.setWrapStyleWord(true);
        textArea.setLineWrap(true);
        textArea.setFont(new Font("Arial", Font.PLAIN, 14));
        textArea.setText("""
            Kwazam Chess Rules:
            
            Pieces and Their Moves:
            1. Tor: Moves any number of squares horizontally or vertically
            2. Biz: Moves in an L-shape (3 squares in one direction, then 2 squares perpendicular)
            3. Sau: Moves one square in any direction
            4. Xor: Moves any number of squares diagonally
            5. Ram: Moves forward one square at a time, changes direction when reaching the end
            
            Special Rules:
            - Blue moves first
            - After both players complete two moves, Tor and Xor switch positions
            - Capturing the opponent's Sau wins the game
            - Rams change direction when reaching the opposite end of the board
            
            General Rules:
            - Pieces cannot jump over other pieces (except Biz)
            - A piece cannot move to a square occupied by a friendly piece
            - Capturing is done by moving to a square occupied by an enemy piece
        """);
        
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        howToPlayDialog.add(scrollPane, BorderLayout.CENTER);
        howToPlayDialog.setSize(400, 500);
        howToPlayDialog.setLocationRelativeTo(this);
        howToPlayDialog.setVisible(true);
    }

    // Saves the current game state to a file
    private void handleSaveGame() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Save Game");
        
        if (fileChooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            try {
                gameController.saveGame(fileChooser.getSelectedFile().getPath());
                JOptionPane.showMessageDialog(this, "Game saved successfully!");
                dispose();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, 
                    "Error saving game: " + e.getMessage(),
                    "Save Error",
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // Loads a saved game state from a file
    private void handleLoadGame() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Load Game");
        
        if (fileChooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            try {
                gameController.loadGame(fileChooser.getSelectedFile().getPath());
                if (parentFrame instanceof GameView) {
                    ((GameView) parentFrame).updateBoardView();
                }
                JOptionPane.showMessageDialog(this, "Game loaded successfully!");
                dispose();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, 
                    "Error loading game: " + e.getMessage(),
                    "Load Error",
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // Displays an about dialog with information about the game
    private void showAbout() {
        JDialog aboutDialog = new JDialog(this, "About", true);
        aboutDialog.setLayout(new BorderLayout());
        
        JTextArea textArea = new JTextArea();
        textArea.setEditable(false);
        textArea.setWrapStyleWord(true);
        textArea.setLineWrap(true);
        textArea.setFont(new Font("Arial", Font.PLAIN, 14));
        textArea.setText("""
            Kwazam Chess
            Version 1.0

            Luqman | Faiq | Fateh | Haffy

            Created by Group H Section T20L for OOAD Project 2024.
            All rights reserved.
        """);
        
        textArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        aboutDialog.add(textArea, BorderLayout.CENTER);
        aboutDialog.setSize(300, 200);
        aboutDialog.setLocationRelativeTo(this);
        aboutDialog.setVisible(true);
    }

    // Prompts the user to confirm before exiting the game
    private void handleExit() {
        int result = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to exit? Unsaved progress will be lost.",
            "Exit Game",
            JOptionPane.YES_NO_OPTION
        );
        
        if (result == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }
}