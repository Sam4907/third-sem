#include <iostream>
#include <queue>
#include <vector>
using namespace std;

struct Node{
    int val;
    Node* next;
    Node(){
        val=0;
        next=NULL;
    }
    Node(int v){
        val=v;
        next=NULL;
    }
};

struct Compare{
    bool operator()(Node* a, Node* b){
        return a->val>b->val;
    }
};

void printList(Node* head){
    while(head){
        cout<<head->val<<"->";
        head=head->next;
    }
    cout<<"NULL"<<endl;
}

Node* mergeKLists(vector<Node*> lists){
    priority_queue<Node*, vector<Node*>, Compare>m;
    Node* dummy=new Node();
    Node* tail=dummy;
    for(Node* head: lists){
        if(head){
            m.push(head);
        }
        while(!m.empty()){
            Node* smallest=m.top();
            m.pop();
            tail->next=smallest;
            tail=tail->next;
            if(smallest->next){
                m.push(smallest->next);
            }
        }
    }
    return dummy->next;
}

int main() {
    int k;
    cout << "Enter the number of linked lists (k): ";
    cin>>k;
    vector<Node*> lists(k, nullptr);
    for (int i = 0; i < k; i++) {
        int n;
        cout << "Enter the number of elements for sorted list " << i + 1 << ": ";
        cin >> n;
        cout << "Enter " << n << " sorted elements: ";
        int val;
        cin >> val;
        Node* head = new Node(val);
        Node* current = head;
        for (int j = 1; j < n; j++) {
            cin >> val;
            current->next = new Node(val);
            current = current->next;
        }
        lists[i] = head;
    }
    Node* mergedHead = mergeKLists(lists);
    cout << "\nMerged Sorted List:" << endl;
    printList(mergedHead);
    while (mergedHead != nullptr) {
        Node* temp = mergedHead;
        mergedHead = mergedHead->next;
        delete temp;
    }
    return 0;
}
