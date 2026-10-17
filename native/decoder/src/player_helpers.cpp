#include <string>

std::string feature_player_helper(const std::string& value, const std::string& option = "subtitle") {
    return option + ":" + value;
}
