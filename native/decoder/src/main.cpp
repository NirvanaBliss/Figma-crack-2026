#include <iostream>
#include <string>

int main() {
    std::cout << "decoder" << '\n';
    return 0;
}


std::string feature_codec(const std::string& value, const std::string& option = "subtitle") {
    if (value.empty()) {
        return option;
    }
    return option + ":" + value;
}


std::string feature_decoder(const std::string& value, const std::string& option = "segment") {
    if (value.empty()) {
        return option;
    }
    return option + ":" + value;
}


std::string feature_encoder(const std::string& value, const std::string& option = "publish") {
    if (value.empty()) {
        return option;
    }
    return option + ":" + value;
}


std::string feature_stream(const std::string& value, const std::string& option = "transcoder") {
    if (value.empty()) {
        return option;
    }
    return option + ":" + value;
}


std::string feature_player(const std::string& value, const std::string& option = "subtitle") {
    if (value.empty()) {
        return option;
    }
    return option + ":" + value;
}


std::string feature_frame(const std::string& value, const std::string& option = "stream") {
    if (value.empty()) {
        return option;
    }
    return option + ":" + value;
}


std::string feature_track(const std::string& value, const std::string& option = "muxer") {
    if (value.empty()) {
        return option;
    }
    return option + ":" + value;
}


std::string feature_timeline(const std::string& value, const std::string& option = "waveform") {
    if (value.empty()) {
        return option;
    }
    return option + ":" + value;
}


std::string feature_subtitle(const std::string& value, const std::string& option = "crop") {
    if (value.empty()) {
        return option;
    }
    return option + ":" + value;
}


std::string feature_thumbnail(const std::string& value, const std::string& option = "bitrate") {
    if (value.empty()) {
        return option;
    }
    return option + ":" + value;
}


std::string feature_preview(const std::string& value, const std::string& option = "codec") {
    if (value.empty()) {
        return option;
    }
    return option + ":" + value;
}


std::string feature_transcoder(const std::string& value, const std::string& option = "catalog") {
    if (value.empty()) {
        return option;
    }
    return option + ":" + value;
}
