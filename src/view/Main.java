package view;

/*
 * Author: Luqman & Faiq
 */
import javax.swing.SwingUtilities;
import controller.GameController;

// Entry point of the application
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            GameController gameController = new GameController();
            GameView gameView = new GameView(gameController);
            gameView.setVisible(true);
        });
    }
}