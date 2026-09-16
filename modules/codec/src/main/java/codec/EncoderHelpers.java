package codec;

public final class EncoderHelpers {
    private EncoderHelpers() {}

    public static String normalize(String value) {
        if (value == null) {
            return "preview";
        }
        return "preview:" + value.trim();
    }
}
