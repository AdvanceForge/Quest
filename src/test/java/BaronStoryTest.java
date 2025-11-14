import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.kolomoets.quest.logic.BaronStory;
import ru.kolomoets.quest.logic.StepResult;
import ru.kolomoets.quest.model.Node;
import ru.kolomoets.quest.model.Outcome;

import static org.junit.jupiter.api.Assertions.*;

class BaronStoryTest {

    private BaronStory story;

    @BeforeEach
    void init() {
        story = new BaronStory();
    }

    @Test
    void testStartNodeTransit() {

        String startId = story.getStartId();
        Node startNode = story.getNode(startId);

        assertEquals("start", startId);
        assertNotNull(startNode);

        StepResult result = story.apply(startId, 0);
        assertEquals("inspect_house", result.getNextId());
        assertEquals(Outcome.CONTINUE, result.getOutcome());
    }

    @Test
    void testLoseOutcomeFromStart() {
        StepResult result = story.apply("start", 2);
        assertEquals("lose_refuse", result.getNextId());
        assertEquals(Outcome.LOSE, result.getOutcome());
    }

    @Test
    void testWinOutcome() {
        StepResult result = story.apply("free_anna", 0);
        assertEquals("baron_repent", result.getNextId());
        assertEquals(Outcome.WIN, result.getOutcome());
    }
}
