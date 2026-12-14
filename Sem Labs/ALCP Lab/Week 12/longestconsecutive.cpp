#include <iostream>
#include <unordered_set>
using namespace std;
int longestConsecutive(int arr[], int n) {
 unordered_set<int> numSet;
 for (int i = 0; i < n; i++)
 numSet.insert(arr[i]);
 int longest = 0;
 for (int num : numSet) {
 // Only start counting from the beginning of a sequence
 if (numSet.find(num - 1) == numSet.end()) {
 int currentNum = num;
 int count = 1;
 while (numSet.find(currentNum + 1) != numSet.end()) {
 currentNum = currentNum + 1;
 count = count + 1;
 }
 if (count > longest)
 longest = count;
 }
 }
 return longest;
}
int main() {
 int arr[] = {4, 9};
 int n = 2;
 cout << "Longest Consecutive Sequence Length = "
 << longestConsecutive(arr, n) << endl;
 return 0;
}