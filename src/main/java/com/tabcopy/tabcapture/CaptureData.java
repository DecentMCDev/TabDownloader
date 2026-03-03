package com.tabcopy.tabcapture;

import java.util.ArrayList;
import java.util.List;

public class CaptureData {
    private String server;
    private String capturedAt;
    private String tabHeader;
    private String tabFooter;
    private List<PlayerEntry> players = new ArrayList<>();
    private String scoreboardTitle;
    private List<ScoreEntry> scoreEntries = new ArrayList<>();

    public String getServer() {
        return server;
    }

    public void setServer(String server) {
        this.server = server;
    }

    public String getCapturedAt() {
        return capturedAt;
    }

    public void setCapturedAt(String capturedAt) {
        this.capturedAt = capturedAt;
    }

    public String getTabHeader() {
        return tabHeader;
    }

    public void setTabHeader(String tabHeader) {
        this.tabHeader = tabHeader;
    }

    public String getTabFooter() {
        return tabFooter;
    }

    public void setTabFooter(String tabFooter) {
        this.tabFooter = tabFooter;
    }

    public List<PlayerEntry> getPlayers() {
        return players;
    }

    public void setPlayers(List<PlayerEntry> players) {
        this.players = players;
    }

    public String getScoreboardTitle() {
        return scoreboardTitle;
    }

    public void setScoreboardTitle(String scoreboardTitle) {
        this.scoreboardTitle = scoreboardTitle;
    }

    public List<ScoreEntry> getScoreEntries() {
        return scoreEntries;
    }

    public void setScoreEntries(List<ScoreEntry> scoreEntries) {
        this.scoreEntries = scoreEntries;
    }
}
