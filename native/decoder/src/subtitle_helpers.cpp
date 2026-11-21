#include <string>

std::string feature_subtitle_helper(const std::string& value, const std::string& option = "crop") {
    return option + ":" + value;
}
