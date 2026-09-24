#include <string>

std::string feature_encoder_helper(const std::string& value, const std::string& option = "publish") {
    return option + ":" + value;
}
