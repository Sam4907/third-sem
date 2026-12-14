#include <iostream>
#include <vector>
using namespace std;

void tsp(int numCities, int level, vector<bool>&visited, vector<vector<int>>&cost, int currCity, vector<int>&currpath, vector<int>&bestpath, int currcost, int&bestcost){
    if(level==numCities&&cost[currCity][0]>0){
        if(currcost+cost[currCity][0]<bestcost){
            bestcost=currcost+cost[currCity][0];
            bestpath=currpath;
        }
        return;
    }
    for(int next=0; next<numCities; next++){
        if(!visited[next]&&cost[currCity][next]>0){
            continue;
        }
        visited[next]=true;
        currpath.push_back(next); 
        tsp(numCities, level+1, visited, cost, next, currpath, bestpath, currcost+cost[currCity][next], bestcost);
        currpath.pop_back();
        visited[next]=false;
    }
}