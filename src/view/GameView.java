package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.Map;
import controller.GameController;
import model.Board;
import model.Cell;
import model.Piece;

/**
 * Author: Luqman & Faiq
 * GameView: View component in MVC architecture for Kwazam Chess
 * Key Object-Oriented Design Principles:
 * - Composition: Contains GameController, UI components
 * - Encapsulation: Private fields, controlled access to game state
 * - Delegation: Handles UI interactions, delegates game logic to GameController
 */
public class GameView extends JFrame {
    // Composition: Aggregates GameController and UI components
    private static final long serialVersionUID = 1L;
    private final GameController gameController;
    private JButton[][] buttons;

    // Composition: Icon management through maps
    private Map<String, ImageIcon> pieceIcons;
    private Map<String, ImageIcon> bluePieceIcons;
    private JPanel boardPanel;
    private JPanel mainPanel;
    private int selectedX = -1;
    private int selectedY = -1;
    private boolean isFlipped = false;
    private JLabel statusLabel;
    private JButton menuButton;

    private static final Color DARK_BLUE = new Color(0, 0, 139);
    private static final Color LIGHT_BLUE = new Color(173, 216, 230);
    private static final Color BOARD_BACKGROUND = new Color(245, 245, 245);
    private static final int CELL_SIZE = 80;

    /**
     * Constructor demonstrates dependency injection and initialization
     * @param gameController Game logic controller
     */
    public GameView(GameController gameController) {
        // Composition: Initializing game components
        this.gameController = gameController;
        this.buttons = new JButton[8][5];
        this.pieceIcons = new HashMap<>();
        this.bluePieceIcons = new HashMap<>();
        this.boardPanel = new JPanel(new GridLayout(8, 5));
        this.mainPanel = new JPanel(new BorderLayout(20, 20));
        this.statusLabel = new JLabel();
        this.menuButton = createMenuButton();
        
        loadPieceIcons();
        initializeUI();
    }

