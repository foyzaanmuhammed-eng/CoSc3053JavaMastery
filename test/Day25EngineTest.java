
import edu.haramaya.cosc3053.day25.Day25Engine;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Day25EngineTest {

    @Test
    void welcomeMessageShouldBeCorrect() {

        String expected = "Welcome to JavaFX - Day 25!";

        String actual = Day25Engine.WELCOME_MESSAGE;

        assertEquals(expected, actual);
    }
}

