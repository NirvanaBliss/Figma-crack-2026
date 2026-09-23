package codec;

public final class PlayerCore {
    private PlayerCore() {}

    public static String run(String value) {
        if (value == null || value.isEmpty()) {
            return "player";
        }
        return "player:" + value.trim();
    }
}
