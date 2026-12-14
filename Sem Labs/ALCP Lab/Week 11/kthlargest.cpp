#include <iostream>
#include <queue>
#include <vector>

using namespace std;

int findkthLargest(int arr[], int n, int k){
    priority_queue<int, vector<int>, greater<int>>m;
    for(int i=0; i<k; i++){
        m.push(arr[i]);
    }
    for(int i=k; i<n; i++){
        if(arr[i]>m.top()){
            m.pop();
            m.push(arr[i]);
        }
    }
    return m.top();
}

int main() {
    int n, k;

    // 1. Get dynamic sizes from the user
    cout << "Enter the total number of elements (n): ";
    if (!(cin >> n) || n <= 0) {
        cout << "Invalid array size." << endl;
        return 1;
    }

    cout << "Enter the value of k (kth largest): ";
    if (!(cin >> k) || k <= 0 || k > n) {
        cout << "Invalid value for k. It must be between 1 and " << n << "." << endl;
        return 1;
    }

    // 2. Dynamically allocate the array
    int* arr = new int[n];

    // 3. Populate the array dynamically
    cout << "Enter " << n << " integers:" << endl;
    for (int i = 0; i < n; i++) {
        cin >> arr[i];
    }

    // 4. Execute your function
    int result = findkthLargest(arr, n, k);

    // 5. Output the result
    cout << "\nThe " << k << "th largest element is: " << result << endl;

    // 6. Free the dynamically allocated memory to prevent memory leaks
    delete[] arr;

    return 0;
}
