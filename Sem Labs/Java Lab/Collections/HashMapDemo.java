import java.util.*;
class HashMapDemo{
public static void main(String[] args){
HashMap<String, Integer> m=new HashMap<>();
m.put("hugo", 700);
m.put("wirtz", 800);
m.put("jacquet",200);
m.put("gakpo", 500);
System.out.println(m);
System.out.println(m.put("isak", 100));
Set<String> s=m.keySet();
System.out.println(s);
Collection<Integer> c=m.values();
System.out.println(c);
Set<Map.Entry<String, Integer>> s1=m.entrySet();
System.out.println(s1);
Iterator<Map.Entry<String, Integer>> itr=s1.iterator();
while(itr.hasNext()){
Map.Entry<String,Integer> m1=itr.next();
System.out.println(m1.getKey()+"......"+m1.getValue());
if(m1.getKey().equals("hugo")){
m1.setValue(1000);
}
}
System.out.println(m);
}
}
