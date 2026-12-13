package Controller;

import Logic.GameBoard;
import Model.Cell;
import UI.BoardPanel;
import UI.ScoreBar;

public class GameController {

    private final GameBoard gameBoard;
    private final BoardPanel boardPanel;
    private final SelectionManager selection;
    private final TurnPlayer turnPlayer;

    public GameController(GameBoard gameBoard, BoardPanel boardPanel, ScoreBar scoreBar) {
        this.gameBoard = gameBoard;
        this.boardPanel = boardPanel;
        this.selection = new SelectionManager(boardPanel);
        this.turnPlayer = new TurnPlayer(gameBoard, boardPanel, scoreBar);
    }

    public void start() {
        turnPlayer.refresh();
    }

    public void onCellClicked(int row, int col) {
        if (boardPanel.isAnimating()) {
            return;
        }

        if (!selection.hasSelection()) {
            selection.select(new Cell(row, col));
            return;
        }

        Cell selected = selection.getSelected();

        if (selected.isAt(row, col)) {
            selection.clear();
            return;
        }

        if (gameBoard.isAdjacent(selected.getRow(), selected.getCol(), row, col)) {
            selection.clear();
            turnPlayer.playMove(selected, new Cell(row, col));
            return;
        }

        selection.clear();
        selection.select(new Cell(row, col));
    }

    public void restart() {
        if (boardPanel.isAnimating()) {
            return;
        }
        selection.clear();
        gameBoard.generateBoard();
        turnPlayer.refresh();
    }
}
