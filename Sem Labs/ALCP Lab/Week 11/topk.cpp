#include <iostream>
#include <unordered_map>
#include <queue>
#include <vector>
using namespace std;

vector<int> topk(int arr[], int n, int k){
    unordered_map<int, int>freq;
    for(int i=0; i<n; i++){
        freq[arr[i]]++;
    }
    priority_queue<pair<int, int>, vector<pair<int, int>>, greater<pair<int, int>>>m;
    for(auto&entry: freq){
        m.push({entry.second, entry.first});
        if(m.size()>k){
            m.pop();
        }
    }
    vector<int>res;
    while(!m.empty()){
        res.push_back(m.top().second);
        m.pop();
    }
    return res;
}

int main() {
 int arr[] = {9, 9, 1, 9, 0, 1, 1, 2, 3, 0, 1, 1, 9};
 int n = 13, k = 3;
 vector<int> result = topk(arr, n, k);
 cout << "Top " << k << " Frequent Elements: ";
 for (int x : result)
 cout << x << " ";
 cout << endl;
 return 0;
}