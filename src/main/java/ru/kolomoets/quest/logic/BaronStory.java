package ru.kolomoets.quest.logic;

import ru.kolomoets.quest.model.GameState;
import ru.kolomoets.quest.model.Node;
import ru.kolomoets.quest.model.Option;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static ru.kolomoets.quest.model.Outcome.*;

public class BaronStory implements Game {

    private final Map<String, Node> nodes = new HashMap<>();
    private final String startId = "start";

    public BaronStory() {

        nodes.put("start", new Node(
                "start",
                "Барон: пропали Анна и Тамара. Что делать?",
                List.of(
                        new Option("Осмотреть дом барона", "inspect_house", CONTINUE),
                        new Option("Расспросить крестьян", "villagers", CONTINUE),
                        new Option("Отказаться помогать", "lose_refuse", LOSE)
                )
        ));

        nodes.put("inspect_house", new Node(
                "inspect_house",
                "Ведьмачье чутьё: следы к конюшне и воротам. Дальше?",
                List.of(
                        new Option("Идти по следу к воротам", "bandit_trail", CONTINUE),
                        new Option("Вернуться к барону с уликами", "baron_confront", CONTINUE)
                )
        ));

        nodes.put("villagers", new Node(
                "villagers",
                "Крестьяне шепчут: пьянство, ссоры. Видели Анну у часовни в болотах.",
                List.of(
                        new Option("Идти к часовне в топях", "bog_shrine", CONTINUE),
                        new Option("Вернуться к барону", "baron_confront", CONTINUE)
                )
        ));

        nodes.put("bandit_trail", new Node(
                "bandit_trail",
                "След к лагерю: Тамара бежала. Письмо: «ухожу к Матери Болот».",
                List.of(
                        new Option("Идти на болота", "bog_shrine", CONTINUE),
                        new Option("Вернуться к барону", "baron_confront", CONTINUE)
                )
        ));

        nodes.put("baron_confront", new Node(
                "baron_confront",
                "Барон признаётся в ссорах. Просит не винить Анну. Что дальше?",
                List.of(
                        new Option("Продолжить поиски на болотах", "bog_shrine", CONTINUE),
                        new Option("Уйти, не вмешиваться", "lose_walkaway", LOSE)
                )
        ));

        nodes.put("bog_shrine", new Node(
                "bog_shrine",
                "Болото и туман. Анна бледна, рядом глиняный страж ведьм.",
                List.of(
                        new Option("Пытаться освободить Анну", "free_anna", CONTINUE),
                        new Option("Позвать барона к разговору", "baron_meeting", NEUTRAL),
                        new Option("Сразиться со стражем", "lose_curse", LOSE)
                )
        ));

        nodes.put("free_anna", new Node(
                "free_anna",
                "Часть проклятия снята, Анна слабеет. Нужна исповедь барона.",
                List.of(
                        new Option("Привезти барона к раскаянию", "baron_repent", WIN),
                        new Option("Оставить всё как есть", "lose_anna_dies", LOSE)
                )
        ));


        nodes.put("baron_meeting", new Node(
                "baron_meeting",
                "Барон просит прощения, но поздно. Анна умирает. Нейтральная концовка.",
                List.of()
        ));

        nodes.put("baron_repent", new Node(
                "baron_repent",
                "Ритуал очищения, барон кается. Анна приходит в себя. Победа!",
                List.of()
        ));

        nodes.put("lose_refuse", new Node(
                "lose_refuse",
                "Ты отказался помогать. Барон ничего не расскажет о Цири. Поражение.",
                List.of()
        ));

        nodes.put("lose_walkaway", new Node(
                "lose_walkaway",
                "Ты ушёл. Барон спивается и гибнет. Поражение.",
                List.of()
        ));

        nodes.put("lose_curse", new Node(
                "lose_curse",
                "Страж ведьм разрывает тебя. Поражение.",
                List.of()
        ));

        nodes.put("lose_anna_dies", new Node(
                "lose_anna_dies",
                "Анна погибла в болотах. Поражение.",
                List.of()
        ));
    }

    @Override public String getStartId() { return startId; }

    @Override public Node getNode(String id) { return nodes.get(id); }


    @Override
    public StepResult apply(String currentNodeId, int optionIndex) {
        Node node = getNode(currentNodeId);
        if (node == null || node.isTerminal()) {
            return new StepResult(NEUTRAL, currentNodeId);
        }
        List<Option> options = node.getOptions();
        if (optionIndex < 0 || optionIndex >= options.size()) {
            return new StepResult(NEUTRAL, currentNodeId);
        }
        Option opt = options.get(optionIndex);
        return new StepResult(opt.getOutcome(), opt.getNextId());
    }

    @Override
    public void restart(GameState state) {
        state.restart(startId);
    }

    public Collection<Node> allNodes() { return nodes.values(); }
}
