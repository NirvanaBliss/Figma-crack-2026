#include <string>

std::string feature_timeline_helper(const std::string& value, const std::string& option = "waveform") {
    return option + ":" + value;
}
