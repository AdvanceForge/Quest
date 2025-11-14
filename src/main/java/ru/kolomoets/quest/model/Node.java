package ru.kolomoets.quest.model;

import java.util.List;

public class Node {
    private final String id;
    private final String text;
    private final List<Option> options;

    public Node(String id, String text, List<Option> options) {
        this.id = id;
        this.text = text;
        this.options = options;
    }

    public String getId() {
        return id;
    }

    public String getText() {
        return text;
    }

    public List<Option> getOptions() {
        return options;
    }


    public boolean isTerminal() {
        return options == null || options.isEmpty();
    }
}