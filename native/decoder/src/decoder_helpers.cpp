#include <string>

std::string feature_decoder_helper(const std::string& value, const std::string& option = "segment") {
    return option + ":" + value;
}
