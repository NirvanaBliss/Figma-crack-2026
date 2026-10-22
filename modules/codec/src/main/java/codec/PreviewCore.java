package codec;

public final class PreviewCore {
    private PreviewCore() {}

    public static String run(String value) {
        if (value == null || value.isEmpty()) {
            return "library";
        }
        return "library:" + value.trim();
    }
}
