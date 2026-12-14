import java.util.*;
class Temp{
private int i;
Temp(int i){
this.i=i;
}
public int hashCode(){
return i;
}
public String toString(){
return i+"";
}
}
class HashtableDemo{
public static void main(String[] args){
Hashtable<Temp,String> h=new Hashtable<>();
h.put(new Temp(5), "A");
h.put(new Temp(2), "B");
h.put(new Temp(6), "C");
h.put(new Temp(15), "D");
h.put(new Temp(23), "E");
h.put(new Temp(16), "F");
System.out.println(h);
}
}
