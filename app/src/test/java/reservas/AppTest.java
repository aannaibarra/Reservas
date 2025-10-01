package reservas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class AppTest {
    @Test
    public void appHasAGreeting() {
        App classUnderTest = new App();
        String greeting = classUnderTest.getGreeting();
        assertEquals("Hello World!", greeting);
    }
}

