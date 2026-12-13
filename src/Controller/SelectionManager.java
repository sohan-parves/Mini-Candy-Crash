package Controller;

import Model.Cell;
import UI.BoardPanel;

public class SelectionManager {

    private final BoardPanel boardPanel;
    private Cell selected;

    public SelectionManager(BoardPanel boardPanel) {
        this.boardPanel = boardPanel;
    }

    public boolean hasSelection() {
        return selected != null;
    }

    public Cell getSelected() {
        return selected;
    }

    public void select(Cell cell) {
        selected = cell;
        boardPanel.setSelected(cell.getRow(), cell.getCol(), true);
    }

    public void clear() {
        if (selected != null) {
            boardPanel.setSelected(selected.getRow(), selected.getCol(), false);
        }
        selected = null;
    }
}
