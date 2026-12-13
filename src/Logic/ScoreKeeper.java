package Logic;

public class ScoreKeeper {

    private int score = 0;

    public void add(int points) {
        score += points;
    }

    public void reset() {
        score = 0;
    }

    public int get() {
        return score;
    }
}
