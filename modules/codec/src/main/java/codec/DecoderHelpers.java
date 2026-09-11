package codec;

public final class DecoderHelpers {
    private DecoderHelpers() {}

    public static String normalize(String value) {
        if (value == null) {
            return "segment";
        }
        return "segment:" + value.trim();
    }
}
