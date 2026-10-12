#include <string>

std::string feature_stream_helper(const std::string& value, const std::string& option = "transcoder") {
    return option + ":" + value;
}
