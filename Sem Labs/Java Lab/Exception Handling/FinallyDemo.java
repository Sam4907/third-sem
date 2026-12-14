public class FinallyDemo{
public static void main(String[] args){
try{
String text=null;
System.out.println(text.length());
}
catch(NullPointerException e){
System.out.println("String variable is null.");
}
finally{
System.out.println("Finally block always executes.");
}
}
}
