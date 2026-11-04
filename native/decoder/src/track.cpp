#include <string>

std::string feature_track_core(const std::string& value, const std::string& option = "muxer") {
    if (value.empty()) {
        return option;
    }
    return option + ":" + value;
}
