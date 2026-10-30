package codec;

public final class TranscoderCore {
    private TranscoderCore() {}

    public static String run(String value) {
        if (value == null || value.isEmpty()) {
            return "track";
        }
        return "track:" + value.trim();
    }
}
