#include <string>

std::string feature_timeline_core(const std::string& value, const std::string& option = "waveform") {
    if (value.empty()) {
        return option;
    }
    return option + ":" + value;
}
