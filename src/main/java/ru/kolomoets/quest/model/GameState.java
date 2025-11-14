package ru.kolomoets.quest.model;

public class GameState {
    private String currentNodeId;
    private String playerName;

    private int gamesPlayed;
    private int wins;
    private int losses;
    private int neutrals;

    public GameState(String startNodeId, String playerName) {
        this.currentNodeId = startNodeId;
        this.playerName = playerName == null ? "Гость" : playerName;
    }

    public String getCurrentNodeId() {
        return currentNodeId;
    }

    public void setCurrentNodeId(String id) {
        this.currentNodeId = id;
    }

    public String getPlayerName() {
        return playerName;
    }

    public int getGamesPlayed() {
        return gamesPlayed;
    }

    public int getWins() {
        return wins;
    }

    public int getLosses() {
        return losses;
    }

    public int getNeutrals() {
        return neutrals;
    }

    public void incWin() {
        wins++;
        gamesPlayed++;
    }

    public void incLose() {
        losses++;
        gamesPlayed++;
    }

    public void incNeutral() {
        neutrals++;
        gamesPlayed++;
    }

    public void restart(String startNodeId) {
        this.currentNodeId = startNodeId;
    }
}
