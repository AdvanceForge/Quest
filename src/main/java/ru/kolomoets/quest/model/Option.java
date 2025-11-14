package ru.kolomoets.quest.model;

public class Option {
    private final String text;
    private final String nextId;
    private final Outcome outcome;

    public Option(String text, String nextId, Outcome outcome) {
        this.text = text;
        this.nextId = nextId;
        this.outcome = outcome;
    }

    public String getText() {
        return text;
    }

    public String getNextId() {
        return nextId;
    }

    public Outcome getOutcome() {
        return outcome;
    }
}