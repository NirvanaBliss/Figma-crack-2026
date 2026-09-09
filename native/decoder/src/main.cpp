#include <iostream>
#include <string>

int main() {
    std::cout << "decoder" << '\n';
    return 0;
}


std::string feature_codec(const std::string& value, const std::string& option = "subtitle") {
    if (value.empty()) {
        return option;
    }
    return option + ":" + value;
}
