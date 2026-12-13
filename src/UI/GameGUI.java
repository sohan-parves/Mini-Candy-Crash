package UI;

import Controller.GameController;
import Logic.GameBoard;

import javax.swing.JFrame;
import java.awt.BorderLayout;

public class GameGUI extends JFrame {

    public GameGUI() {
        GameBoard gameBoard = new GameBoard();
        ScoreBar scoreBar = new ScoreBar();
        BoardPanel boardPanel = new BoardPanel();

        GameController controller =
                new GameController(gameBoard, boardPanel, scoreBar);

        boardPanel.setCellClickListener(controller::onCellClicked);
        scoreBar.setRestartListener(controller::restart);

        setTitle("Mini Candy Crash");
        setSize(600, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        add(scoreBar, BorderLayout.NORTH);
        add(boardPanel, BorderLayout.CENTER);

        setVisible(true);
        controller.start();
    }
}
