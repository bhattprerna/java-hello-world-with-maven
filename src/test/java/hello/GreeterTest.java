package hello;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class GreeterTest {

    @Test
    void testSayHello() {
        Greeter greeter = new Greeter();
        assertEquals("Testing Jacoco", greeter.sayHello());
    }
}