package Proxy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CatProxyTest {
    private static CatProxy catProxy;

    @BeforeEach
    void setUp() {
        catProxy = new CatProxy("cat", new CatGetter());
    }

    @Test
    void correctPasswordTest() {
        assertEquals("""
                         /\\_/\\
                        ( o.o )
                         > ^ <""",
                catProxy.getCat("cat"));
    }

    @Test
    void incorrectPasswordTest() {
        assertEquals("Wrong password!", catProxy.getCat("dog"));
    }
}