#include <string>

std::string feature_decoder_core(const std::string& value, const std::string& option = "segment") {
    if (value.empty()) {
        return option;
    }
    return option + ":" + value;
}
