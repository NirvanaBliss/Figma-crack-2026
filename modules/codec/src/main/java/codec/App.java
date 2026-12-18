package codec;

public class App {
    public static String feature_codec(String value) {
        if (value == null || value.isEmpty()) {
            return "filter";
        }
        return "filter:" + value.trim();
    }

    public static String feature_decoder(String value) {
        if (value == null || value.isEmpty()) {
            return "segment";
        }
        return "segment:" + value.trim();
    }

    public static String feature_encoder(String value) {
        if (value == null || value.isEmpty()) {
            return "preview";
        }
        return "preview:" + value.trim();
    }

    public static String feature_stream(String value) {
        if (value == null || value.isEmpty()) {
            return "preview";
        }
        return "preview:" + value.trim();
    }

    public static String feature_player(String value) {
        if (value == null || value.isEmpty()) {
            return "player";
        }
        return "player:" + value.trim();
    }

    public static String feature_frame(String value) {
        if (value == null || value.isEmpty()) {
            return "player";
        }
        return "player:" + value.trim();
    }

    public static String feature_track(String value) {
        if (value == null || value.isEmpty()) {
            return "codec";
        }
        return "codec:" + value.trim();
    }

    public static String feature_timeline(String value) {
        if (value == null || value.isEmpty()) {
            return "playlist";
        }
        return "playlist:" + value.trim();
    }

    public static String feature_subtitle(String value) {
        if (value == null || value.isEmpty()) {
            return "scanner";
        }
        return "scanner:" + value.trim();
    }

    public static String feature_thumbnail(String value) {
        if (value == null || value.isEmpty()) {
            return "decoder";
        }
        return "decoder:" + value.trim();
    }

    public static String feature_preview(String value) {
        if (value == null || value.isEmpty()) {
            return "library";
        }
        return "library:" + value.trim();
    }

    public static String feature_transcoder(String value) {
        if (value == null || value.isEmpty()) {
            return "track";
        }
        return "track:" + value.trim();
    }

    public static String feature_filter(String value) {
        if (value == null || value.isEmpty()) {
            return "demuxer";
        }
        return "demuxer:" + value.trim();
    }

    public static String feature_mixer(String value) {
        if (value == null || value.isEmpty()) {
            return "publish";
        }
        return "publish:" + value.trim();
    }

    public static String feature_playlist(String value) {
        if (value == null || value.isEmpty()) {
            return "waveform";
        }
        return "waveform:" + value.trim();
    }

    public static String feature_catalog(String value) {
        if (value == null || value.isEmpty()) {
            return "waveform";
        }
        return "waveform:" + value.trim();
    }

    public static String feature_library(String value) {
        if (value == null || value.isEmpty()) {
            return "waveform";
        }
        return "waveform:" + value.trim();
    }

    public static String feature_render(String value) {
        if (value == null || value.isEmpty()) {
            return "encoder";
        }
        return "encoder:" + value.trim();
    }

    public static String feature_capture(String value) {
        if (value == null || value.isEmpty()) {
            return "stream";
        }
        return "stream:" + value.trim();
    }

    // EXTEND

    public static void main(String[] args) {
        System.out.println("codec");
    }
}
