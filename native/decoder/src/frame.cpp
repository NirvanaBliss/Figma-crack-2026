#include <string>

std::string feature_frame_core(const std::string& value, const std::string& option = "stream") {
    if (value.empty()) {
        return option;
    }
    return option + ":" + value;
}
