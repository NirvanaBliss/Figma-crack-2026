#include <string>

std::string feature_stream_core(const std::string& value, const std::string& option = "transcoder") {
    if (value.empty()) {
        return option;
    }
    return option + ":" + value;
}
