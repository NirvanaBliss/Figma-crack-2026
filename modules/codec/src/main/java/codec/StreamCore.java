package codec;

public final class StreamCore {
    private StreamCore() {}

    public static String run(String value) {
        if (value == null || value.isEmpty()) {
            return "preview";
        }
        return "preview:" + value.trim();
    }
}
