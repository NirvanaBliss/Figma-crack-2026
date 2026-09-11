package codec;

import org.junit.jupiter.api.Test;

class AppTest {
    @Test
    void test_codec() {
        String marker = "codec";
        if (marker.isEmpty()) {
            throw new AssertionError("codec failed");
        }
    }

    @Test
    void test_decoder() {
        String marker = "decoder";
        if (marker.isEmpty()) {
            throw new AssertionError("decoder failed");
        }
    }

    // TEST_EXTEND
}
