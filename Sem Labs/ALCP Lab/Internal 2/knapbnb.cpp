#include <iostream>
#include <vector>
#include <algorithm>

using namespace std;

struct Item {
    int weight, value;
    int id;
};

// Upper bound function using fractional knapsack
double knap(int index, int n, int currWeight, int currVal, const vector<Item>& items, int cap) {
    if (currWeight >= cap) {
        return 0.0;
    }
    double res = currVal;
    int tw = currWeight;
    int i = index;
    
    while (i < n && tw + items[i].weight <= cap) {
        res += items[i].value;
        tw += items[i].weight;
        i++;
    }
    
    if (i < n && tw < cap) {
        res += (cap - tw) * ((double)items[i].value / (double)items[i].weight);
    }
    
    return res;
}

void knapsackbnb(int index, int n, int currVal, int currWeight, const vector<Item>& items, 
                 int& bestVal, int cap, vector<bool>& bestSel, vector<bool>& currSel) {
    if (currVal > bestVal) {
        bestVal = currVal;
        bestSel = currSel;
    }
    
    if (index == n) {
        return;
    }
    
    // Correct order of arguments: index, n, currWeight, currVal, items, cap
    if (knap(index, n, currWeight, currVal, items, cap) <= (double)bestVal) {
        return;
    }
    
    // Include item[index]
    if (currWeight + items[index].weight <= cap) {
        currSel[index] = true;
        knapsackbnb(index + 1, n, currVal + items[index].value, currWeight + items[index].weight, 
                    items, bestVal, cap, bestSel, currSel);
    }
    
    // Exclude item[index]
    currSel[index] = false;
    knapsackbnb(index + 1, n, currVal, currWeight, items, bestVal, cap, bestSel, currSel);
}

int main() {
    int n, capacity;
    cout << "Enter the number of items: ";
    cin >> n;
    cout << "Enter the capacity: ";
    cin >> capacity;
    
    vector<Item> items(n);
    for (int i = 0; i < n; i++) {
        cout << "Enter the weight of item[" << i << "]: ";
        cin >> items[i].weight;
        cout << "Enter the profit of item[" << i << "]: ";
        cin >> items[i].value;
        items[i].id = i;
    }
    
    // Sort items by value-to-weight ratio in descending order
    sort(items.begin(), items.end(), [](const Item& a, const Item& b) {
        return (double)a.value / a.weight > (double)b.value / b.weight;
    });
    
    int bestValue = 0;
    vector<bool> currentSelection(n, false);
    vector<bool> bestSelection(n, false);
    
    knapsackbnb(0, n, 0, 0, items, bestValue, capacity, currentSelection, bestSelection);
    
    cout << "0/1 Knapsack Best Value: " << bestValue << endl;
    
    vector<bool> originalOrderSelection(n, false);
    for (int i = 0; i < n; i++) {
        if (bestSelection[i]) {
            originalOrderSelection[items[i].id] = true;
        }
    }
    
    cout << "Solution Set: ";
    bool itemsFound = false;
    for (int i = 0; i < n; i++) {
        if (originalOrderSelection[i]) {
            cout << "1 ";
            itemsFound = true;
        } else {
            cout << "0 ";
        }
    }
    if (!itemsFound) {
        cout << "None";
    }
    cout << endl;
    
    return 0;
}
