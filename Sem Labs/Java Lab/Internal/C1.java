/*Problem Statement:
Read an integer n, followed by n string elements from the user, and store them in an ArrayList<String>. Then:

Add null at the end of the list.

Print the list.

Read an index i and remove the element at index i.

Read a new word w and an index j, then insert w at index j using add(j, w).

Expected Output Format:

Plaintext
List: [A, 10, A, null]
After remove(2): [A, 10, null]
After add(2, m): [A, 10, m, null]
Size = 4
indexOf(m) = 2*/
import java.util.*;

class C1{
public static void main(String[]args){
Scanner scanner=new Scanner(System.in);
int n;
n=scanner.nextInt();
scanner.nextLine();
ArrayList<String> a=new ArrayList<>();

for(int i=0; i<n; i++){
String s=scanner.nextLine();
a.add(s);
}
a.add(2, "5");
System.out.println(a);

}
}