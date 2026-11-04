#include <string>

std::string feature_track_helper(const std::string& value, const std::string& option = "muxer") {
    return option + ":" + value;
}
