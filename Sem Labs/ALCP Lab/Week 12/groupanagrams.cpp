#include <iostream>
#include <unordered_map>
#include <vector>
#include <algorithm>
#include <sstream>

using namespace std;

void groupAnagrams(vector<string>& words) {
    unordered_map<string, vector<string>> groups;
    for (int i = 0; i < words.size(); i++) {
        string key = words[i];
        sort(key.begin(), key.end()); // e.g. "eat" -> "aet"
        groups[key].push_back(words[i]);
    }
    int groupNum = 1;
    for (auto& g : groups) {
        cout << "Group " << groupNum << ": ";
        for (string word : g.second) cout << word << " ";
        cout << endl;
        groupNum++;
    }
}

int main() {
    // Test Case 1: Standard example
    cout << "--- Test Case 1 ---" << endl;
    vector<string> test1 = {"eat", "tea", "tan", "ate", "nat", "bat"};
    groupAnagrams(test1);

    // Test Case 2: Single word or no anagrams
    cout << "\n--- Test Case 2 ---" << endl;
    vector<string> test2 = {"hello", "world", "olleh"};
    groupAnagrams(test2);

    // Test Case 3: Empty vector
    cout << "\n--- Test Case 3 ---" << endl;
    vector<string> test3 = {"hello"};
    groupAnagrams(test3);

    
    return 0;
}
