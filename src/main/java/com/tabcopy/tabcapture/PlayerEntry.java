package com.tabcopy.tabcapture;

public class PlayerEntry {
    private final String name;
    private final int ping;
    private final String gameMode;

    public PlayerEntry(String name, int ping, String gameMode) {
        this.name = name;
        this.ping = ping;
        this.gameMode = gameMode;
    }

    public String getName() {
        return name;
    }

    public int getPing() {
        return ping;
    }

    public String getGameMode() {
        return gameMode;
    }
}
