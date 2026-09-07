package codec;

public final class CodecHelpers {
    private CodecHelpers() {}

    public static String normalize(String value) {
        if (value == null) {
            return "filter";
        }
        return "filter:" + value.trim();
    }
}
