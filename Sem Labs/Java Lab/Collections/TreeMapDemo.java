import java.util.*;
class TreeMapDemo{
public static void main(String[] args){
TreeMap<Integer,Object> t=new TreeMap<>();
t.put(100, "ZZZ");
t.put(103, "YYY");
t.put(101, "XXX");
t.put(104, 106);
t.put(107, null);
System.out.println(t);
}
}
