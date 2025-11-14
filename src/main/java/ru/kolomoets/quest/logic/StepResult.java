package ru.kolomoets.quest.logic;

import ru.kolomoets.quest.model.Outcome;

public class StepResult {
    private final Outcome outcome;
    private final String nextId;

    public StepResult(Outcome outcome, String nextId) {
        this.outcome = outcome;
        this.nextId = nextId;
    }

    public Outcome getOutcome() { return outcome; }
    public String getNextId() { return nextId; }
}