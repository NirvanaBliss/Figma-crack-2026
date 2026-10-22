package codec;

public final class PreviewHelpers {
    private PreviewHelpers() {}

    public static String normalize(String value) {
        if (value == null) {
            return "library";
        }
        return "library:" + value.trim();
    }
}
