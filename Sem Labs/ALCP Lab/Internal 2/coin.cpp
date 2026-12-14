#include <iostream>
#include <vector>
using namespace std;

int coinChange(vector<int>& coins, int amount){
    vector<int>dp(amount+1, amount+1);
    dp[0]=0;
    for(int i=1; i<=amount; i++){
        for(int c: coins){
            if((i-c)>=0){
                dp[i]=min(dp[i], dp[i-c]+1);
            }
        }
    }
    return (dp[amount]>amount)?-1:dp[amount];
}

int main(){
    int n;
    cout<<"Enter the amount: ";
    cin>>n;
    vector<int>coins={1, 2, 5, 10};
    cout<<"Minimum number of coins: "<<coinChange(coins, n)<<endl;
    return 0;
}