#include <iostream>
#include <vector>
#include <algorithm>
using namespace std;

struct Item{
    int weight, value;
    char ID;
};

double knap(int index, int currVal, int currWeight, int n, vector<Item>items, int cap){
    if(currWeight>=cap){
        return currVal;
    }
    double res=currVal;
    int totalWeight=currWeight;
    int i;
    for(i=index; i<n&&totalWeight+items[i].weight<=cap; i++){
        res+=items[i].value;
        totalWeight+=items[i].weight;
    }
    if(i<n&&totalWeight<cap){
        res+=(cap-totalWeight)*((double)items[i].value/items[i].weight);
    }
    return res;
}

void knapsackbnb(int index, int currVal, int currWeight, int n, vector<Item>&items, int cap, int&bestVal, vector<bool>&currSel, vector<bool>&bestSel){
    if(currVal>bestVal){
        bestSel=currSel;
        bestVal=currVal;
    }
    if(index==n){
        return;
    }
    if(knap(index, currVal, bestVal, n, items, cap)<=bestVal){
        return;
    }
    if(items[index].weight+currWeight<cap){
        currSel[index]=true;
        knapsackbnb(index+1, currVal, currWeight+items[index].weight, n, items, cap, bestVal, currSel, bestSel);
    }
    currSel[index]=false;
    knapsackbnb(index+1, currVal, currWeight, n, items, cap, bestVal, currSel, bestSel);
}

