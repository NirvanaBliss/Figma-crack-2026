package codec;

public final class CodecCore {
    private CodecCore() {}

    public static String run(String value) {
        if (value == null || value.isEmpty()) {
            return "filter";
        }
        return "filter:" + value.trim();
    }
}
