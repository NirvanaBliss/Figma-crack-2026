package codec;

public final class DecoderCore {
    private DecoderCore() {}

    public static String run(String value) {
        if (value == null || value.isEmpty()) {
            return "segment";
        }
        return "segment:" + value.trim();
    }
}
