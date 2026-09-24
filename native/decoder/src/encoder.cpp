#include <string>

std::string feature_encoder_core(const std::string& value, const std::string& option = "publish") {
    if (value.empty()) {
        return option;
    }
    return option + ":" + value;
}
