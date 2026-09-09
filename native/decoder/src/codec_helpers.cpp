#include <string>

std::string feature_codec_helper(const std::string& value, const std::string& option = "subtitle") {
    return option + ":" + value;
}
