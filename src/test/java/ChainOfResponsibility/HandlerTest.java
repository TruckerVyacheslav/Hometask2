package ChainOfResponsibility;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class HandlerTest {
    private static BaseHandler handler;

    @BeforeAll
    public static void setupHandler() {
        handler = new GuestHandler();
        handler.setNext(new AdminHandler());
    }

    @Test
    public void testGuest() {
        assertEquals("Hello Guest!", handler.handle(User.GUEST));
    }

    @Test
    public void testAdmin() {
        assertEquals("Hello Admin!", handler.handle(User.ADMIN));
    }
}
