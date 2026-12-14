import java.util.*;
class LinkedListDemo{
public static void main(String[] args){
LinkedList<Object> l=new LinkedList<>();
l.add("hugo");
l.add(30);
l.add(null);
l.add("hugo");
System.out.println(l);
l.set(0,"software");
System.out.println(l);
l.set(0, "isak");
System.out.println(l);
l.removeLast();
System.out.println(l);
l.addFirst("jeremy");
System.out.println(l);
}
}
