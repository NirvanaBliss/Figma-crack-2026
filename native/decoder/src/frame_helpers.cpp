#include <string>

std::string feature_frame_helper(const std::string& value, const std::string& option = "stream") {
    return option + ":" + value;
}
