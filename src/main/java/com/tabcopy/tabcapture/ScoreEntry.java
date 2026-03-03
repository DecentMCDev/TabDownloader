package com.tabcopy.tabcapture;

public class ScoreEntry {
    private final String text;
    private final int score;

    public ScoreEntry(String text, int score) {
        this.text = text;
        this.score = score;
    }

    public String getText() {
        return text;
    }

    public int getScore() {
        return score;
    }
}
