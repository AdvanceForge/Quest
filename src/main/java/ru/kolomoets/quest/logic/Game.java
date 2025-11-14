package ru.kolomoets.quest.logic;

import ru.kolomoets.quest.model.GameState;
import ru.kolomoets.quest.model.Node;

public interface Game {
    String getStartId();

    Node getNode(String id);

    StepResult apply(String currentNodeId, int optionIndex);

    void restart(GameState state);
}
