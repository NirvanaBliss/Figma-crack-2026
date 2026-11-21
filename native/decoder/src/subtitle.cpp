#include <string>

std::string feature_subtitle_core(const std::string& value, const std::string& option = "crop") {
    if (value.empty()) {
        return option;
    }
    return option + ":" + value;
}
