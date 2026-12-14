#include <iostream>
#include <vector>

using namespace std;

#define V 5

// Check if assigning color 'c' to vertex 'v' is safe
bool isSafe(int v, int graph[V][V], vector<int>& color, int c) {
    for (int i = 0; i < V; i++) {
        // If vertex 'v' is adjacent to 'i' and 'i' already has color 'c'
        if (graph[v][i] == 1 && color[i] == c) {
            return false;
        }
    }
    return true;
}

// Recursive backtracking utility to find all solutions
void graphColoringUtil(int graph[V][V], int m, vector<int>& color, int v, int& solutionCount) {
    // Base case: All vertices have been assigned a color
    if (v == V) {
        solutionCount++;
        cout << "Solution " << solutionCount << ": ";
        for (int i = 0; i < V; i++) {
            cout << color[i] << " ";
        }
        cout << endl;
        return; // Return to continue searching for other valid combinations
    }

    // Try different colors from 1 to m for vertex 'v'
    for (int c = 1; c <= m; c++) {
        if (isSafe(v, graph, color, c)) {
            color[v] = c; // Assign color

            // Recur to assign colors to the rest of the vertices
            graphColoringUtil(graph, m, color, v + 1, solutionCount);

            color[v] = 0; // Backtrack
        }
    }
}

void printAllColorings(int graph[V][V], int m) {
    vector<int> color(V, 0);
    int solutionCount = 0;

    graphColoringUtil(graph, m, color, 0, solutionCount);

    if (solutionCount == 0) {
        cout << "No solution exists with " << m << " colors." << endl;
    } else {
        cout << "\nTotal valid solutions found: " << solutionCount << endl;
    }
}

int main() {
    int graph[V][V] = {
        {0, 1, 1, 0, 1},
        {1, 0, 1, 0, 1},
        {1, 1, 0, 1, 0},
        {0, 0, 1, 0, 1},
        {1, 1, 0, 1, 0}
    };

    // Minimum number of colors required for this graph (Chromatic Number) is 3
    int m = 3; 
    
    cout << "All valid colorings using " << m << " colors:\n\n";
    printAllColorings(graph, m);

    return 0;
}
