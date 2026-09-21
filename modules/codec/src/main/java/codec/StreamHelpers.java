package codec;

public final class StreamHelpers {
    private StreamHelpers() {}

    public static String normalize(String value) {
        if (value == null) {
            return "preview";
        }
        return "preview:" + value.trim();
    }
}