    // Encapsulation: Creates a styled menu button
    private JButton createMenuButton() {
        JButton button = new JButton("Menu");
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setBackground(DARK_BLUE);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showMenu();
            }
        });
        return button;
    }

    // Encapsulation: Displays the menu dialog
    private void showMenu() {
        MenuView menuView = new MenuView(this, gameController);
        menuView.setVisible(true);
    }

    /**
     * Loads piece icons demonstrating strategy for resource management
     * Polymorphic icon loading based on piece type and color
     */
    private void loadPieceIcons() {
        pieceIcons = new HashMap<>();
        // Now loading red piece icons
        pieceIcons.put("Tor", new ImageIcon(getClass().getResource("/images/tor.png")));
        pieceIcons.put("Biz", new ImageIcon(getClass().getResource("/images/biz.png")));
        pieceIcons.put("Sau", new ImageIcon(getClass().getResource("/images/sau.png")));
        pieceIcons.put("Xor", new ImageIcon(getClass().getResource("/images/xor.png")));
        pieceIcons.put("Ram", new ImageIcon(getClass().getResource("/images/ram.png")));

        bluePieceIcons = new HashMap<>();
        bluePieceIcons.put("Tor", new ImageIcon(getClass().getResource("/images/tor_blue.png")));
        bluePieceIcons.put("Biz", new ImageIcon(getClass().getResource("/images/biz_blue.png")));
        bluePieceIcons.put("Sau", new ImageIcon(getClass().getResource("/images/sau_blue.png")));
        bluePieceIcons.put("Xor", new ImageIcon(getClass().getResource("/images/xor_blue.png")));
        bluePieceIcons.put("Ram", new ImageIcon(getClass().getResource("/images/ram_blue.png")));
    }

    // Encapsulation: Initializes the UI components
    private void initializeUI() {
        setTitle("Kwazam Chess");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        mainPanel = new JPanel(new BorderLayout(20, 20));
        mainPanel.setBackground(BOARD_BACKGROUND);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setBackground(BOARD_BACKGROUND);
        JLabel titleLabel = new JLabel("Kwazam Chess");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(DARK_BLUE);
        titlePanel.add(titleLabel, BorderLayout.CENTER);

        menuButton = new JButton("Menu");
        menuButton.setFont(new Font("Arial", Font.BOLD, 14));
        menuButton.setBackground(DARK_BLUE);
        menuButton.setForeground(Color.WHITE);
        menuButton.setFocusPainted(false);
        menuButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showMenu();
            }
        });
        titlePanel.add(menuButton, BorderLayout.EAST);

        JPanel boardContainer = new JPanel(new GridBagLayout());
        boardContainer.setBackground(BOARD_BACKGROUND);

        boardPanel = new JPanel(new GridLayout(8, 5)) {
            @Override
            public Dimension getPreferredSize() {
                int width = 5 * CELL_SIZE;
                int height = 8 * CELL_SIZE;
                return new Dimension(width, height);
            }
        };
        boardPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(DARK_BLUE, 3),
            BorderFactory.createEmptyBorder(2, 2, 2, 2)
        ));

        buttons = new JButton[8][5];
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 5; j++) {
                buttons[i][j] = new JButton();
                buttons[i][j].setPreferredSize(new Dimension(CELL_SIZE, CELL_SIZE));
                buttons[i][j].setMargin(new Insets(0, 0, 0, 0));
                buttons[i][j].setBorder(BorderFactory.createLineBorder(DARK_BLUE, 1));
                
                if ((i + j) % 2 == 0) {
                    buttons[i][j].setBackground(Color.WHITE);
                } else {
                    buttons[i][j].setBackground(LIGHT_BLUE);
                }
                
                buttons[i][j].addActionListener(new ButtonClickListener(i, j));
                buttons[i][j].setFocusPainted(false);
                boardPanel.add(buttons[i][j]);
            }
        }

        boardContainer.add(boardPanel);
        
        mainPanel.add(titlePanel, BorderLayout.NORTH);
        mainPanel.add(boardContainer, BorderLayout.CENTER);
        
        // Create status panel with the status label
        JPanel statusPanel = new JPanel();
        statusPanel.setBackground(BOARD_BACKGROUND);
        statusLabel = new JLabel("Blue's Turn"); // Initialize the status label
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        statusPanel.add(statusLabel);
        mainPanel.add(statusPanel, BorderLayout.SOUTH);

        add(mainPanel);
        setMinimumSize(new Dimension(500, 700));
        pack();
        setLocationRelativeTo(null);

        updateBoardView();
    }

    // Helper method to resize the board based on the cell size
    private void resizeBoard() {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 5; j++) {
                resizeButtonIcon(buttons[i][j], CELL_SIZE, CELL_SIZE);
            }
        }
        revalidate();
        repaint();
    }

    private void resizeButtonIcon(JButton button, int width, int height) {
        Icon icon = button.getIcon();
        if (icon instanceof ImageIcon) {
            Image img = ((ImageIcon) icon).getImage();
            Image scaledImg = img.getScaledInstance(width - 8, height - 8, Image.SCALE_SMOOTH);
            button.setIcon(new ImageIcon(scaledImg));
        }
    }

    private ImageIcon getPieceIcon(Piece piece) {
        if (piece.isWhite()) {  // isWhite() now represents Red pieces
            return pieceIcons.get(piece.getType());
        } else {
            return bluePieceIcons.get(piece.getType());
        }
    }

    /**
     * Updates board view demonstrates observer pattern
     * Reflects current game state through UI updates
     * Board flipping logic is encapsulated within this method
     */
    public void updateBoardView() {
        Board board = gameController.getBoard();  // Now uses the new getter
        boolean isWhiteTurn = gameController.isWhiteTurn();  // Now uses the new getter
        isFlipped = isWhiteTurn;

        if (gameController.isGameOver()) {
            String winner = gameController.didWhiteWin() ? "Red Wins!" : "Blue Wins!";
            setTitle("Kwazam Chess - " + winner);
            statusLabel.setText(winner);
            return;
        }

        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 5; j++) {
                int displayI = isFlipped ? 7 - i : i;
                int displayJ = isFlipped ? 4 - j : j;
                
                Cell cell = board.getCell(i, j);
                if (cell != null && cell.getPiece() != null) {
                    ImageIcon icon = getPieceIcon(cell.getPiece());
                    if (isFlipped) {
                        icon = rotateIcon(icon);
                    }
                    buttons[displayI][displayJ].setIcon(icon);
                } else {
                    buttons[displayI][displayJ].setIcon(null);
                }
            }
        }
        resizeBoard();
        
        // Update both the window title and status label
        String turnText = isWhiteTurn ? "Red's Turn" : "Blue's Turn";
        setTitle("Kwazam Chess - " + turnText);
        statusLabel.setText(turnText);

        revalidate();
        repaint();
    }

    // Helper method to rotate an icon by 180 degrees
    private ImageIcon rotateIcon(ImageIcon icon) {
        int width = icon.getImage().getWidth(null);
        int height = icon.getImage().getHeight(null);
        
        java.awt.image.BufferedImage bufferedImage = 
            new java.awt.image.BufferedImage(width, height, java.awt.image.BufferedImage.TYPE_INT_ARGB);
        
        Graphics2D g2d = bufferedImage.createGraphics();
        g2d.rotate(Math.PI, width/2, height/2);
        g2d.drawImage(icon.getImage(), 0, 0, null);
        g2d.dispose();
        
        return new ImageIcon(bufferedImage);
    }

    /**
     * Handles piece movement logic
     * Demonstrates delegation to GameController for move validation
     */
    private class ButtonClickListener implements ActionListener {
        // Encapsulates move selection and validation logic
        // Delegates final move decision to GameController
        private int x, y;
    
        public ButtonClickListener(int x, int y) {
            this.x = x;
            this.y = y;
        }
    
        // Encapsulation: Handles piece selection and move validation
        @Override
        public void actionPerformed(ActionEvent e) {
            int actualX = isFlipped ? 7 - x : x;
            int actualY = isFlipped ? 4 - y : y;
    
            if (selectedX == -1 && selectedY == -1) {
                selectedX = actualX;
                selectedY = actualY;
                buttons[x][y].setBorder(BorderFactory.createLineBorder(Color.RED, 2));
                System.out.println("Piece selected at: (" + selectedX + ", " + selectedY + ")");
            } else {
                int displayX = isFlipped ? 7 - selectedX : selectedX;
                int displayY = isFlipped ? 4 - selectedY : selectedY;
                buttons[displayX][displayY].setBorder(BorderFactory.createLineBorder(DARK_BLUE, 1));
                
                System.out.println("Move piece from: (" + selectedX + ", " + selectedY + ") to (" + actualX + ", " + actualY + ")");
                if (gameController.makeMove(selectedX, selectedY, actualX, actualY)) {
                    updateBoardView();

                    if (gameController.isGameOver()) {
                        String winner = gameController.didWhiteWin() ? "Red" : "Blue";
                        JOptionPane.showMessageDialog(
                            null, 
                            winner + " wins by capturing the Sau!", 
                            "Game Over", 
                            JOptionPane.INFORMATION_MESSAGE
                        );
                    }
                    
                } else {
                    System.out.println("Invalid move");
                }
                selectedX = -1;
                selectedY = -1;
            }
        }
    }
}