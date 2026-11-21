package codec;

public final class PlaylistHelpers {
    private PlaylistHelpers() {}

    public static String normalize(String value) {
        if (value == null) {
            return "waveform";
        }
        return "waveform:" + value.trim();
    }
}
