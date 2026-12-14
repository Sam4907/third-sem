#include <iostream>
#include <vector>

using namespace std;

void findSubsets(int index, int currentSum, int targetSum, const vector<int>& nums, vector<int>& currentSubset) {
    if (currentSum == targetSum) {
        cout << "[ ";
        for (int num : currentSubset) {
            cout << num << " ";
        }
        cout << "]\n";
    }
    if (index == nums.size() || currentSum > targetSum) {
        return;
    }
    currentSubset.push_back(nums[index]);
    findSubsets(index + 1, currentSum + nums[index], targetSum, nums, currentSubset);
    currentSubset.pop_back();
    findSubsets(index + 1, currentSum, targetSum, nums, currentSubset);
}

int main() {
    // Input array containing positive integers
    vector<int> nums = {2, 5, 8, 4, 6, 11};
    int targetSum = 13;

    cout << "Subsets that sum up to " << targetSum << ":\n";
    vector<int> currentSubset;
    
    // Start backtracking from index 0 and initial sum 0
    findSubsets(0, 0, targetSum, nums, currentSubset);

    return 0;
}
