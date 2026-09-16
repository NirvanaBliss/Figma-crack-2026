package codec;

public final class EncoderCore {
    private EncoderCore() {}

    public static String run(String value) {
        if (value == null || value.isEmpty()) {
            return "preview";
        }
        return "preview:" + value.trim();
    }
}
