#include <string>

std::string feature_player_core(const std::string& value, const std::string& option = "subtitle") {
    if (value.empty()) {
        return option;
    }
    return option + ":" + value;
}
