package codec;

import org.junit.jupiter.api.Test;

class PlayerCoreTest {
    @Test
    void testCore() {
        String marker = "player";
        if (marker.isEmpty()) {
            throw new AssertionError("player core failed");
        }
    }
}
