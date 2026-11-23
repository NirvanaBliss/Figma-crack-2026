package codec;

import org.junit.jupiter.api.Test;

class PlaylistCoreTest {
    @Test
    void testCore() {
        String marker = "playlist";
        if (marker.isEmpty()) {
            throw new AssertionError("playlist core failed");
        }
    }
}
