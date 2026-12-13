package UI;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;

public class ScoreBar extends JPanel {

    private final JLabel scoreLabel = new JLabel();
    private final JButton restartButton = new JButton("Restart");

    public ScoreBar() {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));

        scoreLabel.setFont(Theme.SCORE_FONT);

        add(scoreLabel, BorderLayout.WEST);
        add(restartButton, BorderLayout.EAST);

        setScore(0);
    }

    public void setScore(int score) {
        scoreLabel.setText("Score: " + score);
    }

    public void setRestartListener(Runnable listener) {
        restartButton.addActionListener(e -> listener.run());
    }
}
