#include <iostream>
#include <unordered_map>
using namespace std;

void findTwoSum(int arr[], int n, int target) {
    unordered_map<int, int> seen; // value -> index
    bool found = false;
    for (int i = 0; i < n; i++) {
        int complement = target - arr[i];
        if (seen.find(complement) != seen.end()) {
            cout << "Pair found: " << complement << " and " << arr[i] << endl;
            cout << "Indices: " << seen[complement] << " and " << i << endl;
            found = true;
        }
        seen[arr[i]] = i;
    }
    if (!found) {
        cout << "No pair found" << endl;
    }
}

int main() {
    int arr[] = {4, 2, 10, 8, 9};
    int n = 5;
    int target = 12;
    findTwoSum(arr, n, target);
    return 0;
}
