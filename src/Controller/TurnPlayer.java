package Controller;

import Animation.ButtonMove;
import Animation.ClearAnimation;
import Animation.ClearTarget;
import Animation.Easing;
import Animation.SlideAnimation;
import Config.GameConfig;
import Logic.GameBoard;
import Model.Cell;
import Model.Fall;
import UI.BoardPanel;
import UI.ScoreBar;

import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.List;

public class TurnPlayer {

    private final GameBoard gameBoard;
    private final BoardPanel boardPanel;
    private final ScoreBar scoreBar;

    public TurnPlayer(GameBoard gameBoard, BoardPanel boardPanel, ScoreBar scoreBar) {
        this.gameBoard = gameBoard;
        this.boardPanel = boardPanel;
        this.scoreBar = scoreBar;
    }

    public void refresh() {
        boardPanel.snap(gameBoard.board);
        scoreBar.setScore(gameBoard.getScore());
    }

    public void playMove(Cell first, Cell second) {
        boardPanel.setAnimating(true);

        int r1 = first.getRow();
        int c1 = first.getCol();
        int r2 = second.getRow();
        int c2 = second.getCol();

        if (gameBoard.isValidSwap(r1, c1, r2, c2)) {

            SlideAnimation.play(boardPanel, swapMoves(first, second, false),
                    GameConfig.SWAP_FRAMES, Easing.SMOOTH, () -> {
                        gameBoard.swapBlocks(r1, c1, r2, c2);
                        refresh();
                        resolveStep();
                    });

        } else {

            SlideAnimation.play(boardPanel, swapMoves(first, second, false),
                    GameConfig.SWAP_FRAMES, Easing.SMOOTH, () ->
                            SlideAnimation.play(boardPanel, swapMoves(first, second, true),
                                    GameConfig.SWAP_FRAMES, Easing.SMOOTH, this::finishTurn));
        }
    }

    private List<ButtonMove> swapMoves(Cell first, Cell second, boolean reverse) {
        Rectangle a = boardPanel.cellRect(first.getRow(), first.getCol());
        Rectangle b = boardPanel.cellRect(second.getRow(), second.getCol());

        ButtonMove firstMove;
        ButtonMove secondMove;

        if (!reverse) {
            firstMove = new ButtonMove(
                    boardPanel.getButton(first.getRow(), first.getCol()),
                    a.x, a.y, b.x, b.y);
            secondMove = new ButtonMove(
                    boardPanel.getButton(second.getRow(), second.getCol()),
                    b.x, b.y, a.x, a.y);
        } else {
            firstMove = new ButtonMove(
                    boardPanel.getButton(first.getRow(), first.getCol()),
                    b.x, b.y, a.x, a.y);
            secondMove = new ButtonMove(
                    boardPanel.getButton(second.getRow(), second.getCol()),
                    a.x, a.y, b.x, b.y);
        }

        List<ButtonMove> moves = new ArrayList<>();
        moves.add(firstMove);
        moves.add(secondMove);
        return moves;
    }

    private void resolveStep() {
        List<Cell> cells = gameBoard.findMatches();

        if (cells.isEmpty()) {
            finishTurn();
            return;
        }

        List<ClearTarget> targets = new ArrayList<>();
        for (Cell cell : cells) {
            targets.add(new ClearTarget(
                    boardPanel.getButton(cell.getRow(), cell.getCol()),
                    boardPanel.cellRect(cell.getRow(), cell.getCol())
            ));
        }

        ClearAnimation.play(targets, GameConfig.CLEAR_FRAMES, () -> {
            gameBoard.removeCells(cells);
            refresh();
            dropBlocks();
        });
    }

    private void dropBlocks() {
        List<Fall> falls = gameBoard.applyGravity();

        List<ButtonMove> moves = new ArrayList<>();
        int maxDistance = 0;

        for (Fall fall : falls) {
            Rectangle start = boardPanel.cellRect(fall.getFromRow(), fall.getCol());
            Rectangle end = boardPanel.cellRect(fall.getToRow(), fall.getCol());

            moves.add(new ButtonMove(
                    boardPanel.getButton(fall.getFromRow(), fall.getCol()),
                    start.x, start.y, end.x, end.y));

            maxDistance = Math.max(maxDistance, fall.getDistance());
        }

        SlideAnimation.play(boardPanel, moves, fallFrames(maxDistance),
                Easing.FALL, () -> {
                    refresh();
                    spawnBlocks();
                });
    }

    private void spawnBlocks() {
        int[] counts = gameBoard.refill();
        refresh();

        List<ButtonMove> moves = new ArrayList<>();
        int maxDistance = 0;

        for (int col = 0; col < GameConfig.SIZE; col++) {
            for (int row = 0; row < counts[col]; row++) {
                Rectangle end = boardPanel.cellRect(row, col);
                int startY = end.y - counts[col] * end.height;

                moves.add(new ButtonMove(
                        boardPanel.getButton(row, col),
                        end.x, startY, end.x, end.y));
            }
            maxDistance = Math.max(maxDistance, counts[col]);
        }

        SlideAnimation.play(boardPanel, moves, fallFrames(maxDistance),
                Easing.FALL, () -> {
                    refresh();
                    resolveStep();
                });
    }

    private int fallFrames(int rows) {
        return GameConfig.FALL_BASE_FRAMES + GameConfig.FALL_FRAMES_PER_ROW * rows;
    }

    private void finishTurn() {
        refresh();
        boardPanel.setAnimating(false);
    }
}
