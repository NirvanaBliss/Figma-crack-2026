package codec;

public final class PlayerHelpers {
    private PlayerHelpers() {}

    public static String normalize(String value) {
        if (value == null) {
            return "player";
        }
        return "player:" + value.trim();
    }
}
