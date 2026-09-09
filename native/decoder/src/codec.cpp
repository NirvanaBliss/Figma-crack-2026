#include <string>

std::string feature_codec_core(const std::string& value, const std::string& option = "subtitle") {
    if (value.empty()) {
        return option;
    }
    return option + ":" + value;
}
