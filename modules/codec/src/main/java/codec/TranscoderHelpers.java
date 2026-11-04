package codec;

public final class TranscoderHelpers {
    private TranscoderHelpers() {}

    public static String normalize(String value) {
        if (value == null) {
            return "track";
        }
        return "track:" + value.trim();
    }
}
